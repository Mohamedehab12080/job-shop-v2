# Post module — SQL structure & Entities

- **Legacy tables (`database/jobShop.sql`):** `post`, `post_field` (denormalized skill/qualification string columns).
- **Implemented Liquibase tables (`pst_` prefix):** [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml) (`pst_post`, `pst_post_field`, `pst_post_skill`, `pst_post_qualification`).
- **Entity refactors:** Renamed `jobRequirments` -> `job_requirements`; normalized `post_field.skills` / `qualifications` into 3NF join tables `pst_post_skill` & `pst_post_qualification`; removed `FetchType.EAGER` and `@Formula` N+1 subqueries.

```mermaid
erDiagram
    PST_POST ||--|| PST_POST_FIELD : "scoped_to"
    PST_POST ||--o{ PST_POST_SKILL : "requires"
    PST_POST ||--o{ PST_POST_QUALIFICATION : "requires"

    PST_POST {
        bigint id PK
        bigint company_admin_id FK "-> cmp_company_admin.id"
        bigint company_profile_id FK "-> cmp_company_profile.id"
        bigint employer_id FK "-> cmp_employer.id"
        varchar title
        varchar description
        varchar job_requirements
        varchar location
        varchar employment_type
        varchar experience
        varchar image_url
        varchar state "PUBLISHED | DRAFT | CLOSED"
        boolean is_active
        boolean is_deleted
        datetime created_on
        bigint created_by_id FK
    }
    PST_POST_FIELD {
        bigint id PK
        bigint post_id UK,FK
        bigint company_field_id FK "-> cmp_company_field.id"
        bigint field_id FK "-> cat_field.id"
        bigint job_template_id FK "-> cat_job_template.id"
    }
    PST_POST_SKILL {
        bigint id PK
        bigint post_id FK
        bigint skill_id FK "-> cat_skill.id"
        varchar skill_name
    }
    PST_POST_QUALIFICATION {
        bigint id PK
        bigint post_id FK
        bigint qualification_id FK "-> cat_qualification.id"
        varchar qualification_name
    }
```
