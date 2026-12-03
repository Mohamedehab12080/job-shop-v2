# Global Architecture & Security Concerns (All Resolved in Phases 0–6)

Cross-cutting findings identified in the legacy codebase and systematically resolved across the modular backend implementation (Phases 0–6).

## 1. [Resolved] Hardcoded secrets in source control
- **Severity:** High | **Confidence:** High
- **Legacy Targets (Retired in Phase 6):** `JwtConstant.java`, `mailSenderConfig.java`, and legacy `application.properties`.
- **Resolution:** All secrets were moved to environment variables (`JWT_SECRET`, `MAIL_USERNAME`, `MAIL_PASSWORD`, `DB_USERNAME`, `DB_PASSWORD`) externalized in `jobshop/config/<profile>/`.

## 2. [Resolved] Broken JWT authorities and unguarded Bearer parsing
- **Severity:** High | **Confidence:** High
- **Legacy Targets (Retired in Phase 6):** Legacy `jwtProvider`, `JwtTokenValidator`, and `userRegistrationSecurityConfig`.
- **Resolution:** Replaced with `lib/security` (`JWTServiceImpl`, `AuthenticationRESTFilter`, `SecurityErrorResponses` returning `ErrorVTO` `401 JWT_TOKEN-0005` / `403 JWT_TOKEN-0006` with filter-chain CORS) and `RoleHierarchy` (`ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER`).

## 3. [Resolved] Missing ownership and tenant isolation checks
- **Severity:** High | **Confidence:** High
- **Legacy Targets (Retired in Phase 6):** Legacy `postCotroller`, `jobSeekerRestController`, and `employerController`.
- **Resolution:** All controllers enforce `@Secured` numeric scopes (`usr_scope`), while `-core` services read caller identity via `SyncedUserAdapterService.getCurrentUserId()` and enforce tenant/resource ownership (`403 COMPANY-0003`, `POST-0002`, `JOB_SEEKER_SKILL-0002`, `APPLICATION-0004`, `NOTIFICATION-0002`).

## 4. [Resolved] Mutable state in singleton service beans
- **Severity:** High | **Confidence:** High
- **Legacy Targets (Retired in Phase 6):** Legacy `applicationServiceImpl.java`.
- **Resolution:** Replaced by stateless `ApplicationServiceImpl` (constructor-injected `final` dependencies only) and immutable local `MatchEvaluation` DTOs.

## 5. [Resolved] Python ML artifacts embedded inside Java source tree
- **Severity:** High | **Confidence:** High
- **Resolution:** Extracted in Phase 1 to standalone [`ai-service/`](../../ai-service/.docs/README.md) with in-memory TF-IDF/Random Forest state (`RLock`), `openapi.yaml`, `Dockerfile`, and `7/7` `pytest` tests; Java integration lives in `platform/matching/adapter/ai-matching-adapter` with bounded `RestClient` timeouts and deterministic fallback.

## 6. [Resolved] `ddl-auto=update` and mixed Thymeleaf/REST controllers
- **Severity:** Medium | **Confidence:** High
- **Resolution:** All profiles enforce `spring.jpa.hibernate.ddl-auto=validate` against [`jobshop/_liquibase/db.changelog-master.xml`](../../jobshop/_liquibase/db.changelog-master.xml), and legacy Thymeleaf templates (`templates/*.html`) + MVC controllers were retired in Phase 6 in favor of OpenAPI `/api/v1/**` REST controllers and the React SPA (`job_shop/`).

## 7. [Resolved] Synchronous blocking mail and ML calls in request threads
- **Severity:** Medium | **Confidence:** High
- **Resolution:** Auth, post, and application domain events are published transactionally via `MQClientService.sendTransactionalMessage` (`lib/mq`) after DB commit and consumed idempotently by `notification-core` (`ntf_notification` / `ntf_email_log`) and `ai-matching-adapter` (`mch_ai_sync_outbox`).

## 8. [Resolved] Java 17 + Spring Boot 3.4.5 + Springdoc toolchain alignment
- **Severity:** High | **Confidence:** High
- **Resolution:** Standardized the entire 78-module Maven reactor on **Java 17 + Spring Boot 3.4.5 + Jackson 2** (`lib-bom`, `platform-bom`), and aligned `lib/swagger/pom.xml` to `swagger-annotations-jakarta:2.2.29` (matching `springdoc-openapi-starter-webmvc-ui:2.8.6`) so `/v3/api-docs` and Swagger UI render cleanly in `jobshop-app`.

## 9. [Resolved] Liquibase portability and pagination safeguards
- **Severity:** Medium | **Confidence:** High
- **Resolution:** `SyncedUser` and `User` map cleanly to non-reserved `usr_user` without hardcoded database catalog attributes, `PaginationInfo.noPagination()` clears default page size caps cleanly for internal list queries (`SqlDbAdapterPaginationAndSortingTest`), and all platform repositories enforce Hibernate JPA static metamodel `QueryBuilder`s without redundant derived JPA query methods.
