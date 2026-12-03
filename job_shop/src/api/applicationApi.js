import { apiClient, cleanParams, unwrap } from "./client";

/** OpenAPI contract: `platform/application/_swagger/application-endpoints.yaml` */
export const applicationApi = {
  checkEligibility: (postId) =>
    unwrap(apiClient.get(`/api/v1/posts/${postId}/applications/eligibility`)),
  submitApplication: (postId, payload = {}) =>
    unwrap(apiClient.post(`/api/v1/posts/${postId}/applications`, payload)),
  getMyApplications: ({ page = 0, size = 20 } = {}) =>
    unwrap(
      apiClient.get("/api/v1/job-seekers/me/applications", { params: cleanParams({ page, size }) })
    ),
  withdrawApplication: (applicationId) =>
    unwrap(apiClient.delete(`/api/v1/applications/${applicationId}`)),
  getRankedPostApplications: (postId) =>
    unwrap(apiClient.get(`/api/v1/posts/${postId}/applications/ranked`)),
  acceptApplication: (applicationId) =>
    unwrap(apiClient.patch(`/api/v1/applications/${applicationId}/accept`)),
  rejectApplication: (applicationId) =>
    unwrap(apiClient.patch(`/api/v1/applications/${applicationId}/reject`)),
};
