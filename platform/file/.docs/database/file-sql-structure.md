# File Management Module — SQL Structure & ERD

- **Liquibase Schema:** [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml)
- **Domain, Event & Security Seeds:** [`cs-2026-12-03-2.xml`](../../_liquibase/changes/cs-2026-12-03-2.xml)
  - `sc_domain` `2901` (`File Management`)
  - `sc_event` `290101` (`UPLOAD_FILE`), `290102` (`DOWNLOAD_FILE`), `290103` (`DELETE_FILE`), `290104` (`ORPHAN_DELETE_FILE`)
  - `usr_scope` `290001`–`290006` mapped to `ROLE_ADMIN (1)`, `ROLE_EMPLOYER (2)`, `ROLE_JOB_SEEKER (3)`
  - `fl_domain_config` rules for `2101` (`users`), `2301` (`companies`), `2403` (`cvs`), `2501` (`posts`), `2601` (`applications`), and `2901` (`general`)

```mermaid
erDiagram
    SC_DOMAIN ||--o| FL_DOMAIN_CONFIG : "configures"
    FL_DOMAIN_CONFIG ||--o{ FL_FILE : "governs"
    FL_FILE ||--o{ FL_FILE_VERSION : "tracks versions"

    SC_DOMAIN {
        int id PK
        varchar title_en
        varchar title_ar
    }
    FL_DOMAIN_CONFIG {
        int domain_id PK,FK "-> sc_domain.id"
        varchar base_folder
        varchar label
        bigint max_size
        varchar allowed_extensions
        datetime last_modified_on
        bigint last_modified_by_id
    }
    FL_FILE {
        bigint id PK
        int domain_id FK "-> fl_domain_config.domain_id"
        varchar extension "10"
        varchar fid UK "15-digit unique FID"
        varchar entity_id "linked business key (nullable until used)"
        int last_version
        varchar language "EN | AR (nullable)"
        datetime created_on
        bigint created_by_id
        datetime last_modified_on
        bigint last_modified_by_id
    }
    FL_FILE_VERSION {
        bigint id PK
        bigint file_id FK "-> fl_file.id"
        int version
        varchar fid_version "18-digit FID+version"
        bigint size
        varchar original_file_name
        varchar server_file_name
        varchar server_location
        datetime created_on
        bigint created_by_id
    }
    FL_DAILY_COUNTER {
        int id PK "1"
        int count
        datetime last_modified_on
        bigint last_modified_by_id
    }
```
