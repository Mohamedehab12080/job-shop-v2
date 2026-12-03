import React from "react";
import { Navigate, useLocation } from "react-router-dom";
import { Box, CircularProgress } from "@mui/material";
import { getDefaultHomePath, hasAnyRole } from "../../utils/rbac";

/**
 * Enforces JWT session presence and optional RBAC roles on protected routes.
 */
export default function ProtectedRoute({
  isAuthenticated,
  loading = false,
  role,
  allowedRoles,
  children,
}) {
  const location = useLocation();

  if (loading) {
    return (
      <Box className="flex min-h-screen items-center justify-center">
        <CircularProgress aria-label="Loading session" />
      </Box>
    );
  }

  if (!isAuthenticated) {
    return <Navigate to="/signin" state={{ from: location }} replace />;
  }

  if (allowedRoles && allowedRoles.length > 0 && !hasAnyRole(role, allowedRoles)) {
    return <Navigate to={getDefaultHomePath(role)} replace />;
  }

  return children;
}
