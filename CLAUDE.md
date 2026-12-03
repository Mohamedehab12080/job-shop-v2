# Job Shop backend — guide for AI assistants

Enterprise-grade Spring Boot modular monolith + in-repo shared infrastructure library (`lib/`, modeled on `D:\Projects\common lib`) + Python ML microservice (`ai-service/`) + React.js SPA (`job_shop/`), modeled after the PIMS / Kodra architecture (`D:\Projects\comments`) and grounded in [Job_Shop_Graduation_Project_Thesis_EELU.pdf](Documents/Job_Shop_Graduation_Project_Thesis_EELU.pdf).

> **Current Migration State:** The codebase is transitioning from the legacy flat package layout under `src/main/java/com/example/JOBSHOP/JOBSHOP/` to the PIMS-style multi-module layout (`lib/*`, `platform/<module>/{model,api,repository,core}`, `jobshop/jobshop-app`, and `ai-service/`). See [`.kodra/plans/01-pims-architecture-refactor.md`](.kodra/plans/01-pims-architecture-refactor.md).

All engineering rules live in [`.kodra/conventions`](.kodra/conventions/README.md). **Read only the document for the task at hand** — each convention ends with a checklist.

## Which document for which task

| Task | Read |
|---|---|
| Endpoint, service, repository, entity, mapper, test | [`code-patterns.md`](.kodra/conventions/code-patterns.md) |
| Shared `lib/` modules, `@Import*` annotations, test mocks | [`library-structure.md`](.kodra/conventions/library-structure.md) |
| Shared entity embeddables & `AbstractQueryBuilderV2` filters | [`embeddables-and-filters.md`](.kodra/conventions/embeddables-and-filters.md) |
| Any new id (domain, event, scope, error code) | [`ids-and-errors.md`](.kodra/conventions/ids-and-errors.md) |
| Publish / consume async domain events & notifications | [`event-sourcing.md`](.kodra/conventions/event-sourcing.md) |
| API scopes, roles (`ADMIN > EMPLOYER > JOB_SEEKER`), JWT | [`security-scopes.md`](.kodra/conventions/security-scopes.md) |
| Liquibase changesets, master changelog | [`liquibase.md`](.kodra/conventions/liquibase.md), [`database.md`](.kodra/conventions/database.md) |
| OpenAPI 3.0 specs & Swagger generation | [`swagger.md`](.kodra/conventions/swagger.md) |
| New module, Maven POM, BOMs (`lib-bom` + `platform-bom`) | [`repository-layout.md`](.kodra/conventions/repository-layout.md), [`maven.md`](.kodra/conventions/maven.md) |
| Environment properties & externalized secrets | [`configuration.md`](.kodra/conventions/configuration.md) |
| Module documentation (`.docs/`) & review concerns | [`module-docs.md`](.kodra/conventions/module-docs.md) |
| Target refactoring roadmap & endpoint migration | [`01-pims-architecture-refactor.md`](.kodra/plans/01-pims-architecture-refactor.md) |

What each module does today (current endpoints, entities, tables, flows, and open review concerns) is documented in `platform/<module>/.docs/` (master index: [`platform/.docs/README.md`](platform/.docs/README.md)). Keep module docs current whenever changing a module.

## Reserved `lib/` Prefixes (`10`–`20`) & Platform Module Prefixes (`21`–`28`)

Prefixes `10`–`20` belong to `lib/` (matching `common lib/id-prefixes.md`) so `sc_domain`, `sc_event`, and `usr_scope` IDs never collide:
- **`lib/`:** `security` `10` · `workflow` (reserved) `11` · `sql-db-adapter` `12` · `id-counter` `13` · `common` `14` · `ai-adapter` `18` · `service-context` `19` · `rest` `20`

| Platform Module | Prefix | Table Prefix | Domains |
|---|---|---|---|
| `user` | `21` | `usr_` | `USER` (`2101`), `AUTH` (`2102`), `FOLLOW` (`2103`), `LOCATION` (`2104`) |
| `catalog` | `22` | `cat_` | `SKILL` (`2201`), `QUALIFICATION` (`2202`), `FIELD` (`2203`), `JOB_TEMPLATE` (`2204`) |
| `company` | `23` | `cmp_` | `COMPANY` (`2301`), `COMPANY_FIELD` (`2302`), `EMPLOYER` (`2303`) |
| `job-seeker` | `24` | `js_` | `JOB_SEEKER` (`2401`), `JOB_SEEKER_SKILL` (`2402`), `JOB_SEEKER_CV` (`2403`) |
| `post` | `25` | `pst_` | `POST` (`2501`), `POST_SEARCH` (`2502`) |
| `application` | `26` | `app_` | `APPLICATION` (`2601`) |
| `matching` | `27` | `mch_` | `MATCHING` (`2701`), `AI_RECOMMENDATION` (`2702`) |
| `notification` | `28` | `ntf_` | `NOTIFICATION` (`2801`) |

ID scheme: Domain `PPDD`, Event `PPDDEE`, API Scope `PP00NN` (or `PPNNNN`), Error Code `<DOMAIN>-NNNN` (4-digit per domain).

## Guardrails

- **Never commit secrets**: DB passwords, JWT signing keys, and SMTP credentials belong strictly in environment variables or `jobshop/config/<profile>/` (never in Java constants or `application.properties`).
- **Never edit generated code** (`*/generated/*`, `model.generated`, `controller.generated`): update `_swagger/*.yaml` and regenerate.
- **No JPA `ddl-auto=update` in target architecture**: schema changes go through versioned Liquibase `cs-YYYY-MM-DD-N.xml` changesets only; `lib/` holds changesets without a master, and `jobshop/_liquibase/db.changelog-master.xml` includes them in order.
- **Keep layer & library boundaries strict**: business modules depend on `lib/` APIs/models (`<scope>provided</scope>`) and other modules' `-api` (or `ModuleProxyService`), never `-core` or `-repository`; `jobshop-app` brings all `-core` implementations via `@Import*`.
- **Reuse `lib/` cross-cutting foundations**: use `lib/common` (`BusinessException`, `Domains`/`Events`/`Errors`, `ValidateService`), `lib/sql-db-adapter` (`Title`, `Description`, `Activation`, `SoftDeletion`, `AbstractQueryBuilderV2`, `AuditEventListener`), `lib/user-adapter` (`SyncedUser`, `CreationAudit`, `ModificationAudit`), `lib/security`, `lib/rest`, `lib/session`, `lib/logger` (`@LogClass`), and `lib/mq` instead of reimplementing them.
- **Verify ownership & roles**: every mutating or private endpoint enforces both `@Secured` / `@PreAuthorize` scope checks and resource ownership in `-core` services.
- **Separate Python ML from Java**: `ai-service/` runs as a standalone Flask/FastAPI service invoked via `matching/adapter/ai-matching-adapter` (extending `lib/ai-adapter`), never embedded inside `src/main/java`.
- **Keep frontend sync tracked**: any REST path or DTO contract modernization must update [`job_shop/.docs/api-migration-map.md`](job_shop/.docs/api-migration-map.md) and `job_shop/src/store/`.

## Build & Run

```bash
# Legacy monolith build (current state)
./mvnw clean test-compile

# Target multi-module build (in-repo lib/ + platform/ + jobshop-app)
mvn -o -B -pl platform/<module>/<module>-core -am test-compile
mvn clean install -DskipTests
```
