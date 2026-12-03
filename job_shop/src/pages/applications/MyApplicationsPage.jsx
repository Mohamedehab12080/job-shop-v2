import React, { useCallback, useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import {
  Alert,
  Box,
  Button,
  CircularProgress,
  Pagination,
  Paper,
  Stack,
  Typography,
} from "@mui/material";
import { DeleteOutline, Download, OpenInNew } from "@mui/icons-material";
import { applicationApi, fileApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";
import StatusBadge from "../../components/common/StatusBadge";
import SkillChipList from "../../components/common/SkillChipList";
import ConfirmDialog from "../../components/common/ConfirmDialog";

export default function MyApplicationsPage() {
  const navigate = useNavigate();
  const { showSuccess, showError } = useToast();
  const [items, setItems] = useState([]);
  const [page, setPage] = useState(0);
  const [totalElements, setTotalElements] = useState(0);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");
  const [withdrawTarget, setWithdrawTarget] = useState(null);

  const size = 10;

  const loadApplications = useCallback(async () => {
    setLoading(true);
    setError("");
    try {
      const data = await applicationApi.getMyApplications({ page, size });
      setItems(Array.isArray(data?.content) ? data.content : []);
      setTotalElements(data?.totalElements ?? 0);
    } catch (err) {
      setError(err?.message || "Failed to load your applications.");
    } finally {
      setLoading(false);
    }
  }, [page]);

  useEffect(() => {
    loadApplications();
  }, [loadApplications]);

  const handleWithdraw = async () => {
    if (!withdrawTarget) return;
    try {
      await applicationApi.withdrawApplication(withdrawTarget.id);
      showSuccess("Application withdrawn.");
      setWithdrawTarget(null);
      loadApplications();
    } catch (err) {
      showError(err?.message || "Could not withdraw application.");
    }
  };

  const totalPages = Math.max(1, Math.ceil(totalElements / size));

  return (
    <Box>
      <PageHeader
        title="My Applications"
        subtitle="Track review decisions, compatibility gaps, and attached CV snapshots."
      />

      {error ? (
        <Alert severity="error" sx={{ mb: 2 }}>
          {error}
        </Alert>
      ) : null}

      {loading ? (
        <Box className="flex justify-center py-12">
          <CircularProgress />
        </Box>
      ) : items.length === 0 ? (
        <EmptyState
          title="No applications submitted yet"
          description="Explore matched jobs and pass the 50% compatibility gate to submit your first application."
          action={
            <Button variant="contained" onClick={() => navigate("/")}>
              Explore Matched Feed
            </Button>
          }
        />
      ) : (
        <Stack spacing={2}>
          {items.map((app) => (
            <Paper key={app.id} variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
              <Stack direction={{ xs: "column", sm: "row" }} justifyContent="space-between" spacing={2}>
                <Box sx={{ flex: 1 }}>
                  <Stack direction="row" alignItems="center" spacing={1} flexWrap="wrap">
                    <Typography variant="h6" fontWeight={700}>
                      {app.postTitle || `Post #${app.postId}`}
                    </Typography>
                    <StatusBadge status={app.status} />
                    <StatusBadge
                      status="ELIGIBLE"
                      label={`${Math.round(app.matchPercentage ?? 0)}% Match`}
                    />
                  </Stack>

                  {app.companyName ? (
                    <Typography variant="body2" color="text.secondary" sx={{ mt: 0.5 }}>
                      {app.companyName}
                    </Typography>
                  ) : null}

                  {app.remainedSkills?.length > 0 ? (
                    <Stack direction="row" alignItems="center" spacing={1} sx={{ mt: 1.5 }} flexWrap="wrap">
                      <Typography variant="caption" color="warning.main" fontWeight={700}>
                        Remained skills:
                      </Typography>
                      <SkillChipList items={app.remainedSkills} missing />
                    </Stack>
                  ) : null}
                </Box>

                <Stack direction="row" spacing={1} alignItems="flex-start" flexWrap="wrap">
                  <Button
                    size="small"
                    variant="outlined"
                    endIcon={<OpenInNew fontSize="small" />}
                    onClick={() => navigate(`/posts/${app.postId}`)}
                  >
                    Post
                  </Button>
                  {app.attachedCvFid ? (
                    <Button
                      size="small"
                      variant="outlined"
                      startIcon={<Download fontSize="small" />}
                      onClick={() =>
                        fileApi.triggerBrowserDownload(
                          app.attachedCvFid,
                          app.attachedCvFileName || "snapshot-cv.pdf"
                        )
                      }
                    >
                      CV
                    </Button>
                  ) : null}
                  {app.status === "PENDING" ? (
                    <Button
                      size="small"
                      color="error"
                      variant="outlined"
                      startIcon={<DeleteOutline fontSize="small" />}
                      onClick={() => setWithdrawTarget(app)}
                    >
                      Withdraw
                    </Button>
                  ) : null}
                </Stack>
              </Stack>
            </Paper>
          ))}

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

      <ConfirmDialog
        open={Boolean(withdrawTarget)}
        title="Withdraw Application"
        message={`Withdraw your application for "${withdrawTarget?.postTitle}"?`}
        confirmLabel="Withdraw"
        onCancel={() => setWithdrawTarget(null)}
        onConfirm={handleWithdraw}
      />
    </Box>
  );
}
