# Phase 6 — Unified `jobshop-app` Cutover & Legacy Retirement

After decomposing a 10+ package coupled Spring Boot monolith into **9 self-contained PIMS-aligned platform modules**, **13 shared `lib/` modules**, and a **standalone Python FastAPI AI sidecar**, Phase 6 brings the entire system together into one clean executable composition root — [`jobshop/jobshop-app`](../../jobshop/jobshop-app/pom.xml) — and permanently retires the legacy monolith.

---

## Architecture Diagram — Composition Over Component-Scan Magic

In many Spring Boot monoliths, `@SpringBootApplication` implicitly component-scans everything under a root package, masking hidden circular dependencies and accidental bean leaks. In **`jobshop-app`**, every capability is wired explicitly via `@Import*` annotations on [`JobshopApplication.java`](../../jobshop/jobshop-app/src/main/java/com/jobshop/app/JobshopApplication.java):

```mermaid
flowchart LR
    subgraph ENTRY["jobshop-app (Port 8089)"]
        MAIN["JobshopApplication\n+ ServiceProxyConfig"]
    end

    subgraph INFRA["lib/* Adapters (10–20)"]
        SEC["Security + JWT + @Secured"]
        DB["SQLDB + AbstractQueryBuilderV2\n+ Hibernate Metamodel"]
        MQ["Artemis MQ Transactional Publisher"]
        PRX["Proxy Adapter (Local / REST)"]
        AI["AI RestClient Adapter"]
    end

    subgraph MODULES["Platform Modules (21–29)"]
        M1["21 user\n22 catalog\n23 company"]
        M2["24 job-seeker\n25 post\n26 application"]
        M3["27 matching\n28 notification\n29 file"]
    end

    MAIN --> INFRA
    MAIN --> MODULES
    M1 --- DB
    M2 --- DB
    M3 --- DB
    M3 --> PRX
    M3 --> AI
    M2 --> MQ
    M1 --> SEC
```

---

## What Changed & Real Integration Wins Caught at Cutover

1. **Unified Composition Root ([`JobshopApplication.java`](../../jobshop/jobshop-app/src/main/java/com/jobshop/app/JobshopApplication.java)):**
   Assembles `@ImportCommon`, `@ImportLogger`, `@ImportJSONAdapter`, `@ImportRequestContext`, `@ImportRESTAdapter`, `@ImportProxyAdapter`, `@ImportSecurityAdapter`, `@ImportSQLDBAdapter`, `@ImportServiceContextRepository`, `@ImportArtemisMQAdapter`, `@ImportAIAdapter`, `@ImportFileProxy`, `@ImportAiMatchingAdapter`, and all 9 `@Import<Module>Repository` + `@Import<Module>Core` pairs alongside [`ServiceProxyConfig`](../../jobshop/jobshop-app/src/main/java/com/jobshop/app/config/ServiceProxyConfig.java).
2. **Caught & Fixed `/v3/api-docs` Split-Package Conflict:**
   When all 9 platform modules mounted under `springdoc-openapi-starter-webmvc-ui:2.8.6`, `/v3/api-docs` exposed a `NoSuchMethodError` on `Parameter.validationGroups()` because `lib/swagger` carried `swagger-annotations:2.2.28` alongside Springdoc's `swagger-annotations-jakarta:2.2.29`. Updating [`lib/swagger/pom.xml`](../../lib/swagger/pom.xml) to `swagger-annotations-jakarta:2.2.29` unified the classpath cleanly across all 78 reactor modules.
3. **100% JPA Metamodel `QueryBuilder` & Clean `JPARepository` Standardization:**
   All 39+ `AbstractQueryBuilderV2` implementations now use compile-time Hibernate Static Metamodel `path(Entity_.FIELD)` expressions with zero fragile `"item.*"` strings, and redundant derived Spring Data methods (`findBy*`, `existsBy*`, `countBy*`, `deleteBy*`) were removed so every filter/lookup routes consistently through its `*QueryBuilder`.
4. **Full End-to-End Cross-Module Verification ([`JobshopApplicationEndToEndIntegrationTest.java`](../../jobshop/jobshop-app/src/test/java/com/jobshop/app/JobshopApplicationEndToEndIntegrationTest.java)):**
   Boots the real `JobshopApplication` against [`db.changelog-master.xml`](../../jobshop/_liquibase/db.changelog-master.xml) with `spring.jpa.hibernate.ddl-auto=validate`, exercising Actuator health, OpenAPI specs, multi-tenant signup/signin, catalog seeding, company/employer provisioning, disk-backed CV upload/download (`2403`), AI hybrid recommendations, application submission with immutable CV snapshot (`2601`), ranked employer review, application acceptance, and notification counts in one live test.
5. **Legacy Monolith Retirement:**
   Removed legacy `src/main/java/com/example/JOBSHOP/JOBSHOP/**`, Thymeleaf `src/main/resources/templates/*.html`, `allTests/`, and `pom.legacy.xml` cleanly.

---

## E2E Cross-Module Flow Verified Inside `jobshop-app`

```mermaid
sequenceDiagram
    autonumber
    participant Client as Client / MockMvc
    participant Auth as user-core (21)
    participant Cat as catalog-core (22) & company-core (23)
    participant JS as job-seeker-core (24) & file-core (29)
    participant Match as matching-core (27) & post-core (25)
    participant App as application-core (26) & notification-core (28)

    Client->>Auth: GET /actuator/health & GET /v3/api-docs (200 OK)
    Client->>Auth: Signup Company Admin + Job Seeker (JWT)
    Client->>Cat: Create Skills, Qualifications, Fields, JobTemplates + CompanyField + Employer
    Client->>Match: Employer publishes Post
    Client->>JS: Job Seeker saves inventory & uploads CV (FID 2403...) -> download OK
    Client->>Match: POST /api/v1/matching/recommendations
    Client->>App: POST /api/v1/posts/{id}/applications -> snapshots CV into FID 2601...
    Client->>App: GET /ranked + download FID 2601... + PATCH /accept
    Client->>App: GET /api/v1/notifications
```

---

*Next up: **Phase 7 — React Frontend (`job_shop/`) API Migration** (`/api/v1/**` Redux Thunk cutover & Thesis E2E Flows).*
