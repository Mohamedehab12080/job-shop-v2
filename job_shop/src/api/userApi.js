import { apiClient, cleanParams, unwrap } from "./client";

/** OpenAPI contracts: `platform/user/_swagger/user-{user,location}.yaml` */
export const userApi = {
  getCurrentUser: () => unwrap(apiClient.get("/api/v1/users/me")),
  updateCurrentUser: (payload) => unwrap(apiClient.put("/api/v1/users/me", payload)),
  getUserById: (userId) => unwrap(apiClient.get(`/api/v1/users/${userId}`)),
  searchUsers: ({ query, page = 0, size = 20 } = {}) =>
    unwrap(apiClient.get("/api/v1/users", { params: cleanParams({ query, page, size }) })),
  updateContacts: (contacts) =>
    unwrap(apiClient.put("/api/v1/users/me/contacts", { contacts })),
  toggleFollow: (userId) => unwrap(apiClient.put(`/api/v1/users/${userId}/follow`)),
  getFollowers: (userId) => unwrap(apiClient.get(`/api/v1/users/${userId}/followers`)),
  getFollowings: (userId) => unwrap(apiClient.get(`/api/v1/users/${userId}/followings`)),
  findAllLocations: () => unwrap(apiClient.get("/api/v1/locations")),
  findAllLocationValues: () => unwrap(apiClient.get("/api/v1/locations/values")),
};
