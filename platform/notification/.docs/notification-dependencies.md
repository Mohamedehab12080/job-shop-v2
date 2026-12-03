# Notification module — Dependencies

| Type | Artifact | Purpose |
|---|---|---|
| In-repo `lib/` | `common-{model,api}`, `logger-adapter-api`, `rest-adapter-api`, `unit-test` | `BusinessException`, `@LogClass`, REST error contracts |
| In-repo `lib/` | `sql-db-adapter-{model,api,core}`, `user-adapter-{model,api}` | `ntf_notification` persistence, `CreationAudit`/`ModificationAudit`, `SyncedUser` |
| In-repo `lib/` | `mq-adapter-{api,core}` (`@ImportArtemisMQAdapter`), `service-context-api`, `session-manager-api` | `MQListenerService`, `MQEventListenerHandler`, `MQRequestContextService`, `ActiveMQErrorHandler` |
| In-repo `platform/` | `user-model`, `application-model` | Event payloads (`UserRegisteredEventData`, `PasswordResetEventData`, `ApplicationSubmittedEventData`, `ApplicationDecidedEventData`) |
| Third-party | `spring-boot-starter-mail` | Asynchronous SMTP delivery |
