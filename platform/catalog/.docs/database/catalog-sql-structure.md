# Catalog module — SQL structure

- **Current tables (`database/jobShop.sql`):** `skill`, `qualification`, `field` (plus Hibernate `ddl-auto=update` tables `job_model`, `job_skill_model`, `job_qualification_model`, `job_field_skill`, `courses`)
- **Implemented Liquibase tables (`cat_` prefix):** [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml) (`cat_skill`, `cat_qualification`, `cat_field`, `cat_job_template`, `cat_job_template_skill`, `cat_job_template_qualification`)

```mermaid
erDiagram
    CAT_FIELD ||--o{ CAT_JOB_TEMPLATE : "contains"
    CAT_JOB_TEMPLATE ||--o{ CAT_JOB_TEMPLATE_SKILL : "requires"
    CAT_JOB_TEMPLATE ||--o{ CAT_JOB_TEMPLATE_QUALIFICATION : "requires"
    CAT_SKILL ||--o{ CAT_JOB_TEMPLATE_SKILL : "referenced_by"
    CAT_QUALIFICATION ||--o{ CAT_JOB_TEMPLATE_QUALIFICATION : "referenced_by"

    CAT_SKILL {
        bigint id PK
        varchar title_en UK
        varchar title_ar
        boolean is_active
        boolean is_deleted
        datetime created_on
        bigint created_by_id FK
        datetime last_modified_on
        bigint last_modified_by_id FK
    }
    CAT_QUALIFICATION {
        bigint id PK
        varchar title_en UK
        varchar title_ar
        boolean is_active
        boolean is_deleted
        datetime created_on
        bigint created_by_id FK
        datetime last_modified_on
        bigint last_modified_by_id FK
    }
    CAT_FIELD {
        bigint id PK
        varchar title_en UK
        varchar title_ar
        varchar description_en
        varchar description_ar
        boolean is_active
        boolean is_deleted
        datetime created_on
        bigint created_by_id FK
    }
    CAT_JOB_TEMPLATE {
        bigint id PK
        bigint field_id FK
        varchar title_en UK
        varchar title_ar
        varchar description_en
        varchar description_ar
        boolean is_active
        boolean is_deleted
    }
    CAT_JOB_TEMPLATE_SKILL {
        bigint id PK
        bigint job_template_id FK
        bigint skill_id FK
        datetime created_on
    }
    CAT_JOB_TEMPLATE_QUALIFICATION {
        bigint id PK
        bigint job_template_id FK
        bigint qualification_id FK
        datetime created_on
    }
```
