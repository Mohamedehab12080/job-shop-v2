# Application module — SQL structure & Entities

- **Legacy tables (`database/jobShop.sql`):** `application`, `application_skills`, `application_qualifications`, plus unstructured text CV fields.
- **Implemented Liquibase tables (`app_` prefix):** [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml) (`app_application` with unique `uk_app_seeker_post(job_seeker_id, post_id)`, `app_application_skill`, `app_application_qualification`, `app_application_cv`).
- **Domain/Event/Scope seeds:** [`cs-2026-12-03-2.xml`](../../_liquibase/changes/cs-2026-12-03-2.xml) (`sc_domain` `2601`, `sc_event` `260101` `APPLICATION_SUBMITTED` & `260102` `APPLICATION_DECIDED`, scopes `260001`–`260002`, role-scope assignments).

```mermaid
erDiagram
    JS_JOB_SEEKER ||--o{ APP_APPLICATION : "submits"
    PST_POST ||--o{ APP_APPLICATION : "receives"
    APP_APPLICATION ||--o{ APP_APPLICATION_SKILL : "snapshots"
    APP_APPLICATION ||--o{ APP_APPLICATION_QUALIFICATION : "snapshots"
    APP_APPLICATION ||--o| APP_APPLICATION_CV : "attaches"

    APP_APPLICATION {
        bigint id PK
        bigint job_seeker_id UK,FK "-> js_job_seeker.id"
        bigint post_id UK,FK "-> pst_post.id"
        varchar status "PENDING | ACCEPTED | REJECTED | WITHDRAWN"
        varchar experience "255"
        double match_ratio
        int match_percentage
        varchar remained_skills_summary "1000"
        varchar remained_qualifications_summary "1000"
        bigint decided_by_user_id FK "-> usr_user.id"
        datetime decided_on
        boolean is_active
        boolean is_deleted
        datetime created_on
        bigint created_by_id FK
        datetime last_modified_on
        bigint last_modified_by_id FK
    }
    APP_APPLICATION_SKILL {
        bigint id PK
        bigint application_id FK "-> app_application.id"
        bigint skill_id
        varchar skill_name "150"
        boolean matched
    }
    APP_APPLICATION_QUALIFICATION {
        bigint id PK
        bigint application_id FK "-> app_application.id"
        bigint qualification_id
        varchar qualification_name "150"
        boolean matched
    }
    APP_APPLICATION_CV {
        bigint id PK
        bigint application_id UK,FK "-> app_application.id"
        bigint source_cv_id
        varchar file_name "255"
        varchar content_type "120"
        bigint file_size
        varchar file_fid "-> fl_file.fid (30)"
    }
```
