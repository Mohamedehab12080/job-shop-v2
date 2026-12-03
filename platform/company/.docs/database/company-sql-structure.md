# Company module — SQL structure

- **Current tables (`database/jobShop.sql`):** `company_administrator`, `company_profile`, `company_field`, `company_field_skill`, `company_field_qualification`, `employer`, `employer_profile`, `employer_field` (+ `company_field_job`, `company_field_job_skill` from `ddl-auto=update`).
- **Implemented Liquibase tables (`cmp_` prefix):** [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml) (`cmp_company_admin`, `cmp_company_profile`, `cmp_company_field`, `cmp_company_field_skill`, `cmp_company_field_qualification`, `cmp_company_field_job`, `cmp_employer`, `cmp_employer_profile`, `cmp_employer_field`).

```mermaid
erDiagram
    CMP_COMPANY_ADMIN ||--|| CMP_COMPANY_PROFILE : "owns"
    CMP_COMPANY_ADMIN ||--o{ CMP_COMPANY_FIELD : "configures"
    CMP_COMPANY_ADMIN ||--o{ CMP_EMPLOYER : "provisions"
    CMP_COMPANY_FIELD ||--o{ CMP_COMPANY_FIELD_SKILL : "attaches"
    CMP_COMPANY_FIELD ||--o{ CMP_COMPANY_FIELD_QUALIFICATION : "attaches"
    CMP_COMPANY_FIELD ||--o{ CMP_COMPANY_FIELD_JOB : "attaches"
    CMP_EMPLOYER ||--|| CMP_EMPLOYER_PROFILE : "has"
    CMP_EMPLOYER ||--o{ CMP_EMPLOYER_FIELD : "assigned"
    CMP_COMPANY_FIELD ||--o{ CMP_EMPLOYER_FIELD : "delegated_to"

    CMP_COMPANY_ADMIN {
        bigint id PK
        bigint user_id UK,FK "-> usr_user.id"
        varchar company_name UK
        varchar description
        boolean is_active
        boolean is_deleted
        datetime created_on
    }
    CMP_COMPANY_PROFILE {
        bigint id PK
        bigint company_admin_id UK,FK
        varchar website
        varchar industry
        varchar headquarters
    }
    CMP_COMPANY_FIELD {
        bigint id PK
        bigint company_admin_id FK
        bigint field_id FK "-> cat_field.id"
        boolean is_active
        boolean is_deleted
    }
    CMP_COMPANY_FIELD_SKILL {
        bigint id PK
        bigint company_field_id FK
        bigint skill_id FK "-> cat_skill.id"
    }
    CMP_COMPANY_FIELD_QUALIFICATION {
        bigint id PK
        bigint company_field_id FK
        bigint qualification_id FK "-> cat_qualification.id"
    }
    CMP_COMPANY_FIELD_JOB {
        bigint id PK
        bigint company_field_id FK
        bigint job_template_id FK "-> cat_job_template.id"
    }
    CMP_EMPLOYER {
        bigint id PK
        bigint user_id UK,FK "-> usr_user.id"
        bigint company_admin_id FK
        boolean is_active
        boolean is_deleted
    }
    CMP_EMPLOYER_PROFILE {
        bigint id PK
        bigint employer_id UK,FK
        varchar title
        varchar department
    }
    CMP_EMPLOYER_FIELD {
        bigint id PK
        bigint employer_id FK
        bigint company_field_id FK
    }
```
