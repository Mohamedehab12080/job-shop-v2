# File Management Module (`platform/file` — Prefix `29`, `fl_`)

Centralized domain-partitioned file storage, versioning, orphan cleanup, and proxy integration module mirroring the PIMS `platform/file` architecture (`file-model`, `file-api`, `file-repository`, `file-proxy`, `file-core`).

## Architecture Overview

- **Multi-Submodule Pattern:**
  - `file-model`: Entities (`FlDomainConfig`, `FlFile`, `FlFileVersion`, `FlDailyCounter`), `FileDomains` (`2901`), `FileEvents` (`290101`–`290104`), `FileErrors` (`FILE_0001`–`0012`), `FileVariables`, `AbstractFileConfig`, `SearchFilter`s, `FileInfo`, Event Data DTOs, and OpenAPI-generated VTOs (`UploadFileVTO`, `FileVTO`).
  - `file-api`: Repositories (`selectAllByFilters`, `countAllByFilters`), internal services (`FileService`, `FileVersionService`, `FileDomainConfigService`, `DailyCounterService`, `StorageService`, `FileIdGeneratorService`), and cross-module proxy contract (`FileMgtProxyService`).
  - `file-repository`: `@ImportFileRepository` (scanning `com.jobshop.platform.file.model.entity` and `com.jobshop.lib.service.context.model.entity`), JPA repositories, `AbstractQueryBuilderV2` QueryBuilders (`FileQueryBuilder`, `FileVersionQueryBuilder`, `FileDomainConfigQueryBuilder`, `DailyCounterQueryBuilder`), and `*RepositoryImpl`s.
  - `file-proxy`: `@ImportFileProxy` supporting dual deployment modes — `@Primary` `LocalFileProxyService` (in-process direct call in the modular monolith) and `RestClientFileProxyService` (remote HTTP multipart/download proxy for extracted services).
  - `file-core`: `@ImportFileCore`, OpenAPI-generated controllers (`FileControllerImpl`, `FileVersionControllerImpl`), MapStruct `FileMapper`, hardened `StorageServiceImpl` (root path-traversal protection + idempotent delete), thread-safe rollover `DailyCounterServiceImpl`, schedulers (`FileEntityIdCleanupScheduler`, `DailyCounterResetScheduler`), and H2/Liquibase MockMvc tests.

## Cross-Module Usage (Zero DB BLOBs)

- **`platform/job-seeker` (`domainId = 2403`, folder `cvs/`):** `js_job_seeker_cv.file_fid` stores a 15-digit FID managed via `FileMgtProxyService` (`uploadFile` + `updateFileUsage` + `deleteAllByFids`).
- **`platform/application` (`domainId = 2601`, folder `applications/`):** `app_application_cv.file_fid` snapshots the seeker's CV bytes from `FileMgtProxyService.downloadFile` into an independent immutable `2601` file (`updateFileUsage` linked to `APPLICATION_CV_<id>`).
- **`platform/user` (`domainId = 2101`, `users/`) & `platform/post` (`domainId = 2501`, `posts/`):** Optional FID linking via `updateFileUsage` when profile pictures or post banners supply a generated 15/18-digit FID.

## Documentation Contents

- [API Endpoints](./api/README.md)
- [SQL Structure & ERD](./database/file-sql-structure.md)
- [Sequence Diagrams](./sequence-diagram/README.md)
- [Review Findings & Hardening](./review/README.md)
- [Module Configurations](./file-configs.md)
- [Dependencies](./file-dependencies.md)
