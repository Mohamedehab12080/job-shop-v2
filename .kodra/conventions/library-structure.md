# Library structure conventions (`lib/`)

Defines how the shared infrastructure libraries (modeled on `D:\Projects\common lib` / `algoora.lib`) live directly inside the Job Shop repository under `lib/` instead of an external Maven/Nexus repository.

## 1. Included vs. Excluded Modules from `common lib`

Job Shop embeds the core runtime, persistence, security, messaging, AI, and testing libraries in `lib/` and omits Algoora-internal DevOps/hardware adapters:

| Library Folder (`lib/<name>`) | Prefix | Included in Job Shop | Role in Job Shop |
|---|---|---|---|
| `lib-bom` | — | Yes | Central BOM managing all `lib/*` artifact versions (`com.jobshop.lib:lib-bom`) |
| `common` | `14` | Yes | `Domains`, `Events`, `Errors`, `BusinessException`, `ErrorVTO`, `TitleTO`/`DescriptionTO`, `Lookup*`, `ValidateService`, `@ImportCommon` |
| `logger` | — | Yes | `@LogClass`, `@LogFunction`, `InputOutputLogAspect` (masks JWT tokens as `<hidden>` in DEBUG logs), `FnExecutionTimeLogAspect` |
| `json` | — | Yes | JSON serialization utilities (`JsonAdapter`) |
| `session` | — | Yes | `ThreadLocalRequestContext` + SLF4J `MDC` keys (`USER_ID`, `USERNAME`, `REQUEST_TYPE`, `REQUEST_DESTINATION`), `@ImportRequestContext` |
| `rest` | `20` | Yes | `RESTGlobalExceptionHandler` (`400 REST-0004`, `404 REST-0005`, `405 REST-0006`, `415 REST-0007`, `500 REST-0001`), `RESTWebConfig`, `InitRequestContextRESTFilter`, `@ImportRESTAdapter` |
| `security` (+ `_test/security-adapter-mock`) | `10` | Yes | `JWTService`, `SecurityConfiguration`, `AuthenticationRESTFilter`, `SecurityErrorResponses` (`401 JWT_TOKEN-0005`, `403 JWT_TOKEN-0006` + filter-chain CORS), `@ImportSecurityAdapter`, `@ImportSecurityAdapterMock` |
| `sql-db-adapter` (+ `sql-db-adapter-test`) | `12` | Yes | `Title`, `Description`, `Activation`, `SoftDeletion`, `SearchFilter`, `PaginationInfo`, `SortingInfo`, `AbstractQueryBuilderV2`, `AuditEventListener`, `HibernateJpaInterceptor`, `@ImportSQLDBAdapter` |
| `user-adapter` (+ `_test/user-adapter-mock`) | — | Yes | `SyncedUser`, `CreationAudit`, `ModificationAudit`, `CreationAudited`, `ModificationAudited`, `CreationVTO`, `ModificationVTO`, `LightUserVTO`, `SyncedUserAdapterService`, `@ImportUserAdapterMock` |
| `service-context` | `19` | Yes | `sc_domain`, `sc_event`, `SCDomain`, `SCEvent` domain/event metadata registry + Liquibase baseline |
| `mq` | — | Yes | ActiveMQ Artemis `MQClientService`, `MQListenerService`, `MQRequestContextService`, `ActiveMQErrorHandler`, `@ImportArtemisMQAdapter` |
| `proxy-adapter` | — | Yes | `ModuleProxyService` (`LOCAL` / `REST` proxies), `LazyProxyHandler`, `@ImportProxyAdapter` |
| `ai-adapter` | `18` | Yes | `AIAdapterConfig`, `AIDomains(1801)`, `AIErrors`, `@ImportAIAdapter` — base contract used by `matching/adapter/ai-matching-adapter` |
| `id-counter` | `13` | Optional | `ctr_*` structured ID generator (include if encoded IDs are added; otherwise standard `IDENTITY` PKs apply) |
| `swagger`, `unit-test` | — | Yes | Shared OpenAPI config & unified JUnit/Mockito/Spring-Test starter |
| `vcs-adapter`, `vcs-host-adapter`, `task-tracker-adapter`, `doc-generator-adapter`, `barcode-adapter` | `15`–`17` | Excluded | Algoora internal Git/ADO/GitHub/PDF/QR tooling — not required for Job Shop runtime |

## 2. Folder & Package Rules (`common lib` Standard)

```
lib/<library>/
├── <library>-model/         <root>.model.{config,dto,entity,enums,event,filter,generated,interfaces}
├── <library>-api/           <root>.api.service (and repository if applicable)
├── <library>-repository/    <root>.repository (only if DB-backed, e.g. service-context)
├── <library>-core/          <core root>.annotation.{config,imports} + <core root>.core.{service,aspect,error,filter,mapper}
├── _swagger/                OpenAPI YAML schemas (`common.yaml`, `user-adapter.yaml`, `sql-db-adapter.yaml`, `service-context.yaml`)
├── _liquibase/changes/      schema & seed changesets (NO `db.changelog-master.xml` inside `lib/`)
└── _test/                   test-only mocks (`user-adapter-mock`, `security-adapter-mock`)
```

Rules:
- **`adapter` is never a package segment** (appears only in folder and `artifactId` names: `com.jobshop.lib.sql.db.model`, not `...adapter.model`, or matching PIMS convention).
- **One-way dependencies:** `core -> api -> model`. Neither `model` nor `api` ever depends on `core` or product SDKs.
- **Leaf-package scanning:** `@Import<Library>Core` / `@Import<Library>Adapter` scans explicit leaf packages (`core.service`, `core.mapper`) or imports `@Configuration` classes explicitly—never scanning a shared root package.
- **Test Mocks:** `user-adapter-mock` and `security-adapter-mock` read from `MockUsers` so isolated service/module tests can authenticate with `Authorization: Bearer <username>` and assign scopes at startup without a live user DB.

## Recipe

1. Keep all `lib/*` modules inside the Job Shop root Maven reactor so `mvn -am` builds them directly from source without Nexus.
2. Never place business logic or Job Shop domain entities inside `lib/`.
3. Import shared library behavior into `platform/*` and `jobshop-app` strictly via `@Import*` annotations and `<scope>provided</scope>` `-api`/`-model` dependencies.
