# Notification module — Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Pending]` | High | [`mailSenderConfig.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/config/mailSenderConfig.java#L19-L20) hardcodes Gmail username and app password in source code |
| `02` | `[Pending]` | High | [`registrationCompleteEventListener.java`](../../../../src/main/java/com/example/JOBSHOP/JOBSHOP/Registration/event/listener/registrationCompleteEventListener.java#L37-L38) holds mutable `User theUser` and `String url` fields on a singleton `@Component` |
| `03` | `[Pending]` | Medium | Controllers invoke SMTP mail methods synchronously on HTTP request threads and swallow exceptions via `e.printStackTrace()` |
