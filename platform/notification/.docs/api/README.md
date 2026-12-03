# Notification module — APIs

Currently, no REST notification inbox exists; emails are dispatched inline inside controllers. Target endpoints for Thesis FR-09:

| Target Method & Path | Auth / Scope | Functional Description |
|---|---|---|
| `GET /api/v1/notifications` | `280001` (`READ_OWN_NOTIFICATIONS`) | Returns paginated notifications for authenticated user |
| `PATCH /api/v1/notifications/{notificationId}/read` | `280001` | Marks notification as read (ownership enforced) |
| `PATCH /api/v1/notifications/read-all` | `280001` | Marks all user notifications as read (`MarkAllReadResponseVTO`) |

## OpenAPI Code Generation (`_swagger/`)

- Specs & scripts: [`notification-common.yaml`](../../_swagger/notification-common.yaml), [`notification-inbox.yaml`](../../_swagger/notification-inbox.yaml), [`generate.bat`](../../_swagger/generate.bat), [`generate.sh`](../../_swagger/generate.sh).
- Generated models (`notification-model`): `com.jobshop.platform.notification.model.generated.{NotificationVTO,NotificationPageVTO,MarkAllReadResponseVTO}` (using domain enum [`NotificationType`](../../notification-model/src/main/java/com/jobshop/platform/notification/model/enums/NotificationType.java)).
- Generated controller interface (`notification-core`): [`NotificationController.java`](../../notification-core/src/main/java/com/jobshop/platform/notification/controller/generated/NotificationController.java), implemented by [`NotificationControllerImpl.java`](../../notification-core/src/main/java/com/jobshop/platform/notification/controller/NotificationControllerImpl.java).
