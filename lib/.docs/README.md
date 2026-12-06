# In-Repo Shared Infrastructure Libraries (`lib/`)

Job Shop embeds the shared infrastructure modules from `D:\Projects\common lib` directly inside `lib/` (built in the same Maven reactor via `lib/lib-bom` — no external Nexus repository required). Conventions are documented in [`.kodra/conventions/library-structure.md`](../../.kodra/conventions/library-structure.md) and [`.kodra/conventions/embeddables-and-filters.md`](../../.kodra/conventions/embeddables-and-filters.md).

## Included Libraries & Prefix Registry (`10`–`20`)

| Prefix | Library (`lib/<name>`) | Artifacts | `@Import*` Annotation | Purpose in Job Shop |
|---|---|---|---|---|
| `14` | `common` | `common-{model,api,core}`, `_swagger` | `@ImportCommon` | `Domains`, `Events`, `Errors`, `BusinessException`, `ErrorVTO`, `TitleTO`/`DescriptionTO`, `Lookup*`, `ValidateService` |
| — | `logger` | `logger-adapter-{api,core}` | `@ImportLogger` | `@LogClass`, `@LogFunction`, `InputOutputLogAspect` (masks JWT tokens as `<hidden>` in DEBUG logs) |
| — | `json` | `json-adapter-{api,core}` | — | JSON serialization utilities |
| — | `session` | `session-manager-{api,core}` | `@ImportRequestContext` | `ThreadLocalRequestContext` + SLF4J `MDC` (`USER_ID`, `USERNAME`, `REQUEST_TYPE`, `REQUEST_DESTINATION`) |
| `20` | `rest` | `rest-adapter-{model,api,core}` | `@ImportRESTAdapter` | `RESTGlobalExceptionHandler` (`REST-0001`/`0004`/`0005`/`0006`/`0007`), `RESTWebConfig`, `InitRequestContextRESTFilter` |
| `10` | `security` | `security-adapter-{api,core}`, `_test/security-adapter-mock` | `@ImportSecurityAdapter` / `@ImportSecurityAdapterMock` | `JWTService`, `AuthenticationRESTFilter`, `SecurityConfiguration`, `SecurityErrorResponses` (`401 JWT_TOKEN-0005`, `403 JWT_TOKEN-0006` + CORS) |
| `12` | `sql-db-adapter` | `sql-db-adapter-{model,api,core,test}`, `_swagger` | `@ImportSQLDBAdapter` | `Title`, `Description`, `Activation`, `SoftDeletion`, `*Filter` & `*Filtered`, `AbstractQueryBuilderV2`, `AuditEventListener`, `HibernateJpaInterceptor` |
| — | `user-adapter` | `user-adapter-{model,api}`, `_swagger`, `_test/user-adapter-mock` | `@ImportUserAdapterMock` | `SyncedUser` (mapped to `usr_user`), `CreationAudit`, `ModificationAudit`, `CreationVTO`/`ModificationVTO`, `LightUserVTO`, `SyncedUserAdapterService` |
| `19` | `service-context` | `service-context-{model,api,repository,core}`, `_liquibase`, `_swagger` | `@ImportServiceContext*` | `SCDomain`, `SCEvent`, `sc_domain`, `sc_event` registry + Liquibase baseline |
| — | `mq` | `mq-adapter-{api,core}` | `@ImportArtemisMQAdapter` | ActiveMQ Artemis `MQClientService`, `MQListenerService`, `MQRequestContextService`, `ActiveMQErrorHandler` |
| — | `proxy-adapter` | `proxy-adapter-{model,api,core}` | `@ImportProxyAdapter` | `ModuleProxyService` (`LOCAL` / `REST`) |
| `18` | `ai-adapter` | `ai-adapter-{model,api,core}` | `@ImportAIAdapter` | `AIAdapterConfig`, `AIDomains(1801)`, `AIErrors` (used by `matching/adapter/ai-matching-adapter`) |
| `13` | `id-counter` *(optional)* | `id-counter-{model,api,repository,core}`, `_liquibase` | — | `ctr_*` structured ID generator |
| — | `swagger`, `unit-test` | `swagger`, `unit-test` | — | Shared OpenAPI config & JUnit/Mockito/Spring-Test starter |

> **Excluded Modules:** `vcs-adapter`, `vcs-host-adapter`, `task-tracker-adapter`, `doc-generator-adapter`, `barcode-adapter` (internal DevOps/PDF/QR tooling not required for Job Shop).
> **Toolchain & Porting Notes:** See Concerns `G-08` (Java 25/Boot 4.2 vs local JDK 17/Boot 3.x) and `G-09` (`usr_user` rename, no hardcoded `@Table(catalog=...)`, unpaged lookup verification) in [`.kodra/concerns/global-architecture-and-security-concerns.md`](../../.kodra/concerns/global-architecture-and-security-concerns.md).
