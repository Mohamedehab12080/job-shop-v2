# Notification module â€” Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Resolved in platform/notification]` | High | Legacy `../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/config/mailSenderConfig.java#L19-L20` (retired in Phase 6) hardcodes Gmail credentials (Phase 2 externalizes `MAIL_USERNAME`/`MAIL_PASSWORD`/`MAIL_ENABLED` via `EmailDispatchServiceImpl`) |
| `02` | `[Resolved in platform/notification]` | High | Legacy `../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/event/listener/registrationCompleteEventListener.java#L37-L38` (retired in Phase 6) holds mutable state (replaced by stateless `UserEventMQHandler`) |
| `03` | `[Resolved in platform/notification]` | Medium | Legacy controllers invoke SMTP synchronously on HTTP threads (replaced by `MQClientService.sendTransactionalMessage` post-commit + `AMQUserEventListener` / `EmailDispatchServiceImpl` with `ntf_email_log` tracking) |
