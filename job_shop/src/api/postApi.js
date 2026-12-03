import { apiClient, unwrap } from "./client";

/** OpenAPI contract: `platform/post/_swagger/post-management.yaml` */
export const postApi = {
  createPost: (payload) => unwrap(apiClient.post("/api/v1/posts", payload)),
  searchPosts: (filters = {}) => unwrap(apiClient.post("/api/v1/posts/search", filters)),
  getPostById: (postId) => unwrap(apiClient.get(`/api/v1/posts/${postId}`)),
  updatePost: (postId, payload) => unwrap(apiClient.put(`/api/v1/posts/${postId}`, payload)),
  deletePost: (postId) => unwrap(apiClient.delete(`/api/v1/posts/${postId}`)),
  getCompanyPosts: (companyId) => unwrap(apiClient.get(`/api/v1/companies/${companyId}/posts`)),
  getEmployerPosts: (employerId) => unwrap(apiClient.get(`/api/v1/employers/${employerId}/posts`)),
};
