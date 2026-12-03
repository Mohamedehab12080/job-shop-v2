# `jobshop-app` — Unified Executable Composition Root

> **Module Path:** [`jobshop/jobshop-app`](../pom.xml)  
> **Entry Point:** [`JobshopApplication.java`](../src/main/java/com/jobshop/app/JobshopApplication.java)  
> **E2E Suite:** [`JobshopApplicationEndToEndIntegrationTest.java`](../src/test/java/com/jobshop/app/JobshopApplicationEndToEndIntegrationTest.java)

---

## 1. Purpose

`jobshop-app` is the single executable Spring Boot application assembling all 13 in-repo shared library suites (`lib/*`) and all 9 PIMS-aligned platform modules (`user`, `catalog`, `company`, `job-seeker`, `post`, `matching`, `application`, `notification`, `file`) via explicit `@Import*` annotations — replacing the legacy `src/main/java/com/example/JOBSHOP/JOBSHOP/` monolith (`pom.legacy.xml`, Thymeleaf templates, and `allTests/`) retired in Phase 6.

---

## 2. Explicit `@Import*` Assembly & Dependency Topology

```mermaid
flowchart TB
    APP["JobshopApplication (@SpringBootApplication, @EnableScheduling)"]

    subgraph LIB["lib/* Shared Infrastructure Annotations"]
        L1["@ImportCommon / @ImportLogger / @ImportJSONAdapter"]
        L2["@ImportRequestContext / @ImportRESTAdapter / @ImportSecurityAdapter"]
        L3["@ImportSQLDBAdapter / @ImportServiceContextRepository"]
        L4["@ImportArtemisMQAdapter / @ImportAIAdapter / @ImportProxyAdapter"]
    end

    subgraph CORE["Platform Business Modules (Prefixes 21–29)"]
        U["21 user (@ImportUser*)"]
        C["22 catalog (@ImportCatalog*)"]
        CMP["23 company (@ImportCompany*)"]
        JS["24 job-seeker (@ImportJobSeeker*)"]
        PST["25 post (@ImportPost*)"]
        APPMOD["26 application (@ImportApplication*)"]
        MCH["27 matching (@ImportMatching*, @ImportAiMatchingAdapter)"]
        NTF["28 notification (@ImportNotification*)"]
        FL["29 file (@ImportFile*, @ImportFileProxy)"]
    end

    EXT1[("MySQL 8.4 / Liquibase Master\n(ddl-auto=validate)")]
    EXT2[("ActiveMQ Artemis\n(Domain Event Topics)")]
    EXT3["FastAPI ai-service (:5000)"]
    EXT4[("File Storage Root\n(./_files)")]

    APP --> LIB
    APP --> CORE
    CORE --> EXT1
    L4 --> EXT2
    MCH --> EXT3
    FL --> EXT4
```

---

## 3. End-to-End Request & Snapshot Lifecycle Sequence

```mermaid
sequenceDiagram
    autonumber
    actor Seeker as Job Seeker (JWT)
    actor Employer as Employer (JWT)
    participant App as jobshop-app (/api/v1/*)
    participant FileMod as file-core + LocalFileProxyService
    participant AI as FastAPI ai-service
    participant MQ as Artemis MQ Topics
    participant Notif as notification-core

    Seeker->>App: POST /api/v1/job-seekers/me/cvs (Base64 PDF)
    App->>FileMod: uploadFile(domainId=2403)
    FileMod-->>App: UploadFileVTO (fid=2403YYMMDDnnnnn)
    Seeker->>App: POST /api/v1/matching/recommendations
    App->>AI: POST /v1/recommendations (bounded RestClient)
    AI-->>App: Hybrid TF-IDF + Random Forest matches
    Seeker->>App: POST /api/v1/posts/{id}/applications (cvId)
    App->>FileMod: Snapshot CV -> uploadFile(domainId=2601)
    App->>MQ: APPLICATION_SUBMITTED (260101) afterCommit
    MQ-->>Notif: AMQApplicationEventListener
    Employer->>App: GET /api/v1/posts/{id}/applications/ranked
    Employer->>App: GET /api/v1/files/{snapshotFid}/download
    Employer->>App: PATCH /api/v1/applications/{id}/accept
```

---

## 4. Schema Governance & Runtime Profiles

- **Changelog Master:** [`db.changelog-master.xml`](../../_liquibase/db.changelog-master.xml) bundled on the classpath alongside `lib/service-context/_liquibase/changes/**` and `platform/*/_liquibase/changes/**`.
- **Hibernate Validation:** Enforced via `spring.jpa.hibernate.ddl-auto=validate` in all profiles ([`local`](../../config/local/service.properties), [`dev`](../../config/dev/service.properties), [`test`](../../config/test/service.properties)).
- **Proxy Config:** [`ServiceProxyConfig.java`](../src/main/java/com/jobshop/app/config/ServiceProxyConfig.java) binds `com.jobshop.app.proxies` and `com.jobshop.app.internal-service` for [`ModuleProxyServiceImpl`](../../../lib/proxy-adapter/proxy-adapter-core/src/main/java/com/jobshop/lib/proxy/core/service/ModuleProxyServiceImpl.java).
- **OpenAPI Spec Endpoint:** [`lib/swagger/pom.xml`](../../../lib/swagger/pom.xml) aligns `swagger-annotations-jakarta` (`2.2.29`) with `springdoc-openapi-starter-webmvc-ui` (`2.8.6`) so `/v3/api-docs` and `/swagger-ui/**` serve unified API docs across every module controller.
