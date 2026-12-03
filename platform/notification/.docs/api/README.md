# Notification module — APIs

Currently, no REST notification inbox exists; emails are dispatched inline inside controllers. Target endpoints for Thesis FR-09:

| Target Method & Path | Auth / Scope | Functional Description |
|---|---|---|
| `GET /api/v1/notifications` | `280001` (`READ_OWN_NOTIFICATIONS`) | Returns paginated notifications for authenticated user |
| `PATCH /api/v1/notifications/{notificationId}/read` | `280001` | Marks notification as read (ownership enforced) |
| `PATCH /api/v1/notifications/read-all` | `280001` | Marks all user notifications as read |
