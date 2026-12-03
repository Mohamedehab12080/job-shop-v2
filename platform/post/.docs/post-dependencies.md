# Post module — Dependencies

| Type | Artifact | Purpose |
|---|---|---|
| In-repo `lib/` | `common-{model,api}`, `logger-adapter-api`, `rest-adapter-api` | `BusinessException`, `@LogClass`, REST error contracts |
| In-repo `lib/` | `sql-db-adapter-{model,api,core}`, `user-adapter-{model,api}` | `AbstractQueryBuilderV2`, `Title`/`Description`/`Activation`/`SoftDeletion`, `CreationAudit`/`ModificationAudit` |
| In-repo `lib/` | `service-context-api`, `mq-adapter-api` | `POST_PUBLISHED` (`250101`) & `POST_DELETED` (`250102`) event emission via `MQClientService` |
| In-repo `lib/` | `unit-test`, `security-adapter-mock`, `user-adapter-mock` | Unit & isolated post tests |
| In-repo `platform/` | `company-api`, `catalog-api` | `Employer` & `CompanyProfile` ownership, `Field`/`JobTemplate` references |
| Async Events (target) | `POST_PUBLISHED`, `POST_DELETED` | Consumed by `matching/adapter/ai-matching-adapter` to sync `ai-service` live corpus |
