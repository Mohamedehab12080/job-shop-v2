# Job Shop Backend — Engineering Guide

Modular Spring Boot 3.4.5 application (`jobshop/jobshop-app`) with an in-repo shared infrastructure library suite (`lib/`), 9 bounded business modules (`platform/`), a Python ML microservice (`ai-service/`), and a React.js SPA (`job_shop/`), grounded in [Job_Shop_Graduation_Project_Thesis_EELU.pdf](Documents/Job_Shop_Graduation_Project_Thesis_EELU.pdf).

> **Backend Status — Complete (`Phases 0–6 [Done]`):** All 9 business modules (`21`–`29`), shared libraries (`10`–`20`), Liquibase migrations (`jobshop/_liquibase/db.changelog-master.xml`), executable assembly (`jobshop/jobshop-app`), and legacy monolith retirement are complete and verified (`78/78` Maven reactor modules, `74/74` automated tests passing). See [`docs/backend-final-review.md`](docs/backend-final-review.md) and [`.kodra/plans/01-modular-architecture-refactor.md`](.kodra/plans/01-modular-architecture-refactor.md).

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
| Modular architecture roadmap & completion gates | [`01-modular-architecture-refactor.md`](.kodra/plans/01-modular-architecture-refactor.md) |

Each module documents its endpoints, entities, tables, flows, and resolved review concerns in `platform/<module>/.docs/` (master index: [`platform/.docs/README.md`](platform/.docs/README.md)).

## Reserved `lib/` Prefixes (`10`–`20`) & Platform Module Prefixes (`21`–`29`)

Prefixes `10`–`20` belong to `lib/` so `sc_domain`, `sc_event`, and `usr_scope` IDs never collide:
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
| `file` | `29` | `fl_` | `FILE` (`2901`) |

ID scheme: Domain `PPDD`, Event `PPDDEE`, API Scope `PP00NN` (or `PPNNNN`), Error Code `<DOMAIN>-NNNN` (4-digit per domain).

## Guardrails

- **Never commit secrets**: DB passwords, JWT signing keys, and SMTP credentials belong strictly in environment variables or `jobshop/config/<profile>/` (never in Java constants or `application.properties`).
- **Never edit generated code** (`*/generated/*`, `model.generated`, `controller.generated`): update `_swagger/*.yaml` and regenerate.
- **No JPA `ddl-auto=update`**: schema changes go through versioned Liquibase `cs-YYYY-MM-DD-N.xml` changesets only; `lib/` holds changesets without a master, and `jobshop/_liquibase/db.changelog-master.xml` includes them in order (`spring.jpa.hibernate.ddl-auto=validate`).
- **Keep layer & library boundaries strict**: business modules depend on `lib/` APIs/models (`<scope>provided</scope>`) and other modules' `-api` (or `ModuleProxyService`), never `-core` or `-repository`; `jobshop-app` brings all `-core` implementations via explicit `@Import*`.
- **Use JPA Static Metamodel QueryBuilders**: all repository lookups and filters use `*SearchFilter` + `*QueryBuilder` (`AbstractQueryBuilderV2.path(...)`) with hibernate-jpamodelgen metamodels — zero `"item.*"` string literals and zero redundant derived `*JPARepository` query methods.
- **Reuse `lib/` cross-cutting foundations**: use `lib/common`, `lib/sql-db-adapter`, `lib/user-adapter`, `lib/security`, `lib/rest`, `lib/session`, `lib/logger` (`@LogClass`), `lib/proxy-adapter`, and `lib/mq`.
- **Verify ownership & roles**: every mutating or private endpoint enforces both `@Secured` scope checks and resource ownership in `-core` services.
- **Separate Python ML from Java**: `ai-service/` runs as a standalone FastAPI service invoked via `matching/adapter/ai-matching-adapter`.
- **Keep frontend sync tracked**: frontend migration specs, conventions, and progress live under `job_shop/.kodra/` and `job_shop/.docs/`.

## Build & Run

```bash
# Full reactor build and test verification (all 78 modules)
mvn -o clean install

# Fast targeted module + dependencies compile/test
mvn -o -B -pl platform/<module>/<module>-core -am test

# Unified application E2E verification
mvn -o test -pl jobshop/jobshop-app
```
