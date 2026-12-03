import React, { useCallback, useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { useSelector } from "react-redux";
import {
  Alert,
  Autocomplete,
  Box,
  Button,
  Chip,
  CircularProgress,
  Grid,
  IconButton,
  Paper,
  Stack,
  Tab,
  Tabs,
  TextField,
  Typography,
} from "@mui/material";
import { Add, CloudUpload, Delete, Download } from "@mui/icons-material";
import { FILE_DOMAINS, catalogApi, fileApi, jobSeekerApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import { formatFileSize, validateFileForDomain } from "../../utils/fileHelpers";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";
import AuthenticatedFileImage from "../../components/common/AuthenticatedFileImage";

const catalogLabel = (x) =>
  x?.title?.titleEn || x?.title?.titleAr || x?.titleEn || `#${x?.id}`;

export default function SeekerWorkspacePage() {
  const { jobSeekerId } = useParams();
  const auth = useSelector((state) => state.auth);
  const { showSuccess, showError } = useToast();

  const [tab, setTab] = useState(0);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [profile, setProfile] = useState(null);
  const [inventory, setInventory] = useState({ skills: [], qualifications: [] });
  const [cvs, setCvs] = useState([]);

  const [allSkills, setAllSkills] = useState([]);
  const [allQuals, setAllQuals] = useState([]);
  const [selectedSkill, setSelectedSkill] = useState(null);
  const [skillDegree, setSkillDegree] = useState("INTERMEDIATE");
  const [selectedQual, setSelectedQual] = useState(null);
  const [qualDegree, setQualDegree] = useState("BACHELORS");
  const [uploadingCv, setUploadingCv] = useState(false);

  const [form, setForm] = useState({
    userName: "",
    headline: "",
    summary: "",
    education: "",
    employmentState: "",
    experience: "",
    address: "",
    linkedinUrl: "",
    githubUrl: "",
    portfolioUrl: "",
    description: "",
  });

  const isOwn = !jobSeekerId;

  const loadData = useCallback(async () => {
    setLoading(true);
    setError("");
    try {
      const prof = jobSeekerId
        ? await jobSeekerApi.getProfileById(jobSeekerId)
        : await jobSeekerApi.getMyProfile();
      setProfile(prof);
      setForm({
        userName: prof.userName || "",
        headline: prof.headline || "",
        summary: prof.summary || "",
        education: prof.education || "",
        employmentState: prof.employmentState || "",
        experience: prof.experience || "",
        address: prof.address || "",
        linkedinUrl: prof.linkedinUrl || "",
        githubUrl: prof.githubUrl || "",
        portfolioUrl: prof.portfolioUrl || "",
        description: prof.description || "",
      });

      const seekerTargetId = jobSeekerId || prof.id;
      const [inv, cvList, skCatalog, qlCatalog] = await Promise.all([
        jobSeekerId
          ? jobSeekerApi.getSkillsAndQualifications(jobSeekerId)
          : jobSeekerApi.getMySkillsAndQualifications(),
        seekerTargetId ? jobSeekerApi.getJobSeekerCvs(seekerTargetId) : Promise.resolve([]),
        catalogApi.getSkills({ size: 200 }),
        catalogApi.getQualifications({ size: 200 }),
      ]);

      setInventory(inv || { skills: [], qualifications: [] });
      setCvs(Array.isArray(cvList) ? cvList : []);
      setAllSkills(Array.isArray(skCatalog) ? skCatalog : []);
      setAllQuals(Array.isArray(qlCatalog) ? qlCatalog : []);
    } catch (err) {
      setError(err?.message || "Failed to load job seeker profile.");
    } finally {
      setLoading(false);
    }
  }, [jobSeekerId]);

  useEffect(() => {
    loadData();
  }, [loadData, auth.userId]);

  const handleSaveProfile = async (e) => {
    e.preventDefault();
    try {
      const updated = await jobSeekerApi.updateMyProfile(form);
      setProfile(updated);
      showSuccess("Seeker profile saved.");
    } catch (err) {
      showError(err?.message || "Could not update profile.");
    }
  };

  const handlePictureUpload = async (e) => {
    const file = e.target.files?.[0];
    if (!file) return;
    const check = validateFileForDomain(file, FILE_DOMAINS.USER_AVATAR);
    if (!check.valid) {
      showError(check.error);
      return;
    }
    try {
      const uploaded = await fileApi.uploadFile(FILE_DOMAINS.USER_AVATAR, file);
      if (uploaded?.fid) {
        const updated = await jobSeekerApi.updateMyPicture(uploaded.fid);
        setProfile(updated);
        showSuccess("Profile photo updated.");
      }
    } catch (err) {
      showError(err?.message || "Photo upload failed.");
    }
  };

  const handleAddSkill = async () => {
    if (!selectedSkill?.id) return;
    const existing = (inventory.skills || [])
      .filter((s) => s.skillId !== selectedSkill.id)
      .map((s) => ({ skillId: s.skillId, skillDegree: s.skillDegree }));
    try {
      const updated = await jobSeekerApi.saveMySkillsAndQualifications({
        skills: [...existing, { skillId: selectedSkill.id, skillDegree }],
      });
      setInventory(updated);
      setSelectedSkill(null);
      showSuccess("Skill added to inventory.");
    } catch (err) {
      showError(err?.message || "Failed to add skill.");
    }
  };

  const handleAddQualification = async () => {
    if (!selectedQual?.id) return;
    const existing = (inventory.qualifications || [])
      .filter((q) => q.qualificationId !== selectedQual.id)
      .map((q) => ({ qualificationId: q.qualificationId, qualificationDegree: q.qualificationDegree }));
    try {
      const updated = await jobSeekerApi.saveMySkillsAndQualifications({
        qualifications: [...existing, { qualificationId: selectedQual.id, qualificationDegree: qualDegree }],
      });
      setInventory(updated);
      setSelectedQual(null);
      showSuccess("Qualification added to inventory.");
    } catch (err) {
      showError(err?.message || "Failed to add qualification.");
    }
  };

  const handleDeleteSkill = async (skillId) => {
    try {
      await jobSeekerApi.deleteMySkill(skillId);
      setInventory((prev) => ({
        ...prev,
        skills: (prev.skills || []).filter((s) => s.skillId !== skillId),
      }));
      showSuccess("Skill removed.");
    } catch (err) {
      showError(err?.message || "Could not remove skill.");
    }
  };

  const handleDeleteQual = async (qualId) => {
    try {
      await jobSeekerApi.deleteMyQualification(qualId);
      setInventory((prev) => ({
        ...prev,
        qualifications: (prev.qualifications || []).filter((q) => q.qualificationId !== qualId),
      }));
      showSuccess("Qualification removed.");
    } catch (err) {
      showError(err?.message || "Could not remove qualification.");
    }
  };

  const handleUploadCv = async (e) => {
    const file = e.target.files?.[0];
    if (!file) return;
    const check = validateFileForDomain(file, FILE_DOMAINS.JOB_SEEKER_CV);
    if (!check.valid) {
      showError(check.error);
      return;
    }

    setUploadingCv(true);
    try {
      const uploaded = await fileApi.uploadFile(FILE_DOMAINS.JOB_SEEKER_CV, file);
      const savedCv = await jobSeekerApi.uploadMyCv({
        fid: uploaded.fid,
        fileName: file.name,
        contentType: file.type || "application/pdf",
      });
      setCvs((prev) => [savedCv, ...prev]);
      showSuccess(`CV "${file.name}" uploaded.`);
    } catch (err) {
      showError(err?.message || "CV upload failed.");
    } finally {
      setUploadingCv(false);
    }
  };

  const handleDeleteCv = async (cvId) => {
    try {
      await jobSeekerApi.deleteMyCv(cvId);
      setCvs((prev) => prev.filter((c) => c.id !== cvId));
      showSuccess("CV deleted.");
    } catch (err) {
      showError(err?.message || "Could not delete CV.");
    }
  };

  if (loading) {
    return (
      <Box className="flex justify-center py-16">
        <CircularProgress />
      </Box>
    );
  }

  if (error || !profile) {
    return <Alert severity="error">{error || "Profile unavailable."}</Alert>;
  }

  return (
    <Box>
      <PageHeader
        title={isOwn ? "Job Seeker Workspace" : `${profile.userName}'s Candidate Profile`}
        subtitle={profile.headline || "Keep your skills, qualifications, and disk-backed CVs up to date for accurate matching."}
      />

      <Paper variant="outlined" sx={{ mb: 3, borderRadius: 3 }}>
        <Tabs value={tab} onChange={(_, v) => setTab(v)} variant="scrollable" scrollButtons="auto">
          <Tab label="Profile" />
          <Tab label={`Skills & Qualifications (${(inventory.skills?.length || 0) + (inventory.qualifications?.length || 0)})`} />
          <Tab label={`CV Inventory (${cvs.length})`} />
        </Tabs>
      </Paper>

      {tab === 0 ? (
        <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
          <Stack direction="row" alignItems="center" spacing={2.5} sx={{ mb: 3 }}>
            <AuthenticatedFileImage
              variant="avatar"
              src={profile.picture}
              alt={profile.userName}
              fallbackText={(profile.userName || "S")[0]?.toUpperCase()}
              sx={{ width: 72, height: 72 }}
            />
            <Box>
              <Typography variant="h6" fontWeight={700}>
                {profile.userName}
              </Typography>
              <Typography variant="body2" color="text.secondary">
                {profile.email}
              </Typography>
              {isOwn ? (
                <Button component="label" size="small" variant="outlined" sx={{ mt: 1 }}>
                  Update Photo
                  <input hidden type="file" accept=".jpg,.jpeg,.png,.webp" onChange={handlePictureUpload} />
                </Button>
              ) : null}
            </Box>
          </Stack>

          <form onSubmit={handleSaveProfile}>
            <Grid container spacing={2}>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  size="small"
                  label="Headline"
                  disabled={!isOwn}
                  value={form.headline}
                  onChange={(e) => setForm((p) => ({ ...p, headline: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  size="small"
                  label="Employment Status"
                  disabled={!isOwn}
                  value={form.employmentState}
                  onChange={(e) => setForm((p) => ({ ...p, employmentState: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  size="small"
                  label="Education"
                  disabled={!isOwn}
                  value={form.education}
                  onChange={(e) => setForm((p) => ({ ...p, education: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  size="small"
                  label="Experience Summary"
                  disabled={!isOwn}
                  value={form.experience}
                  onChange={(e) => setForm((p) => ({ ...p, experience: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={4}>
                <TextField
                  fullWidth
                  size="small"
                  label="LinkedIn URL"
                  disabled={!isOwn}
                  value={form.linkedinUrl}
                  onChange={(e) => setForm((p) => ({ ...p, linkedinUrl: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={4}>
                <TextField
                  fullWidth
                  size="small"
                  label="GitHub URL"
                  disabled={!isOwn}
                  value={form.githubUrl}
                  onChange={(e) => setForm((p) => ({ ...p, githubUrl: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={4}>
                <TextField
                  fullWidth
                  size="small"
                  label="Portfolio URL"
                  disabled={!isOwn}
                  value={form.portfolioUrl}
                  onChange={(e) => setForm((p) => ({ ...p, portfolioUrl: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  fullWidth
                  multiline
                  rows={3}
                  label="Professional Summary"
                  disabled={!isOwn}
                  value={form.summary}
                  onChange={(e) => setForm((p) => ({ ...p, summary: e.target.value }))}
                />
              </Grid>
              {isOwn ? (
                <Grid item xs={12}>
                  <Button type="submit" variant="contained">
                    Save Seeker Profile
                  </Button>
                </Grid>
              ) : null}
            </Grid>
          </form>
        </Paper>
      ) : null}

      {tab === 1 ? (
        <Grid container spacing={3}>
          <Grid item xs={12} md={6}>
            <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
              <Typography variant="h6" fontWeight={700} gutterBottom>
                Skills ({inventory.skills?.length || 0})
              </Typography>
              {isOwn ? (
                <Stack direction="row" spacing={1} sx={{ mb: 2 }}>
                  <Autocomplete
                    fullWidth
                    size="small"
                    options={allSkills}
                    getOptionLabel={catalogLabel}
                    value={selectedSkill}
                    onChange={(_, v) => setSelectedSkill(v)}
                    renderInput={(p) => <TextField {...p} label="Add Skill" />}
                  />
                  <TextField
                    size="small"
                    label="Level"
                    value={skillDegree}
                    onChange={(e) => setSkillDegree(e.target.value)}
                    sx={{ width: 140 }}
                  />
                  <Button variant="contained" onClick={handleAddSkill} disabled={!selectedSkill}>
                    <Add />
                  </Button>
                </Stack>
              ) : null}

              <Stack direction="row" flexWrap="wrap" gap={1}>
                {(inventory.skills || []).map((s) => (
                  <Chip
                    key={s.skillId}
                    label={`${s.skillTitleEn || s.skillTitleAr} (${s.skillDegree || "Listed"})`}
                    onDelete={isOwn ? () => handleDeleteSkill(s.skillId) : undefined}
                  />
                ))}
              </Stack>
            </Paper>
          </Grid>

          <Grid item xs={12} md={6}>
            <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
              <Typography variant="h6" fontWeight={700} gutterBottom>
                Qualifications ({inventory.qualifications?.length || 0})
              </Typography>
              {isOwn ? (
                <Stack direction="row" spacing={1} sx={{ mb: 2 }}>
                  <Autocomplete
                    fullWidth
                    size="small"
                    options={allQuals}
                    getOptionLabel={catalogLabel}
                    value={selectedQual}
                    onChange={(_, v) => setSelectedQual(v)}
                    renderInput={(p) => <TextField {...p} label="Add Qualification" />}
                  />
                  <TextField
                    size="small"
                    label="Degree"
                    value={qualDegree}
                    onChange={(e) => setQualDegree(e.target.value)}
                    sx={{ width: 140 }}
                  />
                  <Button variant="contained" onClick={handleAddQualification} disabled={!selectedQual}>
                    <Add />
                  </Button>
                </Stack>
              ) : null}

              <Stack direction="row" flexWrap="wrap" gap={1}>
                {(inventory.qualifications || []).map((q) => (
                  <Chip
                    key={q.qualificationId}
                    label={`${q.qualificationTitleEn || q.qualificationTitleAr} (${q.qualificationDegree || "Earned"})`}
                    onDelete={isOwn ? () => handleDeleteQual(q.qualificationId) : undefined}
                  />
                ))}
              </Stack>
            </Paper>
          </Grid>
        </Grid>
      ) : null}

      {tab === 2 ? (
        <Box>
          {isOwn ? (
            <Paper variant="outlined" sx={{ p: 2.5, mb: 3, borderRadius: 3 }}>
              <Stack direction={{ xs: "column", sm: "row" }} alignItems="center" justifyContent="space-between" spacing={2}>
                <Box>
                  <Typography fontWeight={700}>Upload Disk-Backed CV (Domain 2403)</Typography>
                  <Typography variant="caption" color="text.secondary">
                    Accepted formats: PDF, DOC, DOCX up to 15 MB. Attached cleanly as snapshot when applying.
                  </Typography>
                </Box>
                <Button
                  component="label"
                  variant="contained"
                  startIcon={<CloudUpload />}
                  disabled={uploadingCv}
                >
                  {uploadingCv ? "Uploading..." : "Upload CV"}
                  <input hidden type="file" accept=".pdf,.doc,.docx" onChange={handleUploadCv} />
                </Button>
              </Stack>
            </Paper>
          ) : null}

          {cvs.length === 0 ? (
            <EmptyState
              title="No CVs uploaded"
              description="Upload a PDF or Word resume so employers can review your snapshot when you apply."
            />
          ) : (
            <Stack spacing={1.5}>
              {cvs.map((cv) => (
                <Paper key={cv.id} variant="outlined" sx={{ p: 2, borderRadius: 2.5 }}>
                  <Stack direction="row" justifyContent="space-between" alignItems="center">
                    <Box>
                      <Typography fontWeight={700}>{cv.fileName}</Typography>
                      <Typography variant="caption" color="text.secondary">
                        FID: {cv.fileFid} · {formatFileSize(cv.fileSize)}
                      </Typography>
                    </Box>
                    <Stack direction="row" spacing={1}>
                      {cv.fileFid ? (
                        <Button
                          size="small"
                          variant="outlined"
                          startIcon={<Download />}
                          onClick={() => fileApi.triggerBrowserDownload(cv.fileFid, cv.fileName)}
                        >
                          Download
                        </Button>
                      ) : null}
                      {isOwn ? (
                        <IconButton
                          size="small"
                          color="error"
                          aria-label="Delete CV"
                          onClick={() => handleDeleteCv(cv.id)}
                        >
                          <Delete fontSize="small" />
                        </IconButton>
                      ) : null}
                    </Stack>
                  </Stack>
                </Paper>
              ))}
            </Stack>
          )}
        </Box>
      ) : null}
    </Box>
  );
}
