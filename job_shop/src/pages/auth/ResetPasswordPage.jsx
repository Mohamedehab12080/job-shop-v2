import React, { useState } from "react";
import { Link as RouterLink, useNavigate, useParams } from "react-router-dom";
import { useDispatch } from "react-redux";
import { Alert, Box, Button, Paper, Stack, TextField, Typography } from "@mui/material";
import { confirmPasswordResetAction } from "../../store/Auth/Action";

export default function ResetPasswordPage() {
  const { token } = useParams();
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const [newPassword, setNewPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");
  const [status, setStatus] = useState({ loading: false, success: "", error: "" });

  const handleSubmit = async (e) => {
    e.preventDefault();
    if (newPassword.length < 6) {
      setStatus({ loading: false, success: "", error: "Password must be at least 6 characters." });
      return;
    }
    if (newPassword !== confirmPassword) {
      setStatus({ loading: false, success: "", error: "Passwords do not match." });
      return;
    }

    setStatus({ loading: true, success: "", error: "" });
    const res = await dispatch(confirmPasswordResetAction(token, newPassword));
    if (res.ok) {
      setStatus({
        loading: false,
        success: res.data?.message || "Password updated. Redirecting to sign in...",
        error: "",
      });
      setTimeout(() => navigate("/signin", { replace: true }), 1200);
    } else {
      setStatus({
        loading: false,
        success: "",
        error: res.error?.message || "Reset link is invalid or expired.",
      });
    }
  };

  return (
    <Box className="flex min-h-screen items-center justify-center p-4">
      <Paper variant="outlined" sx={{ width: "100%", maxWidth: 440, p: 4, borderRadius: 4 }}>
        <form onSubmit={handleSubmit}>
          <Stack spacing={2.5}>
            <Typography variant="h5" fontWeight={800}>
              Choose a New Password
            </Typography>
            {status.success ? <Alert severity="success">{status.success}</Alert> : null}
            {status.error ? <Alert severity="error">{status.error}</Alert> : null}

            <TextField
              required
              fullWidth
              type="password"
              label="New Password"
              value={newPassword}
              onChange={(e) => setNewPassword(e.target.value)}
            />
            <TextField
              required
              fullWidth
              type="password"
              label="Confirm Password"
              value={confirmPassword}
              onChange={(e) => setConfirmPassword(e.target.value)}
            />

            <Button type="submit" variant="contained" disabled={status.loading}>
              {status.loading ? "Updating..." : "Update Password"}
            </Button>

            <Button component={RouterLink} to="/signin" variant="text">
              Back to Sign In
            </Button>
          </Stack>
        </form>
      </Paper>
    </Box>
  );
}
