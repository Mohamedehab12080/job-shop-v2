import React, { useCallback, useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch } from "react-redux";
import { getUserProfile } from "../../store/Auth/Action";
import {
  Autocomplete,
  Box,
  Button,
  Chip,
  CircularProgress,
  Dialog,
  DialogContent,
  DialogTitle,
  Grid,
  IconButton,
  MenuItem,
  Paper,
  Stack,
  Tab,
  Tabs,
  TextField,
  Typography,
} from "@mui/material";
import { Add, Delete, Edit, OpenInNew } from "@mui/icons-material";
import { catalogApi, companyApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";
import ConfirmDialog from "../../components/common/ConfirmDialog";
import PostComposerDialog from "../../components/posts/PostComposerDialog";

const labelOf = (item) =>
  item?.title?.titleEn || item?.title?.titleAr || item?.fieldTitle || item?.title || `#${item?.id}`;

export default function CompanyDashboardPage() {
  const navigate = useNavigate();
  const dispatch = useDispatch();
  const { showSuccess, showError } = useToast();
  const [tab, setTab] = useState(0);
  const [loading, setLoading] = useState(true);
  const [company, setCompany] = useState(null);
  const [fields, setFields] = useState([]);
  const [employers, setEmployers] = useState([]);

  const [catalogFields, setCatalogFields] = useState([]);
  const [skills, setSkills] = useState([]);
  const [quals, setQuals] = useState([]);
  const [templates, setTemplates] = useState([]);

  const [profileForm, setProfileForm] = useState({
    companyName: "",
    description: "",
    website: "",
    industry: "",
    headquarters: "",
    address: "",
  });

  const [fieldModal, setFieldModal] = useState({
    open: false,
    editingId: null,
    fieldId: "",
    skillIds: [],
    qualificationIds: [],
    jobTemplateIds: [],
  });

  const [employerModal, setEmployerModal] = useState({
    open: false,
    userName: "",
    email: "",
    password: "",
    title: "",
    department: "",
    address: "",
    companyFieldIds: [],
  });

  const [assignModal, setAssignModal] = useState({
    open: false,
    employerId: null,
    companyFieldIds: [],
  });

  const [confirmDelete, setConfirmDelete] = useState({ open: false, type: "", id: null, label: "" });
  const [composerOpen, setComposerOpen] = useState(false);

  const loadWorkspace = useCallback(async () => {
    setLoading(true);
    try {
      const myComp = await companyApi.getMyCompany();
      setCompany(myComp);
      setProfileForm({
        companyName: myComp.companyName || "",
        description: myComp.description || "",
        website: myComp.website || "",
        industry: myComp.industry || "",
        headquarters: myComp.headquarters || myComp.address || "",
        address: myComp.address || myComp.headquarters || "",
      });

      const [flds, emps, availFlds, sk, ql, tpl] = await Promise.all([
        companyApi.getCompanyFields(myComp.id),
        companyApi.getCompanyEmployers(myComp.id),
        catalogApi.getFields({ availableForCompany: true, size: 100 }),
        catalogApi.getSkills({ size: 100 }),
        catalogApi.getQualifications({ size: 100 }),
        catalogApi.getJobTemplates({ size: 100 }),
      ]);
      setFields(Array.isArray(flds) ? flds : []);
      setEmployers(Array.isArray(emps) ? emps : []);
      setCatalogFields(Array.isArray(availFlds) ? availFlds : []);
      setSkills(Array.isArray(sk) ? sk : []);
      setQuals(Array.isArray(ql) ? ql : []);
      setTemplates(Array.isArray(tpl) ? tpl : []);
    } catch (err) {
      showError(err?.message || "Failed to load company workspace.");
    } finally {
      setLoading(false);
    }
  }, [showError]);

  useEffect(() => {
    loadWorkspace();
  }, [loadWorkspace]);

  const handleSaveProfile = async (e) => {
    e.preventDefault();
    try {
      const updated = await companyApi.updateMyCompany(profileForm);
      setCompany(updated);
      setProfileForm({
        companyName: updated.companyName || "",
        description: updated.description || "",
        website: updated.website || "",
        industry: updated.industry || "",
        headquarters: updated.headquarters || updated.address || "",
        address: updated.address || updated.headquarters || "",
      });
      dispatch(getUserProfile());
      showSuccess("Company profile saved.");
    } catch (err) {
      showError(err?.message || "Could not update company profile.");
    }
  };

  const handleSaveField = async (e) => {
    e.preventDefault();
    try {
      if (fieldModal.editingId) {
        await companyApi.updateCompanyField(fieldModal.editingId, {
          skillIds: fieldModal.skillIds,
          qualificationIds: fieldModal.qualificationIds,
          jobTemplateIds: fieldModal.jobTemplateIds,
        });
        showSuccess("Company field updated.");
      } else {
        await companyApi.createCompanyField({
          fieldId: Number(fieldModal.fieldId),
          skillIds: fieldModal.skillIds,
          qualificationIds: fieldModal.qualificationIds,
          jobTemplateIds: fieldModal.jobTemplateIds,
        });
        showSuccess("Company field added.");
      }
      setFieldModal({
        open: false,
        editingId: null,
        fieldId: "",
        skillIds: [],
        qualificationIds: [],
        jobTemplateIds: [],
      });
      loadWorkspace();
    } catch (err) {
      showError(err?.message || "Failed to save company field.");
    }
  };

  const handleProvisionEmployer = async (e) => {
    e.preventDefault();
    try {
      await companyApi.provisionEmployer({
        userName: employerModal.userName.trim(),
        email: employerModal.email.trim(),
        password: employerModal.password,
        title: employerModal.title.trim() || undefined,
        department: employerModal.department.trim() || undefined,
        address: employerModal.address.trim() || undefined,
        companyFieldIds: employerModal.companyFieldIds,
      });
      setEmployerModal({
        open: false,
        userName: "",
        email: "",
        password: "",
        title: "",
        department: "",
        address: "",
        companyFieldIds: [],
      });
      showSuccess("Employer account provisioned.");
      loadWorkspace();
    } catch (err) {
      showError(err?.message || "Could not provision employer.");
    }
  };

  const handleAssignFields = async () => {
    try {
      await companyApi.assignEmployerFields(assignModal.employerId, assignModal.companyFieldIds);
      setAssignModal({ open: false, employerId: null, companyFieldIds: [] });
      showSuccess("Assigned fields updated.");
      loadWorkspace();
    } catch (err) {
      showError(err?.message || "Could not update assigned fields.");
    }
  };

  const handleConfirmDelete = async () => {
    try {
      if (confirmDelete.type === "field") {
        await companyApi.deleteCompanyField(confirmDelete.id);
        showSuccess("Company field deleted.");
      } else if (confirmDelete.type === "employer") {
        await companyApi.deleteEmployer(confirmDelete.id);
        showSuccess("Employer removed.");
      }
      setConfirmDelete({ open: false, type: "", id: null, label: "" });
      loadWorkspace();
    } catch (err) {
      showError(err?.message || "Delete operation failed.");
    }
  };

  if (loading) {
    return (
      <Box className="flex justify-center py-16">
        <CircularProgress />
      </Box>
    );
  }

  return (
    <Box>
      <PageHeader
        title={company?.companyName || "Company Dashboard"}
        subtitle="Configure company domains, curated templates, and employer hiring permissions."
        actions={
          <Stack direction="row" spacing={1}>
            <Button variant="contained" startIcon={<Add />} onClick={() => setComposerOpen(true)}>
              Publish Job Post
            </Button>
            {company?.id ? (
              <Button
                variant="outlined"
                endIcon={<OpenInNew />}
                onClick={() => navigate(`/companies/${company.id}`)}
              >
                Public View
              </Button>
            ) : null}
          </Stack>
        }
      />

      <Paper variant="outlined" sx={{ mb: 3, borderRadius: 3 }}>
        <Tabs value={tab} onChange={(_, v) => setTab(v)}>
          <Tab label="Company Profile" />
          <Tab label={`Fields & Templates (${fields.length})`} />
          <Tab label={`Employers (${employers.length})`} />
        </Tabs>
      </Paper>

      {tab === 0 ? (
        <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
          <form onSubmit={handleSaveProfile}>
            <Grid container spacing={2}>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  label="Company Name"
                  value={profileForm.companyName}
                  onChange={(e) => setProfileForm((p) => ({ ...p, companyName: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  label="Industry"
                  value={profileForm.industry}
                  onChange={(e) => setProfileForm((p) => ({ ...p, industry: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  label="Website"
                  value={profileForm.website}
                  onChange={(e) => setProfileForm((p) => ({ ...p, website: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12} sm={6}>
                <TextField
                  fullWidth
                  label="Headquarters / Address"
                  value={profileForm.headquarters || profileForm.address}
                  onChange={(e) =>
                    setProfileForm((p) => ({ ...p, headquarters: e.target.value, address: e.target.value }))
                  }
                />
              </Grid>
              <Grid item xs={12}>
                <TextField
                  fullWidth
                  multiline
                  rows={3}
                  label="Company Description"
                  value={profileForm.description}
                  onChange={(e) => setProfileForm((p) => ({ ...p, description: e.target.value }))}
                />
              </Grid>
              <Grid item xs={12}>
                <Button type="submit" variant="contained">
                  Save Company Profile
                </Button>
              </Grid>
            </Grid>
          </form>
        </Paper>
      ) : null}

      {tab === 1 ? (
        <Box>
          <Box className="mb-4 flex justify-end">
            <Button
              variant="contained"
              startIcon={<Add />}
              onClick={() =>
                setFieldModal({
                  open: true,
                  editingId: null,
                  fieldId: "",
                  skillIds: [],
                  qualificationIds: [],
                  jobTemplateIds: [],
                })
              }
            >
              Add Company Field
            </Button>
          </Box>

          {fields.length === 0 ? (
            <EmptyState
              title="No company fields configured"
              description="Link career fields from the platform catalog so your employers can publish structured job posts."
            />
          ) : (
            <Grid container spacing={2}>
              {fields.map((cf) => (
                <Grid item xs={12} md={6} key={cf.id}>
                  <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
                    <Stack direction="row" justifyContent="space-between" alignItems="center">
                      <Typography variant="h6" fontWeight={700}>
                        {cf.fieldTitle || `Field #${cf.fieldId}`}
                      </Typography>
                      <Stack direction="row">
                        <IconButton
                          aria-label="Edit company field"
                          onClick={() =>
                            setFieldModal({
                              open: true,
                              editingId: cf.id,
                              fieldId: cf.fieldId,
                              skillIds: (cf.skills || []).map((s) => s.skillId),
                              qualificationIds: (cf.qualifications || []).map((q) => q.qualificationId),
                              jobTemplateIds: (cf.jobs || []).map((j) => j.jobTemplateId),
                            })
                          }
                        >
                          <Edit fontSize="small" />
                        </IconButton>
                        <IconButton
                          color="error"
                          aria-label="Delete company field"
                          onClick={() =>
                            setConfirmDelete({
                              open: true,
                              type: "field",
                              id: cf.id,
                              label: cf.fieldTitle || `Field #${cf.id}`,
                            })
                          }
                        >
                          <Delete fontSize="small" />
                        </IconButton>
                      </Stack>
                    </Stack>
                    <Typography variant="caption" color="text.secondary" display="block" sx={{ mb: 1 }}>
                      Skills ({cf.skills?.length || 0}) · Qualifications ({cf.qualifications?.length || 0}) · Job Templates ({cf.jobs?.length || 0})
                    </Typography>
                    <Stack direction="row" flexWrap="wrap" gap={0.5}>
                      {(cf.skills || []).map((s) => (
                        <Chip key={s.skillId} size="small" label={s.title} />
                      ))}
                    </Stack>
                  </Paper>
                </Grid>
              ))}
            </Grid>
          )}
        </Box>
      ) : null}

      {tab === 2 ? (
        <Box>
          <Box className="mb-4 flex justify-end">
            <Button
              variant="contained"
              startIcon={<Add />}
              onClick={() => setEmployerModal((p) => ({ ...p, open: true }))}
            >
              Provision Employer
            </Button>
          </Box>
          {employers.length === 0 ? (
            <EmptyState
              title="No employers yet"
              description="Provision recruiter/employer seats scoped to your company fields."
            />
          ) : (
            <Grid container spacing={2}>
              {employers.map((emp) => (
                <Grid item xs={12} md={6} key={emp.id}>
                  <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
                    <Stack direction="row" justifyContent="space-between" alignItems="flex-start">
                      <Box>
                        <Typography variant="subtitle1" fontWeight={700}>
                          {emp.userName}
                        </Typography>
                        <Typography variant="body2" color="text.secondary">
                          {emp.title || "Recruiter"} {emp.department ? `· ${emp.department}` : ""}
                        </Typography>
                        <Typography variant="caption" color="text.secondary">
                          {emp.email}
                        </Typography>
                      </Box>
                      <Stack direction="row" spacing={1}>
                        <Button
                          size="small"
                          variant="outlined"
                          onClick={() =>
                            setAssignModal({
                              open: true,
                              employerId: emp.id,
                              companyFieldIds: (emp.assignedFields || []).map((af) => af.companyFieldId),
                            })
                          }
                        >
                          Fields
                        </Button>
                        <IconButton
                          size="small"
                          color="error"
                          aria-label="Delete employer"
                          onClick={() =>
                            setConfirmDelete({
                              open: true,
                              type: "employer",
                              id: emp.id,
                              label: emp.userName,
                            })
                          }
                        >
                          <Delete fontSize="small" />
                        </IconButton>
                      </Stack>
                    </Stack>
                    <Stack direction="row" flexWrap="wrap" gap={0.5} sx={{ mt: 1.5 }}>
                      {(emp.assignedFields || []).map((af) => (
                        <Chip key={af.id} size="small" label={af.fieldTitle} variant="outlined" />
                      ))}
                    </Stack>
                  </Paper>
                </Grid>
              ))}
            </Grid>
          )}
        </Box>
      ) : null}

      {/* Add/Edit Company Field Dialog */}
      <Dialog
        open={fieldModal.open}
        onClose={() => setFieldModal((p) => ({ ...p, open: false }))}
        fullWidth
        maxWidth="sm"
      >
        <DialogTitle fontWeight={700}>
          {fieldModal.editingId ? "Update Company Field" : "Add Company Field"}
        </DialogTitle>
        <DialogContent>
          <form onSubmit={handleSaveField}>
            <Stack spacing={2} sx={{ mt: 1 }}>
              {!fieldModal.editingId ? (
                <TextField
                  select
                  required
                  size="small"
                  label="Catalog Field"
                  value={fieldModal.fieldId}
                  onChange={(e) => setFieldModal((p) => ({ ...p, fieldId: e.target.value }))}
                >
                  {catalogFields.map((f) => (
                    <MenuItem key={f.id} value={f.id}>
                      {labelOf(f)}
                    </MenuItem>
                  ))}
                </TextField>
              ) : null}

              <Autocomplete
                multiple
                options={skills}
                getOptionLabel={labelOf}
                value={skills.filter((s) => fieldModal.skillIds.includes(s.id))}
                onChange={(_, val) =>
                  setFieldModal((p) => ({ ...p, skillIds: val.map((v) => v.id) }))
                }
                renderInput={(params) => <TextField {...params} size="small" label="Skills" />}
              />

              <Autocomplete
                multiple
                options={quals}
                getOptionLabel={labelOf}
                value={quals.filter((q) => fieldModal.qualificationIds.includes(q.id))}
                onChange={(_, val) =>
                  setFieldModal((p) => ({ ...p, qualificationIds: val.map((v) => v.id) }))
                }
                renderInput={(params) => <TextField {...params} size="small" label="Qualifications" />}
              />

              <Autocomplete
                multiple
                options={templates}
                getOptionLabel={labelOf}
                value={templates.filter((t) => fieldModal.jobTemplateIds.includes(t.id))}
                onChange={(_, val) =>
                  setFieldModal((p) => ({ ...p, jobTemplateIds: val.map((v) => v.id) }))
                }
                renderInput={(params) => <TextField {...params} size="small" label="Job Templates" />}
              />

              <Stack direction="row" justifyContent="flex-end" spacing={1}>
                <Button color="inherit" onClick={() => setFieldModal((p) => ({ ...p, open: false }))}>
                  Cancel
                </Button>
                <Button type="submit" variant="contained">
                  Save
                </Button>
              </Stack>
            </Stack>
          </form>
        </DialogContent>
      </Dialog>

      {/* Provision Employer Dialog */}
      <Dialog
        open={employerModal.open}
        onClose={() => setEmployerModal((p) => ({ ...p, open: false }))}
        fullWidth
        maxWidth="sm"
      >
        <DialogTitle fontWeight={700}>Provision Employer Account</DialogTitle>
        <DialogContent>
          <form onSubmit={handleProvisionEmployer}>
            <Stack spacing={2} sx={{ mt: 1 }}>
              <TextField
                required
                size="small"
                label="Username"
                value={employerModal.userName}
                onChange={(e) => setEmployerModal((p) => ({ ...p, userName: e.target.value }))}
              />
              <TextField
                required
                type="email"
                size="small"
                label="Work Email"
                value={employerModal.email}
                onChange={(e) => setEmployerModal((p) => ({ ...p, email: e.target.value }))}
              />
              <TextField
                required
                type="password"
                size="small"
                label="Temporary Password"
                value={employerModal.password}
                onChange={(e) => setEmployerModal((p) => ({ ...p, password: e.target.value }))}
              />
              <Stack direction="row" spacing={1.5}>
                <TextField
                  fullWidth
                  size="small"
                  label="Job Title"
                  value={employerModal.title}
                  onChange={(e) => setEmployerModal((p) => ({ ...p, title: e.target.value }))}
                />
                <TextField
                  fullWidth
                  size="small"
                  label="Department"
                  value={employerModal.department}
                  onChange={(e) => setEmployerModal((p) => ({ ...p, department: e.target.value }))}
                />
              </Stack>
              <Autocomplete
                multiple
                options={fields}
                getOptionLabel={(cf) => cf.fieldTitle || `Field #${cf.id}`}
                value={fields.filter((cf) => employerModal.companyFieldIds.includes(cf.id))}
                onChange={(_, val) =>
                  setEmployerModal((p) => ({ ...p, companyFieldIds: val.map((v) => v.id) }))
                }
                renderInput={(params) => (
                  <TextField {...params} size="small" label="Assigned Company Fields" />
                )}
              />
              <Stack direction="row" justifyContent="flex-end" spacing={1}>
                <Button color="inherit" onClick={() => setEmployerModal((p) => ({ ...p, open: false }))}>
                  Cancel
                </Button>
                <Button type="submit" variant="contained">
                  Create Employer
                </Button>
              </Stack>
            </Stack>
          </form>
        </DialogContent>
      </Dialog>

      {/* Assign Employer Fields Dialog */}
      <Dialog
        open={assignModal.open}
        onClose={() => setAssignModal({ open: false, employerId: null, companyFieldIds: [] })}
        fullWidth
        maxWidth="xs"
      >
        <DialogTitle fontWeight={700}>Assign Company Fields</DialogTitle>
        <DialogContent>
          <Stack spacing={2} sx={{ mt: 1 }}>
            <Autocomplete
              multiple
              options={fields}
              getOptionLabel={(cf) => cf.fieldTitle || `Field #${cf.id}`}
              value={fields.filter((cf) => assignModal.companyFieldIds.includes(cf.id))}
              onChange={(_, val) =>
                setAssignModal((p) => ({ ...p, companyFieldIds: val.map((v) => v.id) }))
              }
              renderInput={(params) => <TextField {...params} size="small" label="Allowed Fields" />}
            />
            <Stack direction="row" justifyContent="flex-end" spacing={1}>
              <Button
                color="inherit"
                onClick={() => setAssignModal({ open: false, employerId: null, companyFieldIds: [] })}
              >
                Cancel
              </Button>
              <Button variant="contained" onClick={handleAssignFields}>
                Save
              </Button>
            </Stack>
          </Stack>
        </DialogContent>
      </Dialog>

      <ConfirmDialog
        open={confirmDelete.open}
        title="Confirm Removal"
        message={`Remove ${confirmDelete.label}? This action cannot be undone.`}
        onCancel={() => setConfirmDelete({ open: false, type: "", id: null, label: "" })}
        onConfirm={handleConfirmDelete}
      />

      <PostComposerDialog
        open={composerOpen}
        onClose={() => setComposerOpen(false)}
        onSaved={() => {}}
      />
    </Box>
  );
}
