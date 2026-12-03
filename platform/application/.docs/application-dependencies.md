# Application module — Dependencies

| Type | Artifact | Purpose |
|---|---|---|
| In-repo `lib/` | `common-{model,api}`, `logger-adapter-api`, `rest-adapter-api` | `BusinessException`, `@LogClass`, REST error contracts |
| In-repo `lib/` | `sql-db-adapter-{model,api,core}`, `user-adapter-{model,api}` | `AbstractQueryBuilderV2`, `CreationAudit`/`ModificationAudit`, `SyncedUserAdapterService` |
| In-repo `lib/` | `service-context-api`, `mq-adapter-api`, `unit-test` | `APPLICATION_SUBMITTED` (`260101`) & `APPLICATION_DECIDED` (`260102`) event emission via `MQClientService` |
| In-repo `platform/` | `post-api`, `job-seeker-api`, `matching-api` | Post & seeker validation, deterministic match ratio & gap calculation |
| Async Events (target) | `APPLICATION_SUBMITTED`, `APPLICATION_DECIDED` | Consumed by `notification-core` for employer & job seeker alerts |
