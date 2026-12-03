import React, { useState } from "react";
import { Link as RouterLink } from "react-router-dom";
import { useDispatch } from "react-redux";
import { Alert, Box, Button, Paper, Stack, TextField, Typography } from "@mui/material";
import { requestPasswordResetAction } from "../../store/Auth/Action";

export default function RequestResetPage() {
  const dispatch = useDispatch();
  const [email, setEmail] = useState("");
  const [status, setStatus] = useState({ loading: false, success: "", error: "" });

  const handleSubmit = async (e) => {
    e.preventDefault();
    setStatus({ loading: true, success: "", error: "" });
    const res = await dispatch(requestPasswordResetAction(email.trim()));
    if (res.ok) {
      setStatus({
        loading: false,
        success: res.data?.message || "If the email exists, a reset link has been sent.",
        error: "",
      });
    } else {
      setStatus({
        loading: false,
        success: "",
        error: res.error?.message || "Unable to submit password reset request.",
      });
    }
  };

  return (
    <Box className="flex min-h-screen items-center justify-center p-4">
      <Paper variant="outlined" sx={{ width: "100%", maxWidth: 440, p: 4, borderRadius: 4 }}>
        <form onSubmit={handleSubmit}>
          <Stack spacing={2.5}>
            <Typography variant="h5" fontWeight={800}>
              Reset Password
            </Typography>
            <Typography variant="body2" color="text.secondary">
              Enter your registered email to receive password reset instructions.
            </Typography>

            {status.success ? <Alert severity="success">{status.success}</Alert> : null}
            {status.error ? <Alert severity="error">{status.error}</Alert> : null}

            <TextField
              required
              fullWidth
              type="email"
              label="Registered Email"
              value={email}
              onChange={(e) => setEmail(e.target.value)}
            />

            <Button type="submit" variant="contained" disabled={status.loading || !email.trim()}>
              {status.loading ? "Sending..." : "Send Reset Link"}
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
