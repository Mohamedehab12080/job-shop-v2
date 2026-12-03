# Database conventions

Aligned with `D:\Projects\common lib\.algoora\kodra\concerns\liquibase.md` and `D:\Projects\comments\.algoora\kodra\conventions\database.md`.

## 1. Schema

Job Shop uses a single MySQL 8 database named `jobshop` (migrating from mixed case `JoBSHOP` / `jobshop` in legacy `application.properties` and `database/jobShop.sql`).

- **Database independence:** Never hard-code `catalog` or schema names in `@Table(catalog = ...)` or Liquibase `baseTableSchemaName` (addressing `common lib` Liquibase Concern #1).

## 2. Table Prefixes

Every table uses its owning library or platform module prefix in lowercase `snake_case`, avoiding SQL reserved words (`usr_user` instead of `user`, addressing `common lib` Liquibase Concern #7):

| Owner | Prefix | Tables |
|---|---|---|
| `lib/service-context` | `sc_` | `sc_domain`, `sc_event` |
| `lib/id-counter` *(optional)* | `ctr_` | `ctr_counter` |
| `platform/user` | `usr_` | `usr_user` (also mapped by `SyncedUser` in `lib/user-adapter`), `usr_scope`, `usr_role`, `usr_role_scope`, `usr_follow`, `usr_location`, `usr_verification_token`, `usr_password_reset_token` |
| `platform/catalog` | `cat_` | `cat_skill`, `cat_qualification`, `cat_field`, `cat_job_template`, `cat_job_template_skill`, `cat_job_template_qualification` |
| `platform/company` | `cmp_` | `cmp_company_admin`, `cmp_company_profile`, `cmp_company_field`, `cmp_company_field_skill`, `cmp_company_field_qualification`, `cmp_company_field_job`, `cmp_employer`, `cmp_employer_profile`, `cmp_employer_field` |
| `platform/job-seeker` | `js_` | `js_job_seeker`, `js_job_seeker_profile`, `js_job_seeker_skill`, `js_job_seeker_qualification`, `js_job_seeker_cv` |
| `platform/post` | `pst_` | `pst_post`, `pst_post_field`, `pst_post_skill`, `pst_post_qualification` |
| `platform/application` | `app_` | `app_application`, `app_application_skill`, `app_application_qualification`, `app_application_cv` |
| `platform/matching` | `mch_` | `mch_match_audit`, `mch_ai_sync_outbox` |
| `platform/notification` | `ntf_` | `ntf_notification`, `ntf_email_log` |
| `platform/file` | `fl_` | `fl_domain_config`, `fl_file`, `fl_file_version`, `fl_daily_counter` |

## 3. Structural & Column Rules (`lib/` Standards)

- **Shared columns via `lib/` embeddables:** `title_en` / `title_ar`, `description_en` / `description_ar`, `is_active` (`BOOLEAN`), `is_deleted` (`BOOLEAN`), `created_on`, `created_by_id`, `last_modified_on`, `last_modified_by_id` (`BIGINT` FK -> `usr_user.id`).
- **No MySQL `ENUM` columns:** Always use `VARCHAR(n)` + Java `@Enumerated(EnumType.STRING)` (addressing `common lib` Liquibase Concern #6).
- **Strict PK/FK type matching:** `BIGINT` (`Long`) vs `INT` (`Integer`) must match identically across referenced and referencing columns.
- **Explicit constraint names:** `pk_<table>`, `fk_<table>_<ref>`, `uk_<table>_<cols>`, `idx_<table>_<cols>` (never Hibernate auto-generated `FKtbcejcatqctectw6hhwwbsv97` names).
- **Third Normal Form (3NF):** Normalize post skills/qualifications (`pst_post_skill`, `pst_post_qualification`), and drop duplicate `user_followers` / `user_followings` join tables in favor of `usr_follow`.

## Recipe

1. Name new tables `<prefix>_<entity_snake_case>` without SQL reserved words.
2. Include `lib/sql-db-adapter` & `lib/user-adapter` embeddable columns.
3. Enforce `spring.jpa.hibernate.ddl-auto=validate` once Liquibase migrations are active.
