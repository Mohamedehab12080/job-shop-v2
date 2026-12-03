import React, { useState } from "react";
import { Link as RouterLink, useLocation, useNavigate } from "react-router-dom";
import { useDispatch, useSelector } from "react-redux";
import { useFormik } from "formik";
import * as Yup from "yup";
import {
  Alert,
  Box,
  Button,
  IconButton,
  InputAdornment,
  Link,
  Paper,
  Stack,
  Tab,
  Tabs,
  TextField,
  Typography,
} from "@mui/material";
import { Visibility, VisibilityOff, WorkOutline } from "@mui/icons-material";
import { clearAuthError, loginUser } from "../../store/Auth/Action";
import { getDefaultHomePath } from "../../utils/rbac";
import SignupFormView from "./SignupFormView";

const signinSchema = Yup.object({
  email: Yup.string().email("Enter a valid email address").required("Email is required"),
  password: Yup.string().min(4, "Password is required").required("Password is required"),
});

export default function AuthLandingPage({ initialTab = 0 }) {
  const [tab, setTab] = useState(initialTab);
  const [showPassword, setShowPassword] = useState(false);
  const dispatch = useDispatch();
  const navigate = useNavigate();
  const location = useLocation();
  const auth = useSelector((state) => state.auth);

  const formik = useFormik({
    initialValues: { email: "", password: "" },
    validationSchema: signinSchema,
    onSubmit: async (values) => {
      const res = await dispatch(loginUser(values));
      if (res.ok) {
        const dest = location.state?.from?.pathname || getDefaultHomePath(res.data?.role);
        navigate(dest, { replace: true });
      }
    },
  });

  const handleTabChange = (_, nextTab) => {
    dispatch(clearAuthError());
    setTab(nextTab);
  };

  return (
    <Box
      sx={{
        minHeight: "100vh",
        display: "grid",
        gridTemplateColumns: { xs: "1fr", lg: "1.1fr 1fr" },
        bgcolor: "background.default",
      }}
    >
      {/* Hero Brand Panel */}
      <Box
        sx={{
          display: { xs: "none", lg: "flex" },
          flexDirection: "column",
          justifyContent: "space-between",
          p: 7,
          background: "linear-gradient(135deg, #0f172a 0%, #1e3a8a 55%, #312e81 100%)",
          color: "#f8fafc",
        }}
      >
        <Stack direction="row" alignItems="center" spacing={1.5}>
          <WorkOutline sx={{ fontSize: 32 }} />
          <Typography variant="h5" fontWeight={800}>
            JobShop
          </Typography>
        </Stack>

        <Box sx={{ maxWidth: 520 }}>
          <Typography variant="h3" fontWeight={800} gutterBottom sx={{ lineHeight: 1.15 }}>
            Precision career matching built on verified skills.
          </Typography>
          <Typography variant="body1" sx={{ color: "rgba(248,250,252,0.8)", mt: 2, lineHeight: 1.7 }}>
            Evaluate candidate compatibility before applying, surface actionable skill-gap guidance
            with Hybrid AI recommendations, and streamline structured company recruitment workflows.
          </Typography>
        </Box>

        <Stack direction="row" spacing={4} sx={{ color: "rgba(248,250,252,0.75)" }}>
          <Box>
            <Typography variant="h5" fontWeight={800} color="#ffffff">
              &ge; 50%
            </Typography>
            <Typography variant="caption">Eligibility Compatibility Gate</Typography>
          </Box>
          <Box>
            <Typography variant="h5" fontWeight={800} color="#ffffff">
              Hybrid AI
            </Typography>
            <Typography variant="caption">TF-IDF + Random Forest Matching</Typography>
          </Box>
          <Box>
            <Typography variant="h5" fontWeight={800} color="#ffffff">
              RBAC
            </Typography>
            <Typography variant="caption">Company, Employer &amp; Seeker Portals</Typography>
          </Box>
        </Stack>
      </Box>

      {/* Form Container */}
      <Box className="flex items-center justify-center p-4 sm:p-8">
        <Paper
          variant="outlined"
          sx={{ width: "100%", maxWidth: 500, p: { xs: 3, sm: 4 }, borderRadius: 4 }}
        >
          <Tabs value={tab} onChange={handleTabChange} variant="fullWidth" sx={{ mb: 3 }}>
            <Tab label="Sign In" />
            <Tab label="Create Account" />
          </Tabs>

          {auth.error?.message ? (
            <Alert severity="error" sx={{ mb: 2 }}>
              {auth.error.message}
            </Alert>
          ) : null}

          {tab === 0 ? (
            <form onSubmit={formik.handleSubmit} noValidate>
              <Stack spacing={2.2}>
                <Box>
                  <Typography variant="h5" fontWeight={800}>
                    Welcome back
                  </Typography>
                  <Typography variant="body2" color="text.secondary">
                    Sign in to access your JobShop workspace.
                  </Typography>
                </Box>

                <TextField
                  fullWidth
                  label="Email address"
                  name="email"
                  type="email"
                  value={formik.values.email}
                  onChange={formik.handleChange}
                  onBlur={formik.handleBlur}
                  error={Boolean(formik.touched.email && formik.errors.email)}
                  helperText={formik.touched.email && formik.errors.email}
                />

                <TextField
                  fullWidth
                  label="Password"
                  name="password"
                  type={showPassword ? "text" : "password"}
                  value={formik.values.password}
                  onChange={formik.handleChange}
                  onBlur={formik.handleBlur}
                  error={Boolean(formik.touched.password && formik.errors.password)}
                  helperText={formik.touched.password && formik.errors.password}
                  InputProps={{
                    endAdornment: (
                      <InputAdornment position="end">
                        <IconButton
                          aria-label={showPassword ? "Hide password" : "Show password"}
                          onClick={() => setShowPassword((prev) => !prev)}
                          edge="end"
                        >
                          {showPassword ? <VisibilityOff /> : <Visibility />}
                        </IconButton>
                      </InputAdornment>
                    ),
                  }}
                />

                <Box className="flex justify-end">
                  <Link component={RouterLink} to="/request-reset" variant="body2" fontWeight={600}>
                    Forgot password?
                  </Link>
                </Box>

                <Button
                  type="submit"
                  fullWidth
                  variant="contained"
                  size="large"
                  disabled={auth.loading}
                >
                  {auth.loading ? "Signing in..." : "Sign In"}
                </Button>
              </Stack>
            </form>
          ) : (
            <SignupFormView onSuccess={() => navigate("/", { replace: true })} />
          )}
        </Paper>
      </Box>
    </Box>
  );
}
