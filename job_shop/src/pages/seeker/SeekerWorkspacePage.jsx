import React, { useCallback, useEffect, useState } from "react";
import { useParams } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import {
  Alert,
  Autocomplete,
  Box,
  Button,
  Chip,
  CircularProgress,
  Collapse,
  Grid,
  IconButton,
  LinearProgress,
  MenuItem,
  Paper,
  Stack,
  Tab,
  Tabs,
  TextField,
  Typography,
} from "@mui/material";
import { Add, AutoAwesome, CloudUpload, Delete, Download, ExpandMore } from "@mui/icons-material";
import { FILE_DOMAINS, catalogApi, fileApi, jobSeekerApi } from "../../api";
import { getUserProfile } from "../../store/Auth/Action";
import { useToast } from "../../context/ToastContext";
import { formatFileSize, validateFileForDomain } from "../../utils/fileHelpers";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";
import AuthenticatedFileImage from "../../components/common/AuthenticatedFileImage";

const catalogLabel = (x) =>
  x?.title?.titleEn || x?.title?.titleAr || x?.titleEn || `#${x?.id}`;

const SKILL_LEVEL_OPTIONS = [1, 2, 3, 4, 5, 6, 7, 8, 9, 10];

function mapSkillCategory(level) {
  const n = Number(level);
  if (!Number.isFinite(n) || n <= 0) return "";
  if (n <= 3) return "Beginner";
  if (n <= 7) return "Intermediate";
  return "Advanced";
}

function atsGradeColor(grade) {
  if (grade === "EXCELLENT") return "success";
  if (grade === "GOOD") return "info";
  if (grade === "FAIR") return "warning";
  return "error";
}

function mapProfileToForm(prof) {
  return {
    userName: prof?.userName || "",
    headline: prof?.headline || "",
    summary: prof?.summary || "",
    education: prof?.education || "",
    employmentState: prof?.employmentState || "",
    experience: prof?.experience || "",
    address: prof?.address || "",
    birthDate: prof?.birthDate ? String(prof.birthDate).slice(0, 10) : "",
    linkedinUrl: prof?.linkedinUrl || "",
    githubUrl: prof?.githubUrl || "",
    portfolioUrl: prof?.portfolioUrl || "",
    description: prof?.description || "",
  };
}

export default function SeekerWorkspacePage() {
  const { jobSeekerId } = useParams();
  const dispatch = useDispatch();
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
  const [skillLevel, setSkillLevel] = useState(5);
  const [selectedQual, setSelectedQual] = useState(null);
  const [qualDegree, setQualDegree] = useState("BACHELORS");
  const [uploadingCv, setUploadingCv] = useState(false);
  const [analyzingCvId, setAnalyzingCvId] = useState(null);
  const [expandedCvId, setExpandedCvId] = useState(null);

  const [form, setForm] = useState(() => mapProfileToForm(null));

  const isOwn = !jobSeekerId;

  const loadData = useCallback(async () => {
    setLoading(true);
    setError("");
    try {
      const prof = jobSeekerId
        ? await jobSeekerApi.getProfileById(jobSeekerId)
        : await jobSeekerApi.getMyProfile();
      setProfile(prof);
      setForm(mapProfileToForm(prof));

      const seekerTargetId = jobSeekerId || prof.id;
      const [inv, cvList, skCatalog, qlCatalog] = await Promise.all([
        jobSeekerId
          ? jobSeekerApi.getSkillsAndQualifications(jobSeekerId)
          : jobSeekerApi.getMySkillsAndQualifications(),
        seekerTargetId ? jobSeekerApi.getJobSeekerCvs(seekerTargetId) : Promise.resolve([]),
        catalogApi.getSkills({ size: 100 }),
        catalogApi.getQualifications({ size: 100 }),
      ]);

      setInventory(inv || { skills: [], qualifications: [] });
      const loadedCvs = Array.isArray(cvList) ? cvList : [];
      setCvs(loadedCvs);
      if (loadedCvs[0]?.id) setExpandedCvId((prev) => prev || loadedCvs[0].id);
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
      const payload = {
        ...form,
        birthDate: form.birthDate ? form.birthDate : undefined,
      };
      const updated = await jobSeekerApi.updateMyProfile(payload);
      setProfile(updated);
      setForm(mapProfileToForm(updated));
      dispatch(getUserProfile());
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
        dispatch(getUserProfile());
        showSuccess("Profile photo updated.");
      }
    } catch (err) {
      showError(err?.message || "Photo upload failed.");
    }
  };

  const handleAddSkill = async () => {
    if (!selectedSkill?.id) return;
    const numericLevel = Math.max(1, Math.min(10, Number(skillLevel) || 5));
    const existing = (inventory.skills || [])
      .filter((s) => s.skillId !== selectedSkill.id)
      .map((s) => ({
        skillId: s.skillId,
        skillLevel: s.skillLevel || undefined,
        skillDegree: s.skillDegree,
      }));
    try {
      const updated = await jobSeekerApi.saveMySkillsAndQualifications({
        skills: [...existing, { skillId: selectedSkill.id, skillLevel: numericLevel }],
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

  const handleDeleteSkill = async (entryId) => {
    try {
      await jobSeekerApi.deleteMySkill(entryId);
      setInventory((prev) => ({
        ...prev,
        skills: (prev.skills || []).filter((s) => s.id !== entryId),
      }));
      showSuccess("Skill removed.");
    } catch (err) {
      showError(err?.message || "Could not remove skill.");
    }
  };

  const handleDeleteQual = async (entryId) => {
    try {
      await jobSeekerApi.deleteMyQualification(entryId);
      setInventory((prev) => ({
        ...prev,
        qualifications: (prev.qualifications || []).filter((q) => q.id !== entryId),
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
      if (savedCv?.id) setExpandedCvId(savedCv.id);
      showSuccess(
        savedCv?.atsScore != null
          ? `CV "${file.name}" uploaded — ATS Score: ${savedCv.atsScore}/100.`
          : `CV "${file.name}" uploaded.`
      );
    } catch (err) {
      showError(err?.message || "CV upload failed.");
    } finally {
      setUploadingCv(false);
    }
  };

  const handleAnalyzeCv = async (cvId) => {
    setAnalyzingCvId(cvId);
    try {
      const analyzed = await jobSeekerApi.analyzeMyCv(cvId);
      setCvs((prev) => prev.map((c) => (c.id === cvId ? analyzed : c)));
      setExpandedCvId(cvId);
      showSuccess(`ATS Validation Score: ${analyzed?.atsScore ?? 0}/100 (${analyzed?.atsGrade || "CHECKED"}).`);
    } catch (err) {
      showError(err?.message || "Could not analyze CV.");
    } finally {
      setAnalyzingCvId(null);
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
              <Grid item xs={12} sm={4}>
                <TextField
                  fullWidth
                  size="small"
                  label="Display Username"
                  disabled={!isOwn}
                  value={form.userName}
                  onChange={(e) => setForm((p) => ({ ...p, userName: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={4}>
                <TextField
                  fullWidth
                  size="small"
                  label="Location / Address"
                  disabled={!isOwn}
                  value={form.address}
                  onChange={(e) => setForm((p) => ({ ...p, address: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={4}>
                <TextField
                  fullWidth
                  size="small"
                  type="date"
                  label="Birth Date"
                  InputLabelProps={{ shrink: true }}
                  disabled={!isOwn}
                  value={form.birthDate}
                  onChange={(e) => setForm((p) => ({ ...p, birthDate: e.target.value }))}
                />
              </Grid>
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
                  rows={2}
                  label="Bio / About"
                  disabled={!isOwn}
                  value={form.description}
                  onChange={(e) => setForm((p) => ({ ...p, description: e.target.value }))}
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
                    select
                    size="small"
                    label="Level (1-10)"
                    value={skillLevel}
                    onChange={(e) => setSkillLevel(Number(e.target.value))}
                    sx={{ width: 175 }}
                  >
                    {SKILL_LEVEL_OPTIONS.map((lvl) => (
                      <MenuItem key={lvl} value={lvl}>
                        {lvl}/10 · {mapSkillCategory(lvl)}
                      </MenuItem>
                    ))}
                  </TextField>
                  <Button variant="contained" onClick={handleAddSkill} disabled={!selectedSkill}>
                    <Add />
                  </Button>
                </Stack>
              ) : null}

              <Stack direction="row" flexWrap="wrap" gap={1}>
                {(inventory.skills || []).map((s) => {
                  const cat = s.skillCategory || mapSkillCategory(s.skillLevel);
                  const badge = s.skillLevel
                    ? `${s.skillLevel}/10 · ${cat}`
                    : s.skillDegree || "Listed";
                  return (
                    <Chip
                      key={s.id || s.skillId}
                      label={`${s.skillTitleEn || s.skillTitleAr} (${badge})`}
                      onDelete={isOwn ? () => handleDeleteSkill(s.id) : undefined}
                    />
                  );
                })}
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
                    key={q.id || q.qualificationId}
                    label={`${q.qualificationTitleEn || q.qualificationTitleAr} (${q.qualificationDegree || "Earned"})`}
                    onDelete={isOwn ? () => handleDeleteQual(q.id) : undefined}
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
            <Stack spacing={2}>
              {cvs.map((cv) => {
                const analysis = cv.analysis || null;
                const extracted = analysis?.extractedData || null;
                const breakdown = analysis?.breakdown || null;
                const hasScore = cv.atsScore != null;
                const isExpanded = expandedCvId === cv.id;
                return (
                  <Paper key={cv.id} variant="outlined" sx={{ p: 2.5, borderRadius: 2.5 }}>
                    <Stack direction={{ xs: "column", sm: "row" }} justifyContent="space-between" alignItems={{ sm: "center" }} spacing={1.5}>
                      <Box sx={{ flex: 1 }}>
                        <Stack direction="row" alignItems="center" spacing={1} flexWrap="wrap">
                          <Typography fontWeight={700}>{cv.fileName}</Typography>
                          {hasScore ? (
                            <Chip
                              size="small"
                              color={atsGradeColor(cv.atsGrade)}
                              label={`ATS Score: ${cv.atsScore}/100 · ${cv.atsGrade || ""}`}
                            />
                          ) : (
                            <Chip size="small" variant="outlined" label="ATS Not Checked" />
                          )}
                        </Stack>
                        <Typography variant="caption" color="text.secondary">
                          FID: {cv.fileFid} · {formatFileSize(cv.fileSize)}
                          {extracted?.wordCount ? ` · ${extracted.wordCount} words` : ""}
                        </Typography>
                        {hasScore ? (
                          <LinearProgress
                            variant="determinate"
                            value={Math.max(0, Math.min(100, cv.atsScore))}
                            color={atsGradeColor(cv.atsGrade)}
                            sx={{ mt: 1, height: 6, borderRadius: 3, maxWidth: 320 }}
                          />
                        ) : null}
                      </Box>

                      <Stack direction="row" spacing={1} alignItems="center" flexWrap="wrap">
                        {isOwn ? (
                          <Button
                            size="small"
                            variant="contained"
                            color="secondary"
                            startIcon={<AutoAwesome />}
                            disabled={analyzingCvId === cv.id}
                            onClick={() => handleAnalyzeCv(cv.id)}
                          >
                            {analyzingCvId === cv.id ? "Analyzing..." : hasScore ? "Re-analyze ATS" : "Check ATS Score"}
                          </Button>
                        ) : null}
                        {analysis ? (
                          <Button
                            size="small"
                            variant="text"
                            endIcon={
                              <ExpandMore
                                sx={{
                                  transform: isExpanded ? "rotate(180deg)" : "rotate(0deg)",
                                  transition: "0.2s",
                                }}
                              />
                            }
                            onClick={() => setExpandedCvId(isExpanded ? null : cv.id)}
                          >
                            {isExpanded ? "Hide Report" : "ATS Report"}
                          </Button>
                        ) : null}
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

                    {analysis ? (
                      <Collapse in={isExpanded} unmountOnExit>
                        <Box sx={{ mt: 2.5, pt: 2, borderTop: "1px solid", borderColor: "divider" }}>
                          <Grid container spacing={2}>
                            <Grid item xs={12} md={6}>
                              <Typography variant="subtitle2" fontWeight={700} gutterBottom>
                                Extracted CV Details
                              </Typography>
                              <Stack spacing={0.5} sx={{ mb: 1.5 }}>
                                {extracted?.fullName ? (
                                  <Typography variant="body2"><strong>Candidate:</strong> {extracted.fullName}</Typography>
                                ) : null}
                                {extracted?.email ? (
                                  <Typography variant="body2"><strong>Email:</strong> {extracted.email}</Typography>
                                ) : null}
                                {extracted?.phone ? (
                                  <Typography variant="body2"><strong>Phone:</strong> {extracted.phone}</Typography>
                                ) : null}
                                {extracted?.yearsOfExperience != null ? (
                                  <Typography variant="body2"><strong>Estimated Experience:</strong> {extracted.yearsOfExperience} yrs</Typography>
                                ) : null}
                                {extracted?.educationSummary ? (
                                  <Typography variant="body2"><strong>Education:</strong> {extracted.educationSummary}</Typography>
                                ) : null}
                                {(extracted?.detectedSections || []).length > 0 ? (
                                  <Typography variant="body2">
                                    <strong>Detected Sections:</strong> {extracted.detectedSections.join(", ")}
                                  </Typography>
                                ) : null}
                              </Stack>
                              {(extracted?.extractedSkills || []).length > 0 ? (
                                <Box>
                                  <Typography variant="caption" color="text.secondary" display="block" sx={{ mb: 0.5 }}>
                                    Extracted Skills ({extracted.extractedSkills.length}):
                                  </Typography>
                                  <Stack direction="row" flexWrap="wrap" gap={0.5}>
                                    {extracted.extractedSkills.map((sk) => (
                                      <Chip key={sk} size="small" label={sk} variant="outlined" color="primary" />
                                    ))}
                                  </Stack>
                                </Box>
                              ) : null}
                            </Grid>

                            <Grid item xs={12} md={6}>
                              <Typography variant="subtitle2" fontWeight={700} gutterBottom>
                                ATS Validation Breakdown
                              </Typography>
                              {breakdown ? (
                                <Stack spacing={0.75} sx={{ mb: 1.5 }}>
                                  {[
                                    ["Contact & Links", breakdown.contactScore, breakdown.contactMax],
                                    ["Core Resume Sections", breakdown.sectionsScore, breakdown.sectionsMax],
                                    ["Impact & Action Verbs", breakdown.impactScore, breakdown.impactMax],
                                    ["Skills Density", breakdown.skillsScore, breakdown.skillsMax],
                                    ["Formatting Compliance", breakdown.formattingScore, breakdown.formattingMax],
                                  ].map(([label, val, max]) => (
                                    <Box key={label}>
                                      <Stack direction="row" justifyContent="space-between">
                                        <Typography variant="caption">{label}</Typography>
                                        <Typography variant="caption" fontWeight={700}>{val ?? 0}/{max ?? 0}</Typography>
                                      </Stack>
                                      <LinearProgress
                                        variant="determinate"
                                        value={max ? Math.min(100, ((val || 0) / max) * 100) : 0}
                                        sx={{ height: 5, borderRadius: 2 }}
                                      />
                                    </Box>
                                  ))}
                                </Stack>
                              ) : null}

                              {(analysis.warnings || []).map((w, idx) => (
                                <Alert key={`w-${idx}`} severity="warning" sx={{ mb: 1, py: 0 }}>
                                  {w}
                                </Alert>
                              ))}
                              {(analysis.suggestions || []).length > 0 ? (
                                <Box>
                                  <Typography variant="caption" fontWeight={700} display="block">
                                    ATS Recommendations:
                                  </Typography>
                                  <ul className="mt-1 list-disc pl-5 text-xs text-slate-600">
                                    {analysis.suggestions.map((sg, idx) => (
                                      <li key={`s-${idx}`}>{sg}</li>
                                    ))}
                                  </ul>
                                </Box>
                              ) : null}
                            </Grid>
                          </Grid>
                        </Box>
                      </Collapse>
                    ) : null}
                  </Paper>
                );
              })}
            </Stack>
          )}
        </Box>
      ) : null}
    </Box>
  );
}
