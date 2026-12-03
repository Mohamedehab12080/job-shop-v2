import { apiClient, cleanParams, unwrap } from "./client";

/** OpenAPI contract: `platform/user/_swagger/user-auth.yaml` */
export const authApi = {
  signin: (credentials) => unwrap(apiClient.post("/api/v1/auth/signin", credentials)),
  signupJobSeeker: (payload) =>
    unwrap(apiClient.post("/api/v1/auth/job-seekers/signup", payload)),
  signupCompany: (payload) =>
    unwrap(apiClient.post("/api/v1/auth/companies/signup", payload)),
  verifyEmail: (token) =>
    unwrap(apiClient.post("/api/v1/auth/verify-email", null, { params: cleanParams({ token }) })),
  requestPasswordReset: (email) =>
    unwrap(apiClient.post("/api/v1/auth/password-reset/requests", { email })),
  confirmPasswordReset: (token, newPassword) =>
    unwrap(apiClient.post("/api/v1/auth/password-reset/confirm", { token, newPassword })),
};
