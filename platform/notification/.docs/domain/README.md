# Notification module — Domains, Events & Errors

- **Module Prefix:** `28`

| ID | Constant | Type | Description |
|---|---|---|---|
| `2801` | `NOTIFICATION` | Domain | `jobshop.platform.notification.notification` |

## Consumed Events (`lib/mq` Listeners)

- `USER_REGISTERED` (`210101`) -> verification email
- `PASSWORD_RESET_REQUESTED` (`210201`) -> 1-hour JWT reset email
- `APPLICATION_SUBMITTED` (`260101`) -> employer alert + in-app notification
- `APPLICATION_DECIDED` (`260102`) -> job seeker accept/reject email + in-app notification

## Target Error Codes
- `NOTIFICATION-0001` (`404`): Notification not found.
- `NOTIFICATION-0002` (`403`): Caller does not own target notification.
