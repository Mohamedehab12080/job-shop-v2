# Job Shop Backend — Final Architecture Review & Acceptance Report

> **Review Date:** 2026-12-03  
> **Scope:** Full backend (`lib/*`, `platform/*`, `jobshop/_liquibase`, `jobshop/jobshop-app`, `ai-service/`) after completion & merge of Phases 0–6 (`febbb7b`)  
> **Status:** **ACCEPTED — Backend Complete**

---

## 1. Executive Summary

The **Job Shop** backend migration from a coupled monolithic Spring Boot application (`src/main/java/com/example/JOBSHOP/JOBSHOP/`) into a clean **78-module Maven Modular Monolith + FastAPI AI Microservice** is complete. All legacy Java sources, Thymeleaf templates, and `pom.legacy.xml` have been retired in Phase 6 (`febbb7b`), schema evolution is governed strictly by Liquibase (`spring.jpa.hibernate.ddl-auto=validate`), and every module passes unit and integration verification.

---

## 2. Final Backend Module Inventory

### 2.1 Shared In-Repo Infrastructure (`lib/`, Prefixes `10`–`20`)

- `lib-bom`, `swagger`, `unit-test`
- `common` (`14`): `Domains`, `Events`, `Errors`, `BusinessException`, `TitleTO`/`DescriptionTO`, `ErrorVTO`, `ValidateService`
- `logger`: `@LogClass`, `@LogFunction`, sensitive token masking (`<hidden>`)
- `json`: JSON adapter utilities
- `session`: `ThreadLocalRequestContext` + SLF4J `MDC` keys
- `rest` (`20`): `RESTGlobalExceptionHandler` (`400`/`404`/`405`/`415`/`500`), `InitRequestContextRESTFilter`, `RESTWebConfig`
- `security` (`10`): `JWTServiceImpl`, `AuthenticationRESTFilter`, `SecurityConfiguration`, `SecurityErrorResponses`, `@Secured` (`ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER`) + `_test/security-adapter-mock`
- `sql-db-adapter` (`12`): `Title`, `Description`, `Activation`, `SoftDeletion`, `PaginationInfo`, `SortingInfo`, `AbstractQueryBuilderV2`, `AuditEventListener`
- `user-adapter`: `SyncedUser`, `CreationAudit`, `ModificationAudit`, `CreationVTO`, `ModificationVTO` + `_test/user-adapter-mock`
- `service-context` (`19`): `sc_domain`, `sc_event` metadata registry
- `mq`: ActiveMQ Artemis transactional after-commit publisher & listener interceptor
- `proxy-adapter`: `ModuleProxyService` (`Local` / `REST`) + `ServiceAuthRestClientInterceptor`
- `ai-adapter` (`18`): Base AI client configuration and error abstractions

### 2.2 Platform Business Modules (`platform/`, Prefixes `21`–`29`)

| Prefix | Module | Table Prefix | Responsibilities |
|---|---|---|---|
| `21` | `user` | `usr_` | JWT auth, signup, email verification, password reset, roles/scopes RBAC, profiles, contacts, follow graph, locations |
| `22` | `catalog` | `cat_` | Admin-managed Skills, Qualifications, Fields, and Job Templates with Company exclusion SPI |
| `23` | `company` | `cmp_` | Multi-tenant Company Admin profiles, Company Fields (skills/qualifications/templates), Employer provisioning & scoping |
| `24` | `job-seeker` | `js_` | Candidate profiles, inventory (skills/qualifications), unified disk-backed CVs (`fileFid`, zero BLOB) |
| `25` | `post` | `pst_` | 3NF job posts, template inheritance, Employer field authorization, JPA Metamodel search, `POST_PUBLISHED`/`POST_DELETED` events |
| `26` | `application` | `app_` | ≥50% compatibility gate, duplicate guard (`uk_app_seeker_post`), domain-`2601` CV snapshots, ranked review, accept/reject |
| `27` | `matching` | `mch_` | Deterministic Thesis Eq. 3.1 ratio engine, `ai-matching-adapter` bounded `RestClient` + fallback, `mch_ai_sync_outbox` |
| `28` | `notification` | `ntf_` | Idempotent Artemis consumers (`USER_*`, `APPLICATION_*`), `source_event_key`, inbox API, externalized SMTP (`ntf_email_log`) |
| `29` | `file` | `fl_` | Domain-partitioned disk storage, FID generator (`domain + yyMMdd + counter`), versioning, path-traversal protection, `FileMgtProxyService` |

### 2.3 Companion Services & Runtime Host

- **`jobshop/jobshop-app`**: Unified Spring Boot 3.4.5 executable JAR (`JobshopApplication`, `ServiceProxyConfig`), hosting all `@Import*` modules, OpenAPI `/v3/api-docs`, Swagger UI, Actuator health, and `jobshop/_liquibase/db.changelog-master.xml`.
- **`ai-service/`**: Standalone Python 3.12 FastAPI ML microservice (TF-IDF `(1,2)`-gram + Random Forest classifier + Cosine Similarity hybrid ranking + live `/corpus/posts` mutation).

---

## 3. Architectural & Quality Verification Summary

- **Repository & Query Discipline:** Zero `"item.*"` string literals across all `*QueryBuilder` classes (100% Hibernate JPA static metamodel `path(...)`), and zero redundant derived `*JPARepository` query methods (`findBy*`/`existsBy*`/`countBy*`/`deleteBy*`).
- **Contract Governance:** OpenAPI 3.0 YAML specs under `platform/*/_swagger/` and unified `/v3/api-docs` verified via [swagger.md](../.kodra/conventions/swagger.md) (`swagger-annotations-jakarta:2.2.29` aligned with `springdoc-openapi:2.8.6`).
- **Cross-Cutting Security & Review Concerns (`G-01`–`G-09`):** All 9 global concerns in [`.kodra/concerns/README.md`](../.kodra/concerns/README.md) and all 37 module review items across `platform/*/.docs/review/` are **Resolved**.
- **Automated Verification (`78/78` Maven modules + Python ML service):**
  - `lib/*` unit tests: **39/39 passed**
  - `platform/*` + `ai-matching-adapter` unit & Liquibase `ddl-auto=validate` integration tests: **34/34 passed**
  - `jobshop-app` full cross-module E2E test & executable Boot fat JAR repackage: **1/1 passed**
  - `ai-service/` (`pytest -v`): **7/7 passed** (`97.67%` accuracy, `98.84%` top-3 accuracy, `97.99%` macro F1 in Phase 1 test report)

---

## 4. Acceptance Sign-Off & Next Phase Handover

The backend API surface (`/api/v1/**`), OpenAPI `_swagger/*.yaml` contracts, JWT security scopes, file upload/download flows, and Liquibase migrations are **frozen, verified, and ready for Frontend Phase integration** in [`job_shop/`](../job_shop/).
