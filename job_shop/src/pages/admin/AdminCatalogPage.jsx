import React, { useCallback, useEffect, useState } from "react";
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
  InputAdornment,
  MenuItem,
  Paper,
  Stack,
  Tab,
  Tabs,
  TextField,
  Typography,
} from "@mui/material";
import { Add, AutoAwesome, Refresh, Search } from "@mui/icons-material";
import { catalogApi, matchingApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";

const TAB_KEYS = ["skills", "qualifications", "fields", "templates"];

export default function AdminCatalogPage() {
  const { showSuccess, showError } = useToast();
  const [tab, setTab] = useState(0);
  const [query, setQuery] = useState("");
  const [items, setItems] = useState([]);
  const [allSkills, setAllSkills] = useState([]);
  const [allQuals, setAllQuals] = useState([]);
  const [allFields, setAllFields] = useState([]);
  const [loading, setLoading] = useState(false);
  const [retraining, setRetraining] = useState(false);
  const [createOpen, setCreateOpen] = useState(false);
  const [form, setForm] = useState({
    titleEn: "",
    titleAr: "",
    descriptionEn: "",
    descriptionAr: "",
    fieldId: "",
    selectedSkills: [],
    selectedQuals: [],
  });

  const activeKey = TAB_KEYS[tab];

  const loadReferenceLookups = useCallback(async () => {
    try {
      const [sk, ql, fl] = await Promise.all([
        catalogApi.getSkills({ size: 200 }),
        catalogApi.getQualifications({ size: 200 }),
        catalogApi.getFields({ size: 200 }),
      ]);
      setAllSkills(Array.isArray(sk) ? sk : []);
      setAllQuals(Array.isArray(ql) ? ql : []);
      setAllFields(Array.isArray(fl) ? fl : []);
    } catch {
      // ignore initial lookup fetch errors cleanly
    }
  }, []);

  const loadActiveList = useCallback(async () => {
    setLoading(true);
    try {
      const q = query.trim() || undefined;
      let data = [];
      if (activeKey === "skills") data = await catalogApi.getSkills({ query: q, size: 100 });
      if (activeKey === "qualifications") data = await catalogApi.getQualifications({ query: q, size: 100 });
      if (activeKey === "fields") data = await catalogApi.getFields({ query: q, size: 100 });
      if (activeKey === "templates") data = await catalogApi.getJobTemplates({ query: q, size: 100 });
      setItems(Array.isArray(data) ? data : []);
    } catch (err) {
      showError(err?.message || "Failed to load catalog entries.");
      setItems([]);
    } finally {
      setLoading(false);
    }
  }, [activeKey, query, showError]);

  useEffect(() => {
    loadReferenceLookups();
  }, [loadReferenceLookups]);

  useEffect(() => {
    const t = setTimeout(loadActiveList, 200);
    return () => clearTimeout(t);
  }, [loadActiveList]);

  const handleRetrain = async () => {
    setRetraining(true);
    try {
      const res = await matchingApi.retrainAiModel();
      const acc = res?.accuracy ? `${Math.round(res.accuracy * 100)}% accuracy` : res?.status;
      showSuccess(`AI model retrained (${acc}, corpus: ${res?.corpusSize ?? "-"}).`);
    } catch (err) {
      showError(err?.message || "AI retrain failed.");
    } finally {
      setRetraining(false);
    }
  };

  const handleCreate = async (e) => {
    e.preventDefault();
    const title = {
      titleEn: form.titleEn.trim() || form.titleAr.trim(),
      titleAr: form.titleAr.trim() || form.titleEn.trim(),
    };
    const description = {
      descriptionEn: form.descriptionEn.trim(),
      descriptionAr: form.descriptionAr.trim() || form.descriptionEn.trim(),
    };

    try {
      if (activeKey === "skills") await catalogApi.createSkill({ title });
      if (activeKey === "qualifications") await catalogApi.createQualification({ title });
      if (activeKey === "fields") await catalogApi.createField({ title, description });
      if (activeKey === "templates") {
        await catalogApi.createJobTemplate({
          fieldId: form.fieldId ? Number(form.fieldId) : undefined,
          title,
          description,
          skillIds: form.selectedSkills.map((s) => s.id),
          qualificationIds: form.selectedQuals.map((q) => q.id),
        });
      }
      setCreateOpen(false);
      setForm({
        titleEn: "",
        titleAr: "",
        descriptionEn: "",
        descriptionAr: "",
        fieldId: "",
        selectedSkills: [],
        selectedQuals: [],
      });
      showSuccess("Catalog item created.");
      loadActiveList();
      loadReferenceLookups();
    } catch (err) {
      showError(err?.message || "Failed to create catalog entry.");
    }
  };

  const renderTitle = (item) =>
    item?.title?.titleEn || item?.title?.titleAr || item?.titleEn || `#${item?.id}`;

  return (
    <Box>
      <PageHeader
        title="Platform Catalog &amp; AI Governance"
        subtitle="Manage canonical skills, qualifications, career fields, job templates, and retrain the ML model."
        actions={
          <Stack direction="row" spacing={1.5}>
            <Button
              variant="outlined"
              color="secondary"
              startIcon={<AutoAwesome />}
              onClick={handleRetrain}
              disabled={retraining}
            >
              {retraining ? "Retraining..." : "Retrain AI Model"}
            </Button>
            <Button variant="contained" startIcon={<Add />} onClick={() => setCreateOpen(true)}>
              New Entry
            </Button>
          </Stack>
        }
      />

      <Paper variant="outlined" sx={{ mb: 3, borderRadius: 3 }}>
        <Tabs value={tab} onChange={(_, v) => setTab(v)} variant="scrollable" scrollButtons="auto">
          <Tab label="Skills" />
          <Tab label="Qualifications" />
          <Tab label="Career Fields" />
          <Tab label="Job Templates" />
        </Tabs>
      </Paper>

      <Stack direction="row" spacing={1.5} sx={{ mb: 2.5 }}>
        <TextField
          fullWidth
          size="small"
          placeholder={`Filter ${activeKey}...`}
          value={query}
          onChange={(e) => setQuery(e.target.value)}
          InputProps={{
            startAdornment: (
              <InputAdornment position="start">
                <Search fontSize="small" />
              </InputAdornment>
            ),
          }}
        />
        <Button variant="outlined" startIcon={<Refresh />} onClick={loadActiveList}>
          Refresh
        </Button>
      </Stack>

      {loading ? (
        <Box className="flex justify-center py-12">
          <CircularProgress />
        </Box>
      ) : items.length === 0 ? (
        <EmptyState
          title={`No ${activeKey} found`}
          description="Create a new canonical catalog entry to make it available across companies and job seekers."
        />
      ) : (
        <Grid container spacing={2}>
          {items.map((item) => (
            <Grid item xs={12} sm={6} key={item.id}>
              <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3, height: "100%" }}>
                <Stack direction="row" justifyContent="space-between" alignItems="flex-start" spacing={1}>
                  <Box>
                    <Typography variant="subtitle1" fontWeight={700}>
                      {renderTitle(item)}
                    </Typography>
                    {item.fieldTitle?.titleEn || item.fieldTitle?.titleAr ? (
                      <Typography variant="caption" color="primary" fontWeight={600}>
                        Field: {item.fieldTitle?.titleEn || item.fieldTitle?.titleAr}
                      </Typography>
                    ) : null}
                  </Box>
                  <Chip size="small" label={`#${item.id}`} variant="outlined" />
                </Stack>
                {item.description?.descriptionEn ? (
                  <Typography variant="body2" color="text.secondary" sx={{ mt: 1 }}>
                    {item.description.descriptionEn}
                  </Typography>
                ) : null}
                {Array.isArray(item.skills) && item.skills.length > 0 ? (
                  <Stack direction="row" flexWrap="wrap" gap={0.5} sx={{ mt: 1.5 }}>
                    {item.skills.map((s) => (
                      <Chip key={s.id} size="small" label={renderTitle(s)} />
                    ))}
                  </Stack>
                ) : null}
              </Paper>
            </Grid>
          ))}
        </Grid>
      )}

      <Dialog open={createOpen} onClose={() => setCreateOpen(false)} fullWidth maxWidth="sm">
        <DialogTitle fontWeight={700}>Create {activeKey.slice(0, -1)}</DialogTitle>
        <DialogContent>
          <form onSubmit={handleCreate}>
            <Stack spacing={2} sx={{ mt: 1 }}>
              <TextField
                required
                fullWidth
                size="small"
                label="Title (English)"
                value={form.titleEn}
                onChange={(e) => setForm((p) => ({ ...p, titleEn: e.target.value }))}
              />
              <TextField
                fullWidth
                size="small"
                label="Title (Arabic)"
                value={form.titleAr}
                onChange={(e) => setForm((p) => ({ ...p, titleAr: e.target.value }))}
              />

              {activeKey === "fields" || activeKey === "templates" ? (
                <TextField
                  fullWidth
                  size="small"
                  multiline
                  rows={2}
                  label="Description (English)"
                  value={form.descriptionEn}
                  onChange={(e) => setForm((p) => ({ ...p, descriptionEn: e.target.value }))}
                />
              ) : null}

              {activeKey === "templates" ? (
                <>
                  <TextField
                    select
                    required
                    size="small"
                    label="Parent Field"
                    value={form.fieldId}
                    onChange={(e) => setForm((p) => ({ ...p, fieldId: e.target.value }))}
                  >
                    {allFields.map((f) => (
                      <MenuItem key={f.id} value={f.id}>
                        {renderTitle(f)}
                      </MenuItem>
                    ))}
                  </TextField>

                  <Autocomplete
                    multiple
                    options={allSkills}
                    getOptionLabel={renderTitle}
                    value={form.selectedSkills}
                    onChange={(_, val) => setForm((p) => ({ ...p, selectedSkills: val }))}
                    renderInput={(params) => (
                      <TextField {...params} size="small" label="Default Skills" />
                    )}
                  />

                  <Autocomplete
                    multiple
                    options={allQuals}
                    getOptionLabel={renderTitle}
                    value={form.selectedQuals}
                    onChange={(_, val) => setForm((p) => ({ ...p, selectedQuals: val }))}
                    renderInput={(params) => (
                      <TextField {...params} size="small" label="Default Qualifications" />
                    )}
                  />
                </>
              ) : null}

              <Stack direction="row" justifyContent="flex-end" spacing={1}>
                <Button color="inherit" onClick={() => setCreateOpen(false)}>
                  Cancel
                </Button>
                <Button type="submit" variant="contained">
                  Create
                </Button>
              </Stack>
            </Stack>
          </form>
        </DialogContent>
      </Dialog>
    </Box>
  );
}
