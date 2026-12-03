import React from "react";
import { Box, Button, Paper, Stack, Typography } from "@mui/material";
import { ErrorOutline } from "@mui/icons-material";

/**
 * Top-level React error boundary preventing unhandled render failures from crashing the SPA.
 */
export default class ErrorBoundary extends React.Component {
  constructor(props) {
    super(props);
    this.state = { hasError: false, message: "" };
  }

  static getDerivedStateFromError(error) {
    return { hasError: true, message: error?.message || "Unexpected rendering error." };
  }

  handleReset = () => {
    this.setState({ hasError: false, message: "" });
    window.location.assign("/");
  };

  render() {
    if (this.state.hasError) {
      return (
        <Box className="flex min-h-screen items-center justify-center p-4">
          <Paper variant="outlined" sx={{ maxWidth: 460, p: 4, borderRadius: 3, textAlign: "center" }}>
            <Stack spacing={2} alignItems="center">
              <ErrorOutline color="error" sx={{ fontSize: 44 }} />
              <Typography variant="h5" fontWeight={800}>
                Something went wrong
              </Typography>
              <Typography variant="body2" color="text.secondary">
                {this.state.message}
              </Typography>
              <Button variant="contained" onClick={this.handleReset}>
                Return to Home
              </Button>
            </Stack>
          </Paper>
        </Box>
      );
    }

    return this.props.children;
  }
}
