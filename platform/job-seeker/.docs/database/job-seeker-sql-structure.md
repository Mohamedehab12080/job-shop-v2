# Job Seeker module — SQL structure & Entities

- **Current tables (`database/jobShop.sql`):** `job_seeker`, `job_seeker_profile`, `job_seeker_skill`, `job_seeker_qualification` (+ duplicate `cvfile` and `job_seeker_cv_file`).
- **Implemented Liquibase tables (`js_` prefix):** [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml) (`js_job_seeker`, `js_job_seeker_profile`, `js_job_seeker_skill`, `js_job_seeker_qualification`, `js_job_seeker_cv`).
- **Entity refactors:** Merged duplicate `CV/CVFile` + `jobSeekerCVFile` into single `JobSeekerCv` (`js_job_seeker_cv`); replaced `User` `JOINED` inheritance and `@Formula` `applicationCount` with composition (`user_id FK -> usr_user.id`).

```mermaid
erDiagram
    JS_JOB_SEEKER ||--|| JS_JOB_SEEKER_PROFILE : "has"
    JS_JOB_SEEKER ||--o{ JS_JOB_SEEKER_SKILL : "possesses"
    JS_JOB_SEEKER ||--o{ JS_JOB_SEEKER_QUALIFICATION : "holds"
    JS_JOB_SEEKER ||--o{ JS_JOB_SEEKER_CV : "uploads"

    JS_JOB_SEEKER {
        bigint id PK
        bigint user_id UK,FK "-> usr_user.id"
        varchar education
        varchar employment_state
        varchar experience
        varchar description
        date birth_date
        boolean is_active
        boolean is_deleted
        datetime created_on
        bigint created_by_id FK
    }
    JS_JOB_SEEKER_PROFILE {
        bigint id PK
        bigint job_seeker_id UK,FK
        varchar headline
        varchar summary
        varchar linkedin_url
        varchar github_url
        varchar portfolio_url
    }
    JS_JOB_SEEKER_SKILL {
        bigint id PK
        bigint job_seeker_id FK
        bigint skill_id FK "-> cat_skill.id"
        varchar skill_degree
        boolean is_deleted
    }
    JS_JOB_SEEKER_QUALIFICATION {
        bigint id PK
        bigint job_seeker_id FK
        bigint qualification_id FK "-> cat_qualification.id"
        varchar qualification_degree
        boolean is_deleted
    }
    JS_JOB_SEEKER_CV {
        bigint id PK
        bigint job_seeker_id FK
        varchar file_name
        varchar content_type
        bigint file_size
        varchar file_fid "-> fl_file.fid (30)"
        boolean is_active
        boolean is_deleted
    }
```
