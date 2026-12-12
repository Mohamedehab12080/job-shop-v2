# Architecture Upgrade: Metamodel Query Builders Across All Repositories & Domain File Management Replacing DB BLOBs

Two foundational infrastructure upgrades standardizing repository queries across all 9 Job Shop modules while eliminating relational database `BLOB` storage for uploaded user documents.

---

## Architecture Diagrams

### 1. Standardized SearchFilter & AbstractQueryBuilderV2 Pattern Across 9 Platform Modules

```mermaid
flowchart LR
    Service["Platform Service (*ServiceImpl)"] -->|1. Build typed SearchFilter| Repo["Repository API (*Repository)"]
    Repo --> Impl["Repository Implementation (*RepositoryImpl)"]
    Impl -->|selectAllByFilters / countAllByFilters| QB["*QueryBuilder extends AbstractQueryBuilderV2"]
    QB -->|"evaluateWhereConditions() + constructOrderStatement()"| JPA["EntityManager HQL + PaginationInfo + SortingInfo"]
```

### 2. Zero-BLOB File Lifecycle (`platform/file` + `FileMgtProxyService`)

```mermaid
flowchart TD
    Client["Job Seeker / Employer"] -->|"Upload bytes or pre-uploaded FID"| DomainSvc["JobSeekerCvService / ApplicationService / PostService"]
    DomainSvc -->|"FileMgtProxyService (Local @Primary or RestClient)"| FileSvc["platform/file FileServiceImpl"]
    FileSvc -->|"Validate Domain Rules (fl_domain_config)"| Gen["FileIdGeneratorService (domainId + yyMMdd + DailyCounter + version)"]
    Gen -->|"15/18-digit FID"| Storage["StorageServiceImpl (Root Normalized Disk Folder)"]
    DomainSvc -->|"Store 15-digit file_fid (No DB BLOB)"| DB[("js_job_seeker_cv / app_application_cv")]
    DomainSvc -->|"updateFileUsage(domainId, entityId, [fid])"| FileDB[("fl_file / fl_file_version")]
```

---

## LinkedIn Post Draft

Why we replaced every raw database `BLOB` and ad-hoc repository query in **Job Shop** with type-safe **`AbstractQueryBuilderV2`** queries and a dedicated **`platform/file`** storage module:

1. **Universal `SearchFilter` + `QueryBuilder` Layer (All 9 Modules, 31 Repositories)**
   Instead of leaking bespoke Spring Data query methods or manual JPQL strings across repositories, every entity across `user`, `catalog`, `company`, `job-seeker`, `post`, `matching`, `application`, `notification`, and `file` now pairs a typed `*SearchFilter` in `*-model` with an `AbstractQueryBuilderV2` implementation in `*-repository/query` supporting unified pagination, localization-aware sorting, and creation/activation/soft-deletion filters.

2. **Dedicated `platform/file` (`29`, `fl_`) & `FileMgtProxyService`**
   Previously, `js_job_seeker_cv` and `app_application_cv` persisted PDFs as `BLOB` columns inside transactional tables. We implemented `platform/file` (`file-model`, `file-api`, `file-repository`, `file-proxy`, `file-core`, `_swagger`, `_liquibase`) with:
   - Domain-isolated quotas and extension allowlists (`fl_domain_config` for domains `2101`, `2301`, `2403`, `2501`, `2601`, `2901`),
   - Deterministic 15/18-digit FIDs generated from daily rollover counters (`fl_daily_counter`),
   - Dual-mode `FileMgtProxyService` (`LocalFileProxyService` in-process and `RestClientFileProxyService` over HTTP),
   - Security hardening: `@Secured` download endpoints (`SC_DOWNLOAD_FILE`), filename sanitization against header injection, canonical path traversal checks, and orphan cleanup scheduling.

3. **Zero-BLOB Cross-Module Integration**
   Liquibase `cs-2026-12-03-3.xml` migrations drop `file_data` `BLOB` columns and replace them with indexed `file_fid VARCHAR(30)` references, while submitted applications snapshot CV binaries into an isolated application file domain (`2601`) via `FileMgtProxyService`.

#Java #SpringBoot #ModularMonolith #CleanArchitecture #OpenAPI #Liquibase #SoftwareEngineering
