# Job Shop Architecture — LinkedIn Posts & Presentation Diagrams

Engineering showcase posts documenting the end-to-end **Job Shop** platform across Backend, Hybrid AI Microservice, and the modernized `job_shop_front_end` React SPA, complete with presentation diagrams, ERDs, and verified metrics.

## Complete Full-Stack Showcase

| Scope | Focus | Post File |
|---|---|---|
| **Full Project** | End-to-End 78-Module Backend + FastAPI AI + React SPA Overview (`98/98` automated tests verified) | [jobshop-complete-project-overview.md](jobshop-complete-project-overview.md) |

## Backend & AI Architecture Phases

| Phase | Feature Focus | Architectural Patterns Discussed | Post File |
|---|---|---|---|
| **Phase 0** | Shared `lib/` Infrastructure, BOMs & Query Builder | Modular Monolith, BOM Governance, `@Import*`, `AbstractQueryBuilderV2`, ThreadLocal/MDC Security | [phase-0-modular-monolith-and-shared-lib.md](phase-0-modular-monolith-and-shared-lib.md) |
| **Phase 1** | Standalone Python AI Matching Microservice | Sidecar ML Service, `RLock` Atomic Model Swap, Hybrid TF-IDF + Random Forest Ranking | [phase-1-hybrid-ai-recommendation-engine.md](phase-1-hybrid-ai-recommendation-engine.md) |
| **Phase 2** | Identity, RBAC & Event-Driven Notifications | Contract-First OpenAPI `_swagger`, `RoleHierarchy`, Transactional Artemis MQ, Idempotent Consumer | [phase-2-auth-rbac-and-event-driven-notifications.md](phase-2-auth-rbac-and-event-driven-notifications.md) |
| **Phase 3** | Canonical Catalog & Multi-Tenant Companies | SPI Dependency Inversion (`CompanyCatalogExclusionProvider`), Multi-Tenant Isolation, Lazy Stream Bug Fix | [phase-3-catalog-spi-and-multi-tenant-companies.md](phase-3-catalog-spi-and-multi-tenant-companies.md) |
| **Phase 4** | Job Seeker Profiles & 3NF Job Post Publishing | God-Service Decomposition, 3NF Normalization, JPA Metamodel Search, Event-Driven Corpus Sync | [phase-4-job-seeker-cv-unification-and-3nf-posts.md](phase-4-job-seeker-cv-unification-and-3nf-posts.md) |
| **Phase 5** | Hybrid AI Matching & Stateless Application Workflow | Thesis Eq. 3.1 Ratio Engine, `RestClient` Timeout & Fallback, Outbox Sync, Stateless 50% Gate & Event Notifications | [phase-5-hybrid-matching-and-application-workflow.md](phase-5-hybrid-matching-and-application-workflow.md) |
| **Repository & Storage Upgrade** | QueryBuilders Across All Repositories & `platform/file` (`29`) | `SearchFilter` + `AbstractQueryBuilderV2`, Zero-BLOB `file_fid`, `FileMgtProxyService` (Local/REST), Versioning & Security Hardening | [query-builders-and-file-management.md](query-builders-and-file-management.md) |
| **Phase 6** | Unified `jobshop-app` Cutover & Legacy Retirement | Explicit `@Import*` Composition Root, `ServiceProxyConfig`, `swagger-annotations-jakarta` Alignment, `ddl-auto=validate`, Legacy Deletion | [phase-6-app-cutover-and-legacy-retirement.md](phase-6-app-cutover-and-legacy-retirement.md) |

## Frontend Modernization Phases (`job_shop/.docs/linkedin/`)

All frontend documentation lives inside `job_shop/`:

| Phase | Feature Focus | Architectural Patterns Discussed | Post File |
|---|---|---|---|
| **Frontend Phase 1** | Governance (`.kodra/`), Package Rename (`job_shop_front_end`) & OpenAPI v1 Core | Dynamic JWT & `401` Interceptors, `ErrorVTO` Normalizer, RBAC Helper Layer, Domain File Validator | `job_shop/.docs/linkedin/frontend-phase-1-kodra-and-foundation.md` |
| **Frontend Phase 2** | Auth Flows, Responsive App Shell, Admin Catalog & Company/Employer Portals | Role-Driven Navigation, Email Verification & Password Reset, Catalog CRUD + AI Retrain, Multi-Tenant Provisioning | `job_shop/.docs/linkedin/frontend-phase-2-auth-company-catalog.md` |
| **Frontend Phase 3** | Seeker Inventory & CVs, 3NF Posts, Hybrid AI Studio, Eligibility Gate & Inbox | Disk-Backed FID Upload/Download (`2403`/`2501`/`2601`), Pre-Apply `>=50%` Gate, Ranked Review, Notifications Inbox, `ErrorBoundary` | `job_shop/.docs/linkedin/frontend-phase-3-seeker-matching-applications.md` |
