import { apiClient, cleanParams, unwrap } from "./client";

/** OpenAPI contract: `platform/notification/_swagger/notification-inbox.yaml` */
export const notificationApi = {
  getNotifications: ({ unreadOnly = false, page = 0, size = 20 } = {}) =>
    unwrap(
      apiClient.get("/api/v1/notifications", {
        params: cleanParams({ unreadOnly, page, size }),
      })
    ),
  markAsRead: (notificationId) =>
    unwrap(apiClient.patch(`/api/v1/notifications/${notificationId}/read`)),
  markAllAsRead: () => unwrap(apiClient.patch("/api/v1/notifications/read-all")),
};
