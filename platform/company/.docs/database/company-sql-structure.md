# Company module — SQL structure

- **Current tables (`database/jobShop.sql`):** `company_administrator`, `company_profile`, `company_field`, `company_field_skill`, `company_field_qualification`, `employer`, `employer_profile`, `employer_field` (+ `company_field_job`, `company_field_job_skill` from `ddl-auto=update`).
- **Target table prefix:** `cmp_` (`cmp_company_admin`, `cmp_company_profile`, `cmp_company_field`, `cmp_company_field_skill`, `cmp_company_field_qualification`, `cmp_company_field_job`, `cmp_employer`, `cmp_employer_profile`, `cmp_employer_field`).

```mermaid
erDiagram
    CMP_COMPANY_ADMIN ||--|| CMP_COMPANY_PROFILE : "owns"
    CMP_COMPANY_ADMIN ||--o{ CMP_COMPANY_FIELD : "defines"
    CMP_COMPANY_ADMIN ||--o{ CMP_EMPLOYER : "provisions"
    CMP_COMPANY_FIELD ||--o{ CMP_COMPANY_FIELD_SKILL : "defaults"
    CMP_COMPANY_FIELD ||--o{ CMP_COMPANY_FIELD_QUALIFICATION : "defaults"
    CMP_COMPANY_FIELD ||--o{ CMP_COMPANY_FIELD_JOB : "contains"
    CMP_EMPLOYER ||--|| CMP_EMPLOYER_PROFILE : "has"
    CMP_EMPLOYER ||--o{ CMP_EMPLOYER_FIELD : "assigned"
    CMP_COMPANY_FIELD ||--o{ CMP_EMPLOYER_FIELD : "delegated_via"
```
