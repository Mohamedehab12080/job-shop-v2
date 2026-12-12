import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { getUserProfile } from "../../store/Auth/Action";
import {
  Box,
  Button,
  Chip,
  CircularProgress,
  Grid,
  Paper,
  Stack,
  TextField,
  Typography,
} from "@mui/material";
import { companyApi, postApi, userApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";
import StatusBadge from "../../components/common/StatusBadge";
import PostComposerDialog from "../../components/posts/PostComposerDialog";

export default function EmployerWorkspacePage() {
  const navigate = useNavigate();
  const dispatch = useDispatch();
  const auth = useSelector((state) => state.auth);
  const { showSuccess, showError } = useToast();
  const [loading, setLoading] = useState(true);
  const [employer, setEmployer] = useState(null);
  const [posts, setPosts] = useState([]);
  const [composerOpen, setComposerOpen] = useState(false);
  const [form, setForm] = useState({ userName: "", address: "", title: "", department: "" });

  useEffect(() => {
    let active = true;
    async function load() {
      setLoading(true);
      try {
        const prof = await companyApi.getMyEmployerProfile().catch(() => null);
        if (!active) return;
        if (prof?.id) {
          const psts = await postApi.getEmployerPosts(prof.id).catch(() => []);
          if (!active) return;
          setEmployer(prof);
          setPosts(Array.isArray(psts) ? psts : []);
          setForm({
            userName: prof.userName || "",
            address: prof.address || "",
            title: prof.title || "",
            department: prof.department || "",
          });
        } else {
          const me = await userApi.getCurrentUser();
          if (!active) return;
          setForm({
            userName: me?.userName || "",
            address: me?.address || "",
            title: "",
            department: "",
          });
        }
      } catch (err) {
        if (active) showError(err?.message || "Failed to load employer workspace.");
      } finally {
        if (active) setLoading(false);
      }
    }
    load();
    return () => {
      active = false;
    };
  }, [auth.userId, showError]);

  const handleSave = async (e) => {
    e.preventDefault();
    try {
      const updated = await companyApi.updateMyEmployerProfile(form);
      setEmployer(updated);
      setForm({
        userName: updated.userName || "",
        address: updated.address || "",
        title: updated.title || "",
        department: updated.department || "",
      });
      dispatch(getUserProfile());
      showSuccess("Employer profile updated.");
    } catch (err) {
      showError(err?.message || "Could not update profile.");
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
        title="Employer Workspace"
        subtitle={employer?.companyName ? `Recruiting for ${employer.companyName}` : "Manage your recruiter profile and assigned hiring fields."}
        actions={
          <Button variant="contained" onClick={() => setComposerOpen(true)}>
            Publish Job Post
          </Button>
        }
      />

      <Grid container spacing={3}>
        <Grid item xs={12} md={5}>
          <Paper variant="outlined" sx={{ p: 3, borderRadius: 3 }}>
            <Typography variant="h6" fontWeight={700} gutterBottom>
              Recruiter Profile
            </Typography>
            <form onSubmit={handleSave}>
              <Stack spacing={2}>
                <TextField
                  size="small"
                  label="Display Name"
                  value={form.userName}
                  onChange={(e) => setForm((p) => ({ ...p, userName: e.target.value }))}
                />
                <TextField
                  size="small"
                  label="Title"
                  value={form.title}
                  onChange={(e) => setForm((p) => ({ ...p, title: e.target.value }))}
                />
                <TextField
                  size="small"
                  label="Department"
                  value={form.department}
                  onChange={(e) => setForm((p) => ({ ...p, department: e.target.value }))}
                />
                <TextField
                  size="small"
                  label="Location"
                  value={form.address}
                  onChange={(e) => setForm((p) => ({ ...p, address: e.target.value }))}
                />
                <Button type="submit" variant="contained">
                  Save Changes
                </Button>
              </Stack>
            </form>
          </Paper>
        </Grid>

        <Grid item xs={12} md={7}>
          <Paper variant="outlined" sx={{ p: 3, borderRadius: 3, mb: 3 }}>
            <Typography variant="h6" fontWeight={700} gutterBottom>
              Assigned Hiring Fields ({employer?.assignedFields?.length || 0})
            </Typography>
            {!(employer?.assignedFields || []).length ? (
              <Typography variant="body2" color="text.secondary">
                No fields assigned yet. Ask your Company Admin to assign company fields to publish posts.
              </Typography>
            ) : (
              <Stack direction="row" flexWrap="wrap" gap={1}>
                {employer.assignedFields.map((af) => (
                  <Chip key={af.id} label={af.fieldTitle} color="primary" variant="outlined" />
                ))}
              </Stack>
            )}
          </Paper>

          <Typography variant="h6" fontWeight={700} gutterBottom>
            Published Job Posts ({posts.length})
          </Typography>
          {posts.length === 0 ? (
            <EmptyState title="No posts published yet" description="Use your assigned fields to create structured job postings." />
          ) : (
            <Stack spacing={1.5}>
              {posts.map((p) => (
                <Paper key={p.id} variant="outlined" sx={{ p: 2, borderRadius: 2.5 }}>
                  <Stack direction="row" justifyContent="space-between" alignItems="center">
                    <Box>
                      <Typography fontWeight={700}>{p.title}</Typography>
                      <Typography variant="caption" color="text.secondary">
                        {[p.location, p.employmentType].filter(Boolean).join(" · ")}
                      </Typography>
                    </Box>
                    <Stack direction="row" spacing={1} alignItems="center">
                      <StatusBadge status={p.state || "OPEN"} />
                      <Button size="small" onClick={() => navigate(`/posts/${p.id}`)}>
                        Manage
                      </Button>
                    </Stack>
                  </Stack>
                </Paper>
              ))}
            </Stack>
          )}
        </Grid>
      </Grid>

      <PostComposerDialog
        open={composerOpen}
        onClose={() => setComposerOpen(false)}
        onSaved={(saved) => setPosts((prev) => [saved, ...prev])}
      />
    </Box>
  );
}
