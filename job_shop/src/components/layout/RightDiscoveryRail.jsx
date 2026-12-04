import React, { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import { useSelector } from "react-redux";
import {
  Box,
  Button,
  Chip,
  CircularProgress,
  InputAdornment,
  Paper,
  Stack,
  TextField,
  Typography,
} from "@mui/material";
import { AutoAwesome, Business, PersonAdd, PersonRemove, Search } from "@mui/icons-material";
import { userApi } from "../../api";
import { useToast } from "../../context/ToastContext";
import { ROLES, getRoleLabel, isAdminRole, normalizeRole } from "../../utils/rbac";
import AuthenticatedFileImage from "../common/AuthenticatedFileImage";

export default function RightDiscoveryRail() {
  const navigate = useNavigate();
  const { showError } = useToast();
  const auth = useSelector((state) => state.auth);
  const role = normalizeRole(auth.role || auth.user?.role);

  const [query, setQuery] = useState("");
  const [results, setResults] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    let active = true;
    const timer = setTimeout(async () => {
      setLoading(true);
      try {
        const users = await userApi.searchUsers({ query: query.trim() || undefined, page: 0, size: 5 });
        if (active) setResults(Array.isArray(users) ? users : []);
      } catch {
        if (active) setResults([]);
      } finally {
        if (active) setLoading(false);
      }
    }, 250);

    return () => {
      active = false;
      clearTimeout(timer);
    };
  }, [query]);

  const handleToggleFollow = async (targetUserId) => {
    try {
      const updated = await userApi.toggleFollow(targetUserId);
      setResults((prev) =>
        prev.map((u) =>
          u.id === targetUserId
            ? { ...u, followed: updated.followed, followersCount: updated.followersCount }
            : u
        )
      );
    } catch (err) {
      showError(err?.message || "Failed to update follow state.");
    }
  };

  return (
    <Stack spacing={2.5} sx={{ position: "sticky", top: 88 }}>
      <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
        <Typography variant="subtitle1" fontWeight={700} gutterBottom>
          People &amp; Companies
        </Typography>
        <TextField
          fullWidth
          size="small"
          placeholder="Search members..."
          value={query}
          onChange={(e) => setQuery(e.target.value)}
          InputProps={{
            startAdornment: (
              <InputAdornment position="start">
                <Search fontSize="small" />
              </InputAdornment>
            ),
          }}
          sx={{ mb: 2 }}
        />

        {loading ? (
          <Box className="flex justify-center py-4">
            <CircularProgress size={22} />
          </Box>
        ) : results.length === 0 ? (
          <Typography variant="body2" color="text.secondary">
            No matching profiles found.
          </Typography>
        ) : (
          <Stack spacing={1.5}>
            {results.map((u) => (
              <Stack
                key={u.id}
                direction="row"
                alignItems="center"
                justifyContent="space-between"
                spacing={1}
              >
                <Stack
                  direction="row"
                  alignItems="center"
                  spacing={1.2}
                  sx={{ minWidth: 0, cursor: "pointer" }}
                  onClick={() => navigate(`/users/${u.id}`)}
                >
                  <AuthenticatedFileImage
                    variant="avatar"
                    src={u.picture}
                    alt={u.userName}
                    fallbackText={(u.userName || "U")[0]?.toUpperCase()}
                    sx={{ width: 34, height: 34 }}
                  />
                  <Box sx={{ minWidth: 0 }}>
                    <Typography variant="body2" fontWeight={600} noWrap>
                      {u.userName}
                    </Typography>
                    <Typography variant="caption" color="text.secondary" noWrap display="block">
                      {getRoleLabel(u.role)}
                    </Typography>
                  </Box>
                </Stack>

                {!u.reqUser ? (
                  <Button
                    size="small"
                    variant={u.followed ? "outlined" : "contained"}
                    color={u.followed ? "inherit" : "primary"}
                    onClick={() => handleToggleFollow(u.id)}
                    startIcon={u.followed ? <PersonRemove fontSize="small" /> : <PersonAdd fontSize="small" />}
                    sx={{ minWidth: 92 }}
                  >
                    {u.followed ? "Following" : "Follow"}
                  </Button>
                ) : (
                  <Chip size="small" label="You" variant="outlined" />
                )}
              </Stack>
            ))}
          </Stack>
        )}
      </Paper>

      <Paper variant="outlined" sx={{ p: 2.5, borderRadius: 3 }}>
        <Typography variant="subtitle1" fontWeight={700} gutterBottom>
          Quick Workspace
        </Typography>
        <Stack spacing={1}>
          {role === ROLES.JOB_SEEKER ? (
            <Button
              variant="contained"
              color="secondary"
              startIcon={<AutoAwesome />}
              onClick={() => navigate("/recommendations")}
              fullWidth
            >
              Launch AI Career Studio
            </Button>
          ) : null}
          {isAdminRole(role) ? (
            <Button
              variant="contained"
              startIcon={<Business />}
              onClick={() => navigate("/company/dashboard")}
              fullWidth
            >
              Manage Fields &amp; Employers
            </Button>
          ) : null}
          <Button variant="outlined" onClick={() => navigate("/posts/search")} fullWidth>
            Browse Open Positions
          </Button>
        </Stack>
      </Paper>
    </Stack>
  );
}
