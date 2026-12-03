import React, { useEffect, useState } from "react";
import { Link as RouterLink, useSearchParams } from "react-router-dom";
import { useDispatch } from "react-redux";
import { Alert, Box, Button, Paper, Stack, TextField, Typography } from "@mui/material";
import { verifyEmailAction } from "../../store/Auth/Action";

export default function VerifyEmailPage() {
  const [searchParams] = useSearchParams();
  const initialToken = searchParams.get("token") || "";
  const [token, setToken] = useState(initialToken);
  const [state, setState] = useState({ loading: false, success: "", error: "" });
  const dispatch = useDispatch();

  const handleVerify = async (tokenToUse) => {
    if (!tokenToUse.trim()) return;
    setState({ loading: true, success: "", error: "" });
    const res = await dispatch(verifyEmailAction(tokenToUse.trim()));
    if (res.ok) {
      setState({
        loading: false,
        success: res.data?.message || "Email verified successfully. You can now sign in.",
        error: "",
      });
    } else {
      setState({
        loading: false,
        success: "",
        error: res.error?.message || "Verification token is invalid or expired.",
      });
    }
  };

  useEffect(() => {
    if (initialToken) {
      handleVerify(initialToken);
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [initialToken]);

  return (
    <Box className="flex min-h-screen items-center justify-center p-4">
      <Paper variant="outlined" sx={{ width: "100%", maxWidth: 440, p: 4, borderRadius: 4 }}>
        <Stack spacing={2.5}>
          <Typography variant="h5" fontWeight={800}>
            Verify Your Email
          </Typography>
          <Typography variant="body2" color="text.secondary">
            Confirm your JobShop email address using the verification token sent to your inbox.
          </Typography>

          {state.success ? <Alert severity="success">{state.success}</Alert> : null}
          {state.error ? <Alert severity="error">{state.error}</Alert> : null}

          <TextField
            fullWidth
            label="Verification Token"
            value={token}
            onChange={(e) => setToken(e.target.value)}
          />

          <Button
            variant="contained"
            disabled={state.loading || !token.trim()}
            onClick={() => handleVerify(token)}
          >
            {state.loading ? "Verifying..." : "Verify Email"}
          </Button>

          <Button component={RouterLink} to="/signin" variant="text">
            Back to Sign In
          </Button>
        </Stack>
      </Paper>
    </Box>
  );
}
