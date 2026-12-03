# Catalog module — SQL structure

- **Current tables (`database/jobShop.sql`):** `skill`, `qualification`, `field` (plus Hibernate `ddl-auto=update` tables `job_model`, `job_skill_model`, `job_qualification_model`, `job_field_skill`, `courses`)
- **Target table prefix:** `cat_` (`cat_skill`, `cat_qualification`, `cat_field`, `cat_job_template`, `cat_job_template_skill`, `cat_job_template_qualification`)

```mermaid
erDiagram
    CAT_FIELD ||--o{ CAT_JOB_TEMPLATE : "contains"
    CAT_JOB_TEMPLATE ||--o{ CAT_JOB_TEMPLATE_SKILL : "requires"
    CAT_JOB_TEMPLATE ||--o{ CAT_JOB_TEMPLATE_QUALIFICATION : "requires"
    CAT_SKILL ||--o{ CAT_JOB_TEMPLATE_SKILL : "referenced_by"
    CAT_QUALIFICATION ||--o{ CAT_JOB_TEMPLATE_QUALIFICATION : "referenced_by"
```
