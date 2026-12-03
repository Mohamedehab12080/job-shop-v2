import "./App.css";
import { useEffect } from "react";
import { Navigate, Route, Routes } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { getUserProfile, Logout } from "../store/Auth/Action";
import { getStoredToken, setUnauthorizedHandler } from "../api";
import { useToast } from "../context/ToastContext";
import { ROLES, getDefaultHomePath, normalizeRole } from "../utils/rbac";
import ProtectedRoute from "./routing/ProtectedRoute";
import AppLayout from "./layout/AppLayout";

import AuthLandingPage from "../pages/auth/AuthLandingPage";
import VerifyEmailPage from "../pages/auth/VerifyEmailPage";
import RequestResetPage from "../pages/auth/RequestResetPage";
import ResetPasswordPage from "../pages/auth/ResetPasswordPage";
import UserProfilePage from "../pages/user/UserProfilePage";
import AdminCatalogPage from "../pages/admin/AdminCatalogPage";
import CompanyDashboardPage from "../pages/company/CompanyDashboardPage";
import PublicCompanyPage from "../pages/company/PublicCompanyPage";
import EmployerWorkspacePage from "../pages/employer/EmployerWorkspacePage";
import SeekerWorkspacePage from "../pages/seeker/SeekerWorkspacePage";
import PostFeedPage from "../pages/posts/PostFeedPage";
import PostDetailPage from "../pages/posts/PostDetailPage";
import MyApplicationsPage from "../pages/applications/MyApplicationsPage";
import RecommendationStudioPage from "../pages/matching/RecommendationStudioPage";
import NotificationsPage from "../pages/notifications/NotificationsPage";

function App() {
  const dispatch = useDispatch();
  const auth = useSelector((state) => state.auth);
  const token = auth.token || auth.jwt || getStoredToken();
  const isAuthenticated = Boolean(token);
  const role = normalizeRole(auth.role || auth.user?.role);
  const { showError } = useToast();

  useEffect(() => {
    setUnauthorizedHandler((err) => {
      dispatch(Logout());
      showError(err?.message || "Your session expired. Please sign in again.");
    });
    return () => setUnauthorizedHandler(null);
  }, [dispatch, showError]);

  useEffect(() => {
    if (token && !auth.user) {
      dispatch(getUserProfile());
    }
  }, [token, auth.user, dispatch]);

  return (
    <Routes>
      {/* Public Auth Routes */}
      <Route
        path="/signin"
        element={
          isAuthenticated ? <Navigate to={getDefaultHomePath(role)} replace /> : <AuthLandingPage initialTab={0} />
        }
      />
      <Route
        path="/signup"
        element={
          isAuthenticated ? <Navigate to={getDefaultHomePath(role)} replace /> : <AuthLandingPage initialTab={1} />
        }
      />
      <Route path="/verify-email" element={<VerifyEmailPage />} />
      <Route path="/request-reset" element={<RequestResetPage />} />
      <Route path="/reset-password/:token" element={<ResetPasswordPage />} />

      {/* Authenticated Shell */}
      <Route
        element={
          <ProtectedRoute
            isAuthenticated={isAuthenticated}
            loading={Boolean(token && !auth.user && auth.loading)}
            role={role}
          >
            <AppLayout />
          </ProtectedRoute>
        }
      >
        <Route path="/" element={<PostFeedPage />} />
        <Route path="/home" element={<Navigate to="/" replace />} />
        <Route path="/posts/search" element={<PostFeedPage searchMode />} />
        <Route path="/posts/:postId" element={<PostDetailPage />} />
        <Route path="/postDetails/:id" element={<PostDetailPage />} />

        <Route path="/profile" element={<UserProfilePage />} />
        <Route path="/users/:userId" element={<UserProfilePage />} />
        <Route path="/companies/:companyId" element={<PublicCompanyPage />} />
        <Route path="/companyProfile/:companyId" element={<PublicCompanyPage />} />
        <Route path="/job-seekers/:jobSeekerId" element={<SeekerWorkspacePage />} />
        <Route path="/notifications" element={<NotificationsPage />} />

        <Route
          path="/seeker/profile"
          element={
            <ProtectedRoute isAuthenticated={isAuthenticated} role={role} allowedRoles={[ROLES.JOB_SEEKER]}>
              <SeekerWorkspacePage />
            </ProtectedRoute>
          }
        />

        <Route
          path="/applications"
          element={
            <ProtectedRoute isAuthenticated={isAuthenticated} role={role} allowedRoles={[ROLES.JOB_SEEKER]}>
              <MyApplicationsPage />
            </ProtectedRoute>
          }
        />

        <Route
          path="/recommendations"
          element={
            <ProtectedRoute isAuthenticated={isAuthenticated} role={role} allowedRoles={[ROLES.JOB_SEEKER]}>
              <RecommendationStudioPage />
            </ProtectedRoute>
          }
        />

        <Route
          path="/admin/catalog"
          element={
            <ProtectedRoute isAuthenticated={isAuthenticated} role={role} allowedRoles={[ROLES.ADMIN]}>
              <AdminCatalogPage />
            </ProtectedRoute>
          }
        />

        <Route
          path="/company/dashboard"
          element={
            <ProtectedRoute isAuthenticated={isAuthenticated} role={role} allowedRoles={[ROLES.COMPANY_ADMIN]}>
              <CompanyDashboardPage />
            </ProtectedRoute>
          }
        />

        <Route
          path="/employer/workspace"
          element={
            <ProtectedRoute isAuthenticated={isAuthenticated} role={role} allowedRoles={[ROLES.EMPLOYER]}>
              <EmployerWorkspacePage />
            </ProtectedRoute>
          }
        />

        <Route path="*" element={<Navigate to={getDefaultHomePath(role)} replace />} />
      </Route>
    </Routes>
  );
}

export default App;
