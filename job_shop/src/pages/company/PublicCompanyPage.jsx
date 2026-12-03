import React, { useEffect, useState } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Alert, Box, Button, Chip, CircularProgress, Grid, Paper, Stack, Typography } from "@mui/material";
import { companyApi, postApi } from "../../api";
import PageHeader from "../../components/common/PageHeader";
import EmptyState from "../../components/common/EmptyState";
import StatusBadge from "../../components/common/StatusBadge";

export default function PublicCompanyPage() {
  const { companyId } = useParams();
  const navigate = useNavigate();
  const [company, setCompany] = useState(null);
  const [fields, setFields] = useState([]);
  const [posts, setPosts] = useState([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    let active = true;
    setLoading(true);
    Promise.all([
      companyApi.getCompanyProfile(companyId),
      companyApi.getCompanyFields(companyId),
      postApi.getCompanyPosts(companyId),
    ])
      .then(([comp, flds, psts]) => {
        if (!active) return;
        setCompany(comp);
        setFields(Array.isArray(flds) ? flds : []);
        setPosts(Array.isArray(psts) ? psts : []);
      })
      .catch((err) => {
        if (active) setError(err?.message || "Company profile not found.");
      })
      .finally(() => {
        if (active) setLoading(false);
      });
    return () => {
      active = false;
    };
  }, [companyId]);

  if (loading) {
    return (
      <Box className="flex justify-center py-16">
        <CircularProgress />
      </Box>
    );
  }

  if (error || !company) {
    return <Alert severity="error">{error || "Company unavailable."}</Alert>;
  }

  return (
    <Box>
      <PageHeader
        title={company.companyName}
        subtitle={[company.industry, company.headquarters || company.address].filter(Boolean).join(" · ")}
        actions={
          company.website ? (
            <Button variant="outlined" href={company.website} target="_blank" rel="noreferrer">
              Website
            </Button>
          ) : null
        }
      />

      {company.description ? (
        <Paper variant="outlined" sx={{ p: 3, mb: 3, borderRadius: 3 }}>
          <Typography variant="body1">{company.description}</Typography>
        </Paper>
      ) : null}

      <Typography variant="h6" fontWeight={700} gutterBottom>
        Hiring Domains ({fields.length})
      </Typography>
      <Stack direction="row" flexWrap="wrap" gap={1} sx={{ mb: 4 }}>
        {fields.map((f) => (
          <Chip key={f.id} label={f.fieldTitle || `Field #${f.fieldId}`} color="primary" variant="outlined" />
        ))}
      </Stack>

      <Typography variant="h6" fontWeight={700} gutterBottom>
        Open Positions ({posts.length})
      </Typography>
      {posts.length === 0 ? (
        <EmptyState title="No active job posts" description="Check back later for new openings from this company." />
      ) : (
        <Grid container spacing={2}>
          {posts.map((post) => (
            <Grid item xs={12} md={6} key={post.id}>
              <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
                <Stack direction="row" justifyContent="space-between" alignItems="center">
                  <Typography variant="subtitle1" fontWeight={700}>
                    {post.title}
                  </Typography>
                  <StatusBadge status={post.state || "OPEN"} />
                </Stack>
                <Typography variant="body2" color="text.secondary" sx={{ mt: 0.5 }}>
                  {[post.location, post.employmentType, post.fieldName].filter(Boolean).join(" · ")}
                </Typography>
                <Button size="small" sx={{ mt: 1.5 }} onClick={() => navigate(`/posts/${post.id}`)}>
                  View Details
                </Button>
              </Paper>
            </Grid>
          ))}
        </Grid>
      )}
    </Box>
  );
}
