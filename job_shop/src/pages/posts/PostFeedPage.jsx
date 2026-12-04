import React, { useCallback, useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { useSelector } from "react-redux";
import {
  Alert,
  Box,
  Button,
  Chip,
  CircularProgress,
  Grid,
  MenuItem,
  Pagination,
  Paper,
  Stack,
  TextField,
  Typography,
} from "@mui/material";
import { Add, AutoAwesome, Business, LocationOn, Search } from "@mui/icons-material";
import { matchingApi, postApi } from "../../api";
import { ROLES, isAdminRole, normalizeRole } from "../../utils/rbac";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";
import StatusBadge from "../../components/common/StatusBadge";
import SkillChipList from "../../components/common/SkillChipList";
import AuthenticatedFileImage from "../../components/common/AuthenticatedFileImage";
import PostComposerDialog from "../../components/posts/PostComposerDialog";

export default function PostFeedPage({ searchMode = false }) {
  const navigate = useNavigate();
  const auth = useSelector((state) => state.auth);
  const role = normalizeRole(auth.role || auth.user?.role);

  const isSeekerFeed = !searchMode && role === ROLES.JOB_SEEKER;
  const canPublish = isAdminRole(role) || role === ROLES.EMPLOYER;

  const [posts, setPosts] = useState([]);
  const [page, setPage] = useState(0);
  const [totalElements, setTotalElements] = useState(0);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [composerOpen, setComposerOpen] = useState(false);

  const [filters, setFilters] = useState({
    title: "",
    location: "",
    employmentType: "",
  });

  const size = 10;

  const loadPosts = useCallback(async () => {
    setLoading(true);
    setError("");
    try {
      const data = isSeekerFeed
        ? await matchingApi.getMatchedFeed({ page, size })
        : await postApi.searchPosts({
            title: filters.title.trim() || undefined,
            location: filters.location.trim() || undefined,
            employmentType: filters.employmentType || undefined,
            page,
            size,
          });
      setPosts(Array.isArray(data?.content) ? data.content : []);
      setTotalElements(data?.totalElements ?? 0);
    } catch (err) {
      setError(err?.message || "Unable to fetch job posts.");
    } finally {
      setLoading(false);
    }
  }, [isSeekerFeed, page, filters]);

  useEffect(() => {
    loadPosts();
  }, [loadPosts]);

  const handleSearchSubmit = (e) => {
    e.preventDefault();
    setPage(0);
    loadPosts();
  };

  const totalPages = Math.max(1, Math.ceil(totalElements / size));

  return (
    <Box>
      <PageHeader
        title={isSeekerFeed ? "Your Matched Job Feed" : "Explore Job Openings"}
        subtitle={
          isSeekerFeed
            ? "Ranked in real time by compatibility ratio and Hybrid AI relevance."
            : "Filter structured 3NF opportunities across companies, locations, and career fields."
        }
        actions={
          canPublish ? (
            <Button variant="contained" startIcon={<Add />} onClick={() => setComposerOpen(true)}>
              Publish Job Post
            </Button>
          ) : isSeekerFeed ? (
            <Button variant="outlined" startIcon={<AutoAwesome />} onClick={() => navigate("/recommendations")}>
              AI Recommendations
            </Button>
          ) : null
        }
      />

      {!isSeekerFeed ? (
        <Paper variant="outlined" sx={{ p: 2, mb: 3, borderRadius: 3 }}>
          <form onSubmit={handleSearchSubmit}>
            <Grid container spacing={1.5} alignItems="center">
              <Grid item xs={12} sm={4}>
                <TextField
                  fullWidth
                  size="small"
                  label="Role or Title"
                  value={filters.title}
                  onChange={(e) => setFilters((p) => ({ ...p, title: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={3}>
                <TextField
                  fullWidth
                  size="small"
                  label="Location"
                  value={filters.location}
                  onChange={(e) => setFilters((p) => ({ ...p, location: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={3}>
                <TextField
                  select
                  fullWidth
                  size="small"
                  label="Employment Type"
                  value={filters.employmentType}
                  onChange={(e) => setFilters((p) => ({ ...p, employmentType: e.target.value }))}
                >
                  <MenuItem value="">All Types</MenuItem>
                  <MenuItem value="FULL_TIME">Full Time</MenuItem>
                  <MenuItem value="PART_TIME">Part Time</MenuItem>
                  <MenuItem value="REMOTE">Remote</MenuItem>
                  <MenuItem value="HYBRID">Hybrid</MenuItem>
                  <MenuItem value="INTERNSHIP">Internship</MenuItem>
                </TextField>
              </Grid>
              <Grid item xs={12} sm={2}>
                <Button fullWidth type="submit" variant="contained" startIcon={<Search />}>
                  Search
                </Button>
              </Grid>
            </Grid>
          </form>
        </Paper>
      ) : null}

      {error ? (
        <Alert severity="error" sx={{ mb: 2 }}>
          {error}
        </Alert>
      ) : null}

      {loading ? (
        <Box className="flex justify-center py-12">
          <CircularProgress />
        </Box>
      ) : posts.length === 0 ? (
        <EmptyState
          title="No job posts found"
          description={
            isSeekerFeed
              ? "Add skills to your Seeker profile or browse all open positions."
              : "Adjust your search filters or check back soon."
          }
          action={
            isSeekerFeed ? (
              <Button variant="outlined" onClick={() => navigate("/seeker/profile")}>
                Update Skills &amp; CVs
              </Button>
            ) : null
          }
        />
      ) : (
        <Stack spacing={2}>
          {posts.map((item) => {
            const id = item.postId || item.id;
            const matchPct =
              typeof item.matchPercentage === "number"
                ? Math.round(item.matchPercentage)
                : typeof item.matchRatio === "number"
                ? Math.round(item.matchRatio * 100)
                : null;

            return (
              <Paper
                key={id}
                variant="outlined"
                sx={{ p: 2.5, borderRadius: 3, transition: "border-color 0.2s", "&:hover": { borderColor: "primary.main" } }}
              >
                <Stack direction={{ xs: "column", sm: "row" }} justifyContent="space-between" spacing={2}>
                  <Box sx={{ flex: 1 }}>
                    <Stack direction="row" alignItems="center" spacing={1} flexWrap="wrap">
                      <Typography variant="h6" fontWeight={800}>
                        {item.title}
                      </Typography>
                      {matchPct !== null ? (
                        <StatusBadge
                          status={item.eligible ? "ELIGIBLE" : "INELIGIBLE"}
                          label={`${matchPct}% Match`}
                        />
                      ) : null}
                      {item.employmentType ? (
                        <Chip size="small" label={item.employmentType.replace("_", " ")} variant="outlined" />
                      ) : null}
                    </Stack>

                    <Stack direction="row" spacing={2} sx={{ mt: 0.75, color: "text.secondary" }} flexWrap="wrap">
                      {item.companyName ? (
                        <Stack direction="row" alignItems="center" spacing={0.5}>
                          <Business fontSize="inherit" />
                          <Typography variant="caption" fontWeight={600}>
                            {item.companyName}
                          </Typography>
                        </Stack>
                      ) : null}
                      {item.location ? (
                        <Stack direction="row" alignItems="center" spacing={0.5}>
                          <LocationOn fontSize="inherit" />
                          <Typography variant="caption">{item.location}</Typography>
                        </Stack>
                      ) : null}
                      {item.fieldName ? (
                        <Typography variant="caption">Field: {item.fieldName}</Typography>
                      ) : null}
                    </Stack>

                    {item.description ? (
                      <Typography variant="body2" color="text.secondary" sx={{ mt: 1.5 }} noWrap>
                        {item.description}
                      </Typography>
                    ) : null}

                    {Array.isArray(item.skills) && item.skills.length > 0 ? (
                      <Box sx={{ mt: 1.5 }}>
                        <SkillChipList items={item.skills} />
                      </Box>
                    ) : null}

                    {Array.isArray(item.remainedSkills) && item.remainedSkills.length > 0 ? (
                      <Stack direction="row" alignItems="center" spacing={1} sx={{ mt: 1 }} flexWrap="wrap">
                        <Typography variant="caption" color="warning.main" fontWeight={700}>
                          Skill gaps:
                        </Typography>
                        <SkillChipList items={item.remainedSkills} missing />
                      </Stack>
                    ) : null}
                  </Box>

                  {item.imageUrl ? (
                    <AuthenticatedFileImage
                      src={item.imageUrl}
                      alt={item.title}
                      sx={{ width: { xs: "100%", sm: 140 }, height: 96 }}
                    />
                  ) : null}
                </Stack>

                <Stack direction="row" justifyContent="flex-end" sx={{ mt: 2 }}>
                  <Button variant="contained" size="small" onClick={() => navigate(`/posts/${id}`)}>
                    {role === ROLES.JOB_SEEKER ? "Inspect Match & Apply" : "View Post"}
                  </Button>
                </Stack>
              </Paper>
            );
          })}

          {totalPages > 1 ? (
            <Box className="flex justify-center pt-2">
              <Pagination
                count={totalPages}
                page={page + 1}
                onChange={(_, p) => setPage(p - 1)}
                color="primary"
              />
            </Box>
          ) : null}
        </Stack>
      )}

      <PostComposerDialog
        open={composerOpen}
        onClose={() => setComposerOpen(false)}
        onSaved={() => loadPosts()}
      />
    </Box>
  );
}
