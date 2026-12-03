# Application module — SQL structure & Entities

- **Current tables (`database/jobShop.sql`):** `application`, `application_skill`, `application_qualification` (+ `applicationcvfile` in code).
- **Target table prefix:** `app_` (`app_application`, `app_application_skill`, `app_application_qualification`, `app_application_cv`).
- **Target refactors:** Add explicit `status` enum column (`PENDING`, `ACCEPTED`, `REJECTED`) instead of overloading `baseEntity.statusCode`; add unique constraint `uq_app_seeker_post (job_seeker_id, post_id)`; fix typos `apllicationSkills` -> `applicationSkills`, `applicaitonQualificationServiceImpl`, `applicationServiceInerface`.

```mermaid
erDiagram
    APP_APPLICATION ||--o{ APP_APPLICATION_SKILL : "snapshots"
    APP_APPLICATION ||--o{ APP_APPLICATION_QUALIFICATION : "snapshots"
    APP_APPLICATION ||--o| APP_APPLICATION_CV : "attaches"
```
