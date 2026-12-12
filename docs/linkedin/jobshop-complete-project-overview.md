# JobShop — Complete End-to-End Platform Architecture & Full-Stack Showcase

A complete engineering retrospect on architecting and delivering **JobShop**: a full-stack intelligent career matching and structured recruitment platform combining a **78-module Java 17 / Spring Boot 3.4.5 Modular Monolith**, a **Python FastAPI Hybrid AI Sidecar**, and a modernized **React 18 SPA (`job_shop_front_end`)** governed strictly by OpenAPI 3.0 contracts.

---

## System Architecture Diagram — Three Tiers in Production Alignment

```mermaid
flowchart TB
    subgraph FE["Frontend Tier — React 18 SPA (job_shop_front_end)"]
        SPA["Pages &amp; Role Portals<br/>(Admin · Company · Employer · Seeker)"]
        APILAYER["10 OpenAPI v1 Clients + Dynamic JWT Interceptor<br/>ErrorVTO Normalizer · ErrorBoundary · Domain File Validator"]
        SPA --> APILAYER
    end

    subgraph BE["Backend Tier — Spring Boot 3.4.5 Modular Monolith (jobshop-app :8089)"]
        direction TB
        PLAT["9 Platform Modules (Prefixes 21–29)<br/>21 user · 22 catalog · 23 company · 24 job-seeker · 25 post<br/>26 application · 27 matching · 28 notification · 29 file"]
        LIB["13 In-Repo Shared lib/ Modules<br/>security (JWT/@Secured) · rest · sql-db-adapter (QueryBuilderV2)<br/>mq (Artemis) · proxy-adapter · ai-adapter · logger · common"]
        DB[("Relational DB + Liquibase Master<br/>(ddl-auto=validate)")]
        DISK[("Domain-Partitioned Disk Store<br/>2101 · 2301 · 2403 · 2501 · 2601 · 2901")]

        PLAT --> LIB
        LIB --> DB
        PLAT --> DISK
    end

    subgraph AI["AI Tier — Python FastAPI ML Sidecar"]
        ML["TF-IDF (1,2)-gram + Random Forest Classifier<br/>+ Cosine Similarity Hybrid Engine<br/>Live /corpus/posts Sync · Thread-Safe RLock Swap"]
    end

    APILAYER -->|"REST /api/v1/** + Bearer JWT + Multipart"| PLAT
    PLAT -->|"Bounded RestClient + Deterministic Fallback"| ML
```

---

## End-to-End Request Lifecycle (Seeker Apply & Employer Hiring)

```mermaid
sequenceDiagram
    autonumber
    actor Seeker as Job Seeker
    participant UI as React SPA
    participant User as user / catalog / company
    participant File as file (29) Disk Storage
    participant Match as matching (27) + FastAPI AI
    participant App as application (26) + notification (28)
    actor Employer as Employer / Company Admin

    Employer->>User: Configure CompanyFields &amp; Publish 3NF Job Post
    User-->>Match: Artemis MQ (POST_PUBLISHED 250101) -> AI Corpus Outbox
    Seeker->>UI: Upload CV (.pdf/.docx) &amp; Maintain Skills Matrix
    UI->>File: POST /api/v1/files/domains/2403/upload -> FID
    Seeker->>UI: Open Post Detail &amp; Run Compatibility Pre-Check
    UI->>App: GET /api/v1/posts/{postId}/applications/eligibility
    App-->>UI: Match Ratio, Matched vs. Missing Skills (>= 50% Gate)
    Seeker->>UI: Submit Application with Selected CV
    App->>File: Copy CV Snapshot into Domain 2601 FID
    App-->>Employer: Candidate Ranked by Match Score + Snapshot CV
    Employer->>App: PATCH /api/v1/applications/{id}/accept
    App-->>UI: Artemis MQ -> Idempotent Notification + Inbox Badge
```

---

## Engineering Pillars Across the Full Stack

1. **Contract-First OpenAPI 3.0 Governance:**
   Every backend REST boundary (`platform/*/_swagger/*.yaml` + `ai-service/openapi.yaml`) drives generated Java DTOs/VTOs/Controller interfaces AND maps 1:1 to modular frontend REST clients (`src/api/*.js`), eliminating schema drift across all 9 domain modules.
2. **Modular Monolith with Explicit `@Import*` Composition:**
   13 in-repo shared libraries (`lib/*`) and 9 isolated business modules (`platform/*`) communicate cleanly through `*-api` contracts, Domain SPIs (`CompanyCatalogExclusionProvider`), and `ModuleProxyService` (`Local`/`REST`), assembled explicitly in `jobshop-app`.
3. **100% Compile-Time Query Builders & Zero-BLOB File Storage:**
   Every repository query uses Hibernate JPA static metamodel `AbstractQueryBuilderV2` subclasses with `SearchFilter` criteria, while CVs, snapshots, avatars, and post banners live in domain-partitioned disk storage (`fl_domain_config`, `fl_file`, `fl_file_version`, `fl_daily_counter`) referenced by indexed `fileFid` keys.
4. **Hybrid AI Engine with Deterministic Fallback:**
   Combines Thesis Eq. 3.1 deterministic skill coverage ratios, TF-IDF cosine similarity, and Random Forest career classification in a standalone FastAPI sidecar with transactional outbox corpus sync (`POST_PUBLISHED` / `POST_DELETED`) and automatic deterministic fallback.
5. **Event-Driven Transactional Messaging & Idempotent Inbox:**
   After-commit ActiveMQ Artemis publishing decouples user signup/reset emails and application submission/decision alerts into an idempotent notification store (`source_event_key`) powering the React notification inbox and unread counter.
6. **Modernized React 18 Role-Based Workspace (`job_shop_front_end`):**
   Separate dedicated experiences for **Platform Admins** (Catalog & AI retrain), **Company Admins** (Company profile, Fields, Templates, Employer provisioning), **Employers** (Post Composer, Ranked Applicants, CV Snapshot downloads), and **Job Seekers** (Skill Inventory, Disk CVs, Matched Feed, AI Recommendation Studio, Pre-apply Eligibility Gate).

---

## Verified Full-Stack Quality Gate

| Layer | Suite / Command | Verified Result |
|---|---|---|
| **Java Backend (78 Maven Modules)** | `mvn -o test` (`lib/*`, `platform/*`, `ai-matching-adapter`, `jobshop-app` E2E + Liquibase `ddl-auto=validate`) | **75/75** tests across **17 test modules** (`0` failures, `0` skipped) |
| **Python Hybrid AI Microservice** | `pytest -v` (`ai-service/`) | **7/7** tests passing (`0` failures) |
| **React Frontend (`job_shop_front_end`)** | `npm test -- --watchAll=false` + `npm run build` | **9/9** Jest + RTL suites (**16/16** tests passing), **`233.48 kB`** gzipped JS build (`0` warnings/errors) |
| **Combined Verified Tests** | Full-stack automated verification | **98/98 passing** |

---

## Ready-to-Post Complete Project LinkedIn Copy

> **From Legacy Monolith to Full-Stack Modular Platform: Introducing the Completed JobShop Architecture!**
>
> Excited to share the end-to-end engineering transformation of **JobShop** — an intelligent career matching and structured recruitment platform rebuilt cleanly across **Backend, Hybrid AI, and Frontend**:
>
> 🏗️ **Backend (78 Maven Modules · Java 17 · Spring Boot 3.4.5 · Liquibase):**
> Decomposed a tightly coupled monolith into **9 bounded domain modules** (`user`, `catalog`, `company`, `job-seeker`, `post`, `application`, `matching`, `notification`, `file`) backed by **13 shared libraries**, OpenAPI 3.0 contract-first codegen, JPA Metamodel `AbstractQueryBuilderV2` filtering, transactional ActiveMQ Artemis events, and domain-partitioned disk file management (`fileFid`) replacing relational `BLOB` columns.
>
> 🤖 **Hybrid AI Microservice (Python · FastAPI · scikit-learn):**
> Built a dedicated ML sidecar pairing TF-IDF `(1,2)`-gram cosine similarity, Random Forest career classification, live corpus mutation sync via outbox events, and bounded fallback resilience in Spring Boot.
>
> 🎨 **Modernized Frontend (`job_shop_front_end` · React 18 · MUI v5 · Tailwind CSS):**
> Rebuilt the SPA around 10 OpenAPI v1 API modules with dynamic JWT/language interceptors, normalized `ErrorVTO` feedback, RBAC route guards across 4 user roles (`Admin`, `Company Admin`, `Employer`, `Job Seeker`), disk-backed CV upload/snapshot downloads, a pre-apply `>= 50%` compatibility gate, an AI Career Studio, and an in-app Notification Inbox.
>
> 🧪 **Verified End-to-End Across All Tiers:**
> • **75/75** Maven unit, Liquibase schema-validation (`ddl-auto=validate`), & cross-module E2E tests
> • **7/7** FastAPI ML microservice `pytest` tests
> • **16/16** React Jest & Testing Library tests across **9 suites** + zero-warning production bundle (`233.48 kB` gzipped JS)
>
> Grateful for everything learned designing multi-module boundaries, contract governance, distributed failure fallbacks, and full-stack testing discipline.
>
> `#SoftwareEngineering #Java #SpringBoot #ReactJS #FastAPI #MachineLearning #OpenAPI #ModularMonolith #SystemDesign #GraduationProject`
