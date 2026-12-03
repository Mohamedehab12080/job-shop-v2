import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import {
  Alert,
  Autocomplete,
  Box,
  Button,
  Chip,
  CircularProgress,
  Grid,
  Paper,
  Slider,
  Stack,
  TextField,
  Typography,
} from "@mui/material";
import { AutoAwesome } from "@mui/icons-material";
import { catalogApi, jobSeekerApi, matchingApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import PageHeader from "../../components/common/PageHeader";
import SkillChipList from "../../components/common/SkillChipList";
import StatusBadge from "../../components/common/StatusBadge";

export default function RecommendationStudioPage() {
  const navigate = useNavigate();
  const { showError } = useToast();

  const [catalogSkillNames, setCatalogSkillNames] = useState([]);
  const [selectedSkills, setSelectedSkills] = useState([]);
  const [topK, setTopK] = useState(10);
  const [threshold, setThreshold] = useState(0.25);
  const [loading, setLoading] = useState(false);
  const [result, setResult] = useState(null);

  useEffect(() => {
    Promise.all([
      catalogApi.getSkills({ size: 200 }),
      jobSeekerApi.getMySkillsAndQualifications().catch(() => null),
    ])
      .then(([skills, inv]) => {
        const names = (Array.isArray(skills) ? skills : [])
          .map((s) => s?.title?.titleEn || s?.title?.titleAr)
          .filter(Boolean);
        setCatalogSkillNames(names);

        const ownNames = (inv?.skills || [])
          .map((s) => s.skillTitleEn || s.skillTitleAr)
          .filter(Boolean);
        if (ownNames.length > 0) setSelectedSkills(ownNames);
      })
      .catch(() => {});
  }, []);

  const handleAnalyze = async (e) => {
    e.preventDefault();
    if (selectedSkills.length === 0) {
      showError("Add at least one skill to run recommendations.");
      return;
    }
    setLoading(true);
    try {
      const data = await matchingApi.recommendBySkills({
        skills: selectedSkills,
        topK,
        threshold,
      });
      setResult(data);
    } catch (err) {
      showError(err?.message || "Recommendation service failed.");
    } finally {
      setLoading(false);
    }
  };

  return (
    <Box>
      <PageHeader
        title="Hybrid AI Career &amp; Skill Studio"
        subtitle="Combine TF-IDF cosine similarity and Random Forest career classification to discover aligned roles and skill gaps."
      />

      <Paper variant="outlined" sx={{ p: 3, mb: 3, borderRadius: 3 }}>
        <form onSubmit={handleAnalyze}>
          <Stack spacing={2.5}>
            <Autocomplete
              multiple
              freeSolo
              options={catalogSkillNames}
              value={selectedSkills}
              onChange={(_, val) => setSelectedSkills(val)}
              renderInput={(params) => (
                <TextField
                  {...params}
                  label="Target or Current Skills"
                  placeholder="Type a skill and press Enter..."
                />
              )}
            />

            <Grid container spacing={3}>
              <Grid item xs={12} sm={6}>
                <Typography variant="caption" fontWeight={700}>
                  Top Results (topK): {topK}
                </Typography>
                <Slider
                  value={topK}
                  min={3}
                  max={25}
                  step={1}
                  onChange={(_, v) => setTopK(v)}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <Typography variant="caption" fontWeight={700}>
                  Score Threshold: {Math.round(threshold * 100)}%
                </Typography>
                <Slider
                  value={threshold}
                  min={0.1}
                  max={0.9}
                  step={0.05}
                  onChange={(_, v) => setThreshold(v)}
                />
              </Grid>
            </Grid>

            <Button
              type="submit"
              variant="contained"
              color="secondary"
              startIcon={<AutoAwesome />}
              disabled={loading || selectedSkills.length === 0}
              sx={{ alignSelf: "flex-start" }}
            >
              {loading ? "Analyzing..." : "Generate Hybrid Recommendations"}
            </Button>
          </Stack>
        </form>
      </Paper>

      {loading ? (
        <Box className="flex justify-center py-12">
          <CircularProgress />
        </Box>
      ) : null}

      {result ? (
        <Stack spacing={3}>
          {result.fallbackUsed ? (
            <Alert severity="info">
              Live AI microservice unavailable — showing deterministic compatibility engine fallback results.
            </Alert>
          ) : null}

          {Array.isArray(result.rfPredictedTitles) && result.rfPredictedTitles.length > 0 ? (
            <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
              <Typography variant="subtitle1" fontWeight={700} gutterBottom>
                Predicted Career Paths (Random Forest)
              </Typography>
              <Stack direction="row" flexWrap="wrap" gap={1}>
                {result.rfPredictedTitles.map((title) => (
                  <Chip key={title} label={title} color="secondary" variant="filled" />
                ))}
              </Stack>
            </Paper>
          ) : null}

          {Array.isArray(result.recommendedCareers) && result.recommendedCareers.length > 0 ? (
            <Box>
              <Typography variant="h6" fontWeight={700} gutterBottom>
                AI Career Track Breakdown
              </Typography>
              <Grid container spacing={2}>
                {result.recommendedCareers.map((c, idx) => (
                  <Grid item xs={12} md={6} key={`${c.jobTitle}-${idx}`}>
                    <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3, height: "100%" }}>
                      <Stack direction="row" justifyContent="space-between" alignItems="center">
                        <Typography fontWeight={700}>{c.jobTitle}</Typography>
                        <Chip
                          size="small"
                          color="primary"
                          label={`Hybrid ${Math.round((c.hybridScore || 0) * 100)}%`}
                        />
                      </Stack>
                      <Typography variant="caption" color="text.secondary" display="block" sx={{ mt: 0.5, mb: 1.5 }}>
                        Coverage: {Math.round((c.skillCoverage || 0) * 100)}% · Similarity: {Math.round((c.similarityScore || 0) * 100)}%
                      </Typography>
                      <SkillChipList items={c.matchedSkills || []} matched />
                      {c.missingSkills?.length > 0 ? (
                        <Box sx={{ mt: 1 }}>
                          <Typography variant="caption" color="warning.main" fontWeight={700}>
                            Recommended skills to learn:
                          </Typography>
                          <Box sx={{ mt: 0.5 }}>
                            <SkillChipList items={c.missingSkills} missing />
                          </Box>
                        </Box>
                      ) : null}
                    </Paper>
                  </Grid>
                ))}
              </Grid>
            </Box>
          ) : null}

          <Box>
            <Typography variant="h6" fontWeight={700} gutterBottom>
              Matching Live Job Posts ({result.recommendedPosts?.length || 0})
            </Typography>
            <Stack spacing={1.5}>
              {(result.recommendedPosts || []).map((post) => (
                <Paper key={post.postId} variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
                  <Stack direction="row" justifyContent="space-between" alignItems="center">
                    <Box>
                      <Typography fontWeight={700}>{post.title}</Typography>
                      <Typography variant="caption" color="text.secondary">
                        {[post.companyName, post.location].filter(Boolean).join(" · ")}
                      </Typography>
                    </Box>
                    <Stack direction="row" spacing={1} alignItems="center">
                      <StatusBadge
                        status={post.eligible ? "ELIGIBLE" : "INELIGIBLE"}
                        label={`${Math.round(post.matchPercentage ?? 0)}% Match`}
                      />
                      <Button size="small" variant="contained" onClick={() => navigate(`/posts/${post.postId}`)}>
                        Inspect
                      </Button>
                    </Stack>
                  </Stack>
                </Paper>
              ))}
            </Stack>
          </Box>
        </Stack>
      ) : null}
    </Box>
  );
}
