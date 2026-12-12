import React, { useEffect, useState } from "react";
import { useSelector } from "react-redux";
import {
  Autocomplete,
  Button,
  Dialog,
  DialogContent,
  DialogTitle,
  MenuItem,
  Stack,
  TextField,
} from "@mui/material";
import { CloudUpload } from "@mui/icons-material";
import { FILE_DOMAINS, catalogApi, companyApi, fileApi, postApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import { validateFileForDomain } from "../../utils/fileHelpers";
import { ROLES, isAdminRole, normalizeRole } from "../../utils/rbac";

const titleOf = (item) =>
  item?.title?.titleEn || item?.title?.titleAr || item?.title || `#${item?.id}`;

export default function PostComposerDialog({ open, editingPost = null, onClose, onSaved }) {
  const auth = useSelector((state) => state.auth);
  const role = normalizeRole(auth.role || auth.user?.role);
  const { showSuccess, showError } = useToast();

  const [companyFields, setCompanyFields] = useState([]);
  const [templates, setTemplates] = useState([]);
  const [skills, setSkills] = useState([]);
  const [quals, setQuals] = useState([]);
  const [submitting, setSubmitting] = useState(false);

  const [form, setForm] = useState({
    title: "",
    description: "",
    jobRequirements: "",
    location: "",
    employmentType: "FULL_TIME",
    experience: "",
    imageUrl: "",
    companyFieldId: "",
    jobTemplateId: "",
    skillIds: [],
    qualificationIds: [],
  });

  useEffect(() => {
    if (!open) return;

    if (editingPost) {
      setForm({
        title: editingPost.title || "",
        description: editingPost.description || "",
        jobRequirements: editingPost.jobRequirements || "",
        location: editingPost.location || "",
        employmentType: editingPost.employmentType || "FULL_TIME",
        experience: editingPost.experience || "",
        imageUrl: editingPost.imageUrl || "",
        companyFieldId: editingPost.companyFieldId || "",
        jobTemplateId: editingPost.jobTemplateId || "",
        skillIds: (editingPost.skills || []).map((s) => s.id),
        qualificationIds: (editingPost.qualifications || []).map((q) => q.id),
      });
    } else {
      setForm({
        title: "",
        description: "",
        jobRequirements: "",
        location: "",
        employmentType: "FULL_TIME",
        experience: "",
        imageUrl: "",
        companyFieldId: "",
        jobTemplateId: "",
        skillIds: [],
        qualificationIds: [],
      });
    }

    async function loadOptions() {
      try {
        const [sk, ql] = await Promise.all([
          catalogApi.getSkills({ size: 100 }),
          catalogApi.getQualifications({ size: 100 }),
        ]);
        setSkills(Array.isArray(sk) ? sk : []);
        setQuals(Array.isArray(ql) ? ql : []);

        if (isAdminRole(role)) {
          const comp = await companyApi.getMyCompany();
          const flds = await companyApi.getCompanyFields(comp.id);
          setCompanyFields(Array.isArray(flds) ? flds : []);
        } else if (role === ROLES.EMPLOYER) {
          const emp = await companyApi.getMyEmployerProfile();
          if (emp?.id) {
            const ef = await companyApi.getEmployerFields(emp.id);
            setCompanyFields(
              (Array.isArray(ef) ? ef : []).map((f) => ({
                id: f.companyFieldId,
                fieldTitle: f.fieldTitle,
                jobs: f.jobs,
              }))
            );
          }
        }
        if (editingPost?.companyFieldId) {
          const jobs = await companyApi.getCompanyFieldJobs(editingPost.companyFieldId).catch(() => []);
          setTemplates(Array.isArray(jobs) ? jobs : []);
        }
      } catch {
        // leave options empty gracefully
      }
    }

    loadOptions();
  }, [open, editingPost, role]);

  const handleFieldSelect = async (companyFieldId) => {
    setForm((p) => ({ ...p, companyFieldId, jobTemplateId: "" }));
    if (!companyFieldId) return;
    try {
      const jobs = await companyApi.getCompanyFieldJobs(companyFieldId);
      setTemplates(Array.isArray(jobs) ? jobs : []);
    } catch {
      setTemplates([]);
    }
  };

  const handleTemplateSelect = async (jobTemplateId) => {
    setForm((p) => ({ ...p, jobTemplateId }));
    if (!jobTemplateId) return;
    try {
      const tpl = await catalogApi.getJobTemplateById(jobTemplateId);
      setForm((prev) => ({
        ...prev,
        jobTemplateId,
        title: prev.title || tpl?.title?.titleEn || "",
        description: prev.description || tpl?.description?.descriptionEn || "",
        skillIds: (tpl?.skills || []).map((s) => s.id),
        qualificationIds: (tpl?.qualifications || []).map((q) => q.id),
      }));
    } catch {
      // ignore
    }
  };

  const handleBannerUpload = async (e) => {
    const file = e.target.files?.[0];
    if (!file) return;
    const check = validateFileForDomain(file, FILE_DOMAINS.POST_BANNER);
    if (!check.valid) {
      showError(check.error);
      return;
    }
    try {
      const uploaded = await fileApi.uploadFile(FILE_DOMAINS.POST_BANNER, file);
      if (uploaded?.fid) {
        setForm((p) => ({ ...p, imageUrl: fileApi.getDownloadPath(uploaded.fid) }));
        showSuccess("Post banner uploaded.");
      }
    } catch (err) {
      showError(err?.message || "Banner upload failed.");
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    setSubmitting(true);
    try {
      const payload = {
        ...form,
        companyFieldId: Number(form.companyFieldId),
        jobTemplateId: form.jobTemplateId ? Number(form.jobTemplateId) : undefined,
      };
      const saved = editingPost
        ? await postApi.updatePost(editingPost.id, payload)
        : await postApi.createPost(payload);
      showSuccess(editingPost ? "Job post updated." : "Job post published.");
      onSaved(saved);
      onClose();
    } catch (err) {
      showError(err?.message || "Could not save job post.");
    } finally {
      setSubmitting(false);
    }
  };

  return (
    <Dialog open={open} onClose={onClose} fullWidth maxWidth="sm">
      <DialogTitle fontWeight={800}>
        {editingPost ? "Edit Job Post" : "Publish New Job Post"}
      </DialogTitle>
      <DialogContent>
        <form onSubmit={handleSubmit}>
          <Stack spacing={2} sx={{ mt: 1 }}>
            <TextField
              select
              required
              size="small"
              label="Company Hiring Field"
              value={form.companyFieldId}
              onChange={(e) => handleFieldSelect(e.target.value)}
            >
              {companyFields.map((cf) => (
                <MenuItem key={cf.id} value={cf.id}>
                  {cf.fieldTitle || `Company Field #${cf.id}`}
                </MenuItem>
              ))}
            </TextField>

            {templates.length > 0 ? (
              <TextField
                select
                size="small"
                label="Job Template (Auto-fills skills)"
                value={form.jobTemplateId}
                onChange={(e) => handleTemplateSelect(e.target.value)}
              >
                <MenuItem value="">Custom Post</MenuItem>
                {templates.map((t) => (
                  <MenuItem key={t.jobTemplateId || t.id} value={t.jobTemplateId || t.id}>
                    {titleOf(t)}
                  </MenuItem>
                ))}
              </TextField>
            ) : null}

            <TextField
              required
              size="small"
              label="Job Title"
              value={form.title}
              onChange={(e) => setForm((p) => ({ ...p, title: e.target.value }))}
            />

            <Stack direction="row" spacing={1.5}>
              <TextField
                fullWidth
                size="small"
                label="Location"
                value={form.location}
                onChange={(e) => setForm((p) => ({ ...p, location: e.target.value }))}
              />
              <TextField
                select
                fullWidth
                size="small"
                label="Employment Type"
                value={form.employmentType}
                onChange={(e) => setForm((p) => ({ ...p, employmentType: e.target.value }))}
              >
                <MenuItem value="FULL_TIME">Full Time</MenuItem>
                <MenuItem value="PART_TIME">Part Time</MenuItem>
                <MenuItem value="REMOTE">Remote</MenuItem>
                <MenuItem value="HYBRID">Hybrid</MenuItem>
                <MenuItem value="INTERNSHIP">Internship</MenuItem>
              </TextField>
            </Stack>

            <TextField
              size="small"
              label="Experience Requirement (e.g. 2+ years)"
              value={form.experience}
              onChange={(e) => setForm((p) => ({ ...p, experience: e.target.value }))}
            />

            <TextField
              multiline
              rows={3}
              size="small"
              label="Role Description"
              value={form.description}
              onChange={(e) => setForm((p) => ({ ...p, description: e.target.value }))}
            />

            <Autocomplete
              multiple
              options={skills}
              getOptionLabel={titleOf}
              value={skills.filter((s) => form.skillIds.includes(s.id))}
              onChange={(_, val) => setForm((p) => ({ ...p, skillIds: val.map((v) => v.id) }))}
              renderInput={(p) => <TextField {...p} size="small" label="Required Skills" />}
            />

            <Autocomplete
              multiple
              options={quals}
              getOptionLabel={titleOf}
              value={quals.filter((q) => form.qualificationIds.includes(q.id))}
              onChange={(_, val) =>
                setForm((p) => ({ ...p, qualificationIds: val.map((v) => v.id) }))
              }
              renderInput={(p) => <TextField {...p} size="small" label="Required Qualifications" />}
            />

            <Button component="label" size="small" variant="outlined" startIcon={<CloudUpload />}>
              {form.imageUrl ? "Banner Attached" : "Upload Post Banner (Optional)"}
              <input hidden type="file" accept=".jpg,.jpeg,.png,.webp" onChange={handleBannerUpload} />
            </Button>

            <Stack direction="row" justifyContent="flex-end" spacing={1}>
              <Button color="inherit" onClick={onClose}>
                Cancel
              </Button>
              <Button type="submit" variant="contained" disabled={submitting}>
                {submitting ? "Publishing..." : editingPost ? "Save Changes" : "Publish Post"}
              </Button>
            </Stack>
          </Stack>
        </form>
      </DialogContent>
    </Dialog>
  );
}
