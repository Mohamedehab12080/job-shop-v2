import React, { useCallback, useEffect, useState } from "react";
import { Link as RouterLink, useNavigate, useParams } from "react-router-dom";
import { useSelector } from "react-redux";
import {
  Alert,
  Box,
  Button,
  Chip,
  CircularProgress,
  Divider,
  LinearProgress,
  MenuItem,
  Paper,
  Stack,
  TextField,
  Typography,
} from "@mui/material";
import { Check, Close, Delete, Download, Edit } from "@mui/icons-material";
import { applicationApi, fileApi, jobSeekerApi, postApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import { ROLES, normalizeRole } from "../../utils/rbac";
import PageHeader from "../../components/common/PageHeader";
import StatusBadge from "../../components/common/StatusBadge";
import SkillChipList from "../../components/common/SkillChipList";
import AuthenticatedFileImage from "../../components/common/AuthenticatedFileImage";
import ConfirmDialog from "../../components/common/ConfirmDialog";
import PostComposerDialog from "../../components/posts/PostComposerDialog";

export default function PostDetailPage() {
  const { postId, id } = useParams();
  const targetPostId = postId || id;
  const navigate = useNavigate();
  const auth = useSelector((state) => state.auth);
  const role = normalizeRole(auth.role || auth.user?.role);
  const { showSuccess, showError } = useToast();

  const [post, setPost] = useState(null);
  const [eligibility, setEligibility] = useState(null);
  const [cvs, setCvs] = useState([]);
  const [rankedApps, setRankedApps] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [experience, setExperience] = useState("");
  const [selectedCvId, setSelectedCvId] = useState("");
  const [applying, setApplying] = useState(false);
  const [editOpen, setEditOpen] = useState(false);
  const [deleteOpen, setDeleteOpen] = useState(false);

  const loadPostData = useCallback(async () => {
    setLoading(true);
    setError("");
    try {
      const p = await postApi.getPostById(targetPostId);
      setPost(p);

      if (role === ROLES.JOB_SEEKER) {
        const elig = await applicationApi.checkEligibility(targetPostId);
        setEligibility(elig);
        if (elig?.jobSeekerId) {
          const list = await jobSeekerApi.getJobSeekerCvs(elig.jobSeekerId);
          const safeList = Array.isArray(list) ? list : [];
          setCvs(safeList);
          if (safeList[0]?.id) setSelectedCvId(safeList[0].id);
        }
      } else if (role === ROLES.EMPLOYER || role === ROLES.COMPANY_ADMIN) {
        try {
          const ranked = await applicationApi.getRankedPostApplications(targetPostId);
          setRankedApps(Array.isArray(ranked) ? ranked : []);
        } catch {
          setRankedApps([]);
        }
      }
    } catch (err) {
      setError(err?.message || "Failed to load job post details.");
    } finally {
      setLoading(false);
    }
  }, [targetPostId, role]);

  useEffect(() => {
    loadPostData();
  }, [loadPostData]);

  const handleApply = async (e) => {
    e.preventDefault();
    setApplying(true);
    try {
      await applicationApi.submitApplication(targetPostId, {
        experience: experience.trim() || undefined,
        cvId: selectedCvId ? Number(selectedCvId) : undefined,
      });
      showSuccess("Application submitted cleanly.");
      loadPostData();
    } catch (err) {
      showError(err?.message || "Application failed.");
    } finally {
      setApplying(false);
    }
  };

  const handleDecision = async (applicationId, decision) => {
    try {
      const updated =
        decision === "accept"
          ? await applicationApi.acceptApplication(applicationId)
          : await applicationApi.rejectApplication(applicationId);
      setRankedApps((prev) => prev.map((a) => (a.id === applicationId ? updated : a)));
      showSuccess(`Application marked ${updated.status}.`);
    } catch (err) {
      showError(err?.message || "Decision action failed.");
    }
  };

  const handleDeletePost = async () => {
    try {
      await postApi.deletePost(targetPostId);
      showSuccess("Post deleted.");
      navigate("/", { replace: true });
    } catch (err) {
      showError(err?.message || "Could not delete post.");
    }
  };

  if (loading) {
    return (
      <Box className="flex justify-center py-16">
        <CircularProgress />
      </Box>
    );
  }

  if (error || !post) {
    return <Alert severity="error">{error || "Job post not found."}</Alert>;
  }

  const canManage = role === ROLES.EMPLOYER || role === ROLES.COMPANY_ADMIN;
  const matchPct = Math.round(eligibility?.matchPercentage ?? 0);

  return (
    <Box>
      <PageHeader
        title={post.title}
        subtitle={`${post.companyName || ""} · ${[post.location, post.employmentType, post.fieldName].filter(Boolean).join(" · ")}`}
        actions={
          canManage ? (
            <Stack direction="row" spacing={1}>
              <Button variant="outlined" startIcon={<Edit />} onClick={() => setEditOpen(true)}>
                Edit
              </Button>
              <Button
                variant="outlined"
                color="error"
                startIcon={<Delete />}
                onClick={() => setDeleteOpen(true)}
              >
                Delete
              </Button>
            </Stack>
          ) : post.companyProfileId || post.companyId ? (
            <Button
              component={RouterLink}
              to={`/companies/${post.companyProfileId || post.companyId}`}
              variant="outlined"
            >
              View Company
            </Button>
          ) : null
        }
      />

      <Paper variant="outlined" sx={{ p: 3, mb: 3, borderRadius: 3 }}>
        {post.imageUrl ? (
          <AuthenticatedFileImage
            src={post.imageUrl}
            alt={post.title}
            sx={{ width: "100%", maxHeight: 280, mb: 2.5 }}
          />
        ) : null}

        <Typography variant="subtitle1" fontWeight={700} gutterBottom>
          Job Description
        </Typography>
        <Typography variant="body1" sx={{ whiteSpace: "pre-line", mb: 2 }}>
          {post.description || "No description provided."}
        </Typography>

        {post.jobRequirements ? (
          <>
            <Typography variant="subtitle1" fontWeight={700} gutterBottom>
              Requirements
            </Typography>
            <Typography variant="body2" color="text.secondary" sx={{ mb: 2 }}>
              {post.jobRequirements}
            </Typography>
          </>
        ) : null}

        <Divider sx={{ my: 2 }} />

        <Typography variant="subtitle2" fontWeight={700} gutterBottom>
          Required Skills
        </Typography>
        <SkillChipList items={post.skills || []} />

        {Array.isArray(post.qualifications) && post.qualifications.length > 0 ? (
          <Box sx={{ mt: 2 }}>
            <Typography variant="subtitle2" fontWeight={700} gutterBottom>
              Required Qualifications
            </Typography>
            <SkillChipList items={post.qualifications} />
          </Box>
        ) : null}
      </Paper>

      {/* Job Seeker Eligibility & Application Box */}
      {role === ROLES.JOB_SEEKER && eligibility ? (
        <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
          <Stack direction="row" justifyContent="space-between" alignItems="center" sx={{ mb: 1.5 }}>
            <Typography variant="h6" fontWeight={800}>
              Compatibility Check &amp; Apply
            </Typography>
            <StatusBadge
              status={eligibility.alreadyApplied ? "ACTIVE" : eligibility.eligible ? "ELIGIBLE" : "INELIGIBLE"}
              label={
                eligibility.alreadyApplied
                  ? "Already Applied"
                  : eligibility.eligible
                  ? `${matchPct}% Compatible`
                  : `${matchPct}% — Below ${eligibility.requiredMinRatio ? Math.round(eligibility.requiredMinRatio * 100) : 50}% Gate`
              }
            />
          </Stack>

          <LinearProgress
            variant="determinate"
            value={Math.min(100, Math.max(0, matchPct))}
            color={eligibility.eligible ? "success" : "warning"}
            sx={{ height: 8, borderRadius: 4, mb: 2 }}
          />

          <Stack spacing={1.5} sx={{ mb: 2.5 }}>
            {eligibility.matchedSkills?.length > 0 ? (
              <Box>
                <Typography variant="caption" color="success.main" fontWeight={700}>
                  Matched Skills
                </Typography>
                <Box sx={{ mt: 0.5 }}>
                  <SkillChipList items={eligibility.matchedSkills} matched />
                </Box>
              </Box>
            ) : null}

            {eligibility.remainedSkills?.length > 0 ? (
              <Box>
                <Typography variant="caption" color="warning.main" fontWeight={700}>
                  Missing Skills
                </Typography>
                <Box sx={{ mt: 0.5 }}>
                  <SkillChipList items={eligibility.remainedSkills} missing />
                </Box>
              </Box>
            ) : null}
          </Stack>

          {!eligibility.alreadyApplied ? (
            <form onSubmit={handleApply}>
              <Stack spacing={2}>
                <TextField
                  fullWidth
                  size="small"
                  label="Relevant Experience Summary"
                  placeholder="e.g. 2 years building Spring Boot APIs and React SPAs"
                  value={experience}
                  onChange={(e) => setExperience(e.target.value)}
                />

                {cvs.length > 0 ? (
                  <TextField
                    select
                    fullWidth
                    size="small"
                    label="Attach CV Snapshot"
                    value={selectedCvId}
                    onChange={(e) => setSelectedCvId(e.target.value)}
                  >
                    {cvs.map((cv) => (
                      <MenuItem key={cv.id} value={cv.id}>
                        {cv.fileName}
                      </MenuItem>
                    ))}
                  </TextField>
                ) : (
                  <Alert severity="info">
                    Optional: Upload a CV in your Seeker Workspace if you want to attach a resume snapshot.
                  </Alert>
                )}

                <Button
                  type="submit"
                  variant="contained"
                  disabled={applying || !eligibility.eligible}
                >
                  {applying ? "Submitting..." : "Submit Application"}
                </Button>
              </Stack>
            </form>
          ) : null}
        </Paper>
      ) : null}

      {/* Employer / Company Admin Ranked Applicants Review */}
      {canManage ? (
        <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
          <Typography variant="h6" fontWeight={800} gutterBottom>
            Ranked Applicants ({rankedApps.length})
          </Typography>
          {rankedApps.length === 0 ? (
            <Typography variant="body2" color="text.secondary">
              No candidates have applied to this position yet.
            </Typography>
          ) : (
            <Stack spacing={2}>
              {rankedApps.map((app) => (
                <Paper key={app.id} variant="outlined" sx={{ p: 2, borderRadius: 2.5 }}>
                  <Stack direction={{ xs: "column", sm: "row" }} justifyContent="space-between" spacing={1.5}>
                    <Box>
                      <Stack direction="row" alignItems="center" spacing={1}>
                        <Typography fontWeight={700}>
                          Candidate #{app.jobSeekerId}
                        </Typography>
                        <Chip
                          size="small"
                          color="primary"
                          label={`${Math.round(app.matchPercentage ?? 0)}% Match`}
                        />
                        <StatusBadge status={app.status} />
                      </Stack>
                      {app.experience ? (
                        <Typography variant="body2" color="text.secondary" sx={{ mt: 0.75 }}>
                          Experience: {app.experience}
                        </Typography>
                      ) : null}
                      {app.attachedCvFid ? (
                        <Button
                          size="small"
                          sx={{ mt: 1 }}
                          startIcon={<Download fontSize="small" />}
                          onClick={() =>
                            fileApi.triggerBrowserDownload(
                              app.attachedCvFid,
                              app.attachedCvFileName || "candidate-cv.pdf"
                            )
                          }
                        >
                          {app.attachedCvFileName || "Download Snapshot CV"}
                        </Button>
                      ) : null}
                    </Box>

                    {app.status === "PENDING" ? (
                      <Stack direction="row" spacing={1} alignItems="center">
                        <Button
                          size="small"
                          variant="contained"
                          color="success"
                          startIcon={<Check />}
                          onClick={() => handleDecision(app.id, "accept")}
                        >
                          Accept
                        </Button>
                        <Button
                          size="small"
                          variant="outlined"
                          color="error"
                          startIcon={<Close />}
                          onClick={() => handleDecision(app.id, "reject")}
                        >
                          Reject
                        </Button>
                      </Stack>
                    ) : null}
                  </Stack>
                </Paper>
              ))}
            </Stack>
          )}
        </Paper>
      ) : null}

      <PostComposerDialog
        open={editOpen}
        editingPost={post}
        onClose={() => setEditOpen(false)}
        onSaved={(updated) => setPost(updated)}
      />

      <ConfirmDialog
        open={deleteOpen}
        title="Delete Job Post"
        message="Delete this job post permanently?"
        onCancel={() => setDeleteOpen(false)}
        onConfirm={handleDeletePost}
      />
    </Box>
  );
}
