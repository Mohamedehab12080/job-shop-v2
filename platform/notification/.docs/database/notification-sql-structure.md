# Notification module — SQL structure

Target table prefix: `ntf_` (`ntf_notification`, `ntf_email_log`) managed via [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml).

```mermaid
erDiagram
    USR_USER ||--o{ NTF_NOTIFICATION : "receives"
    USR_USER ||--o{ NTF_EMAIL_LOG : "dispatched_to"

    NTF_NOTIFICATION {
        bigint id PK
        bigint recipient_user_id FK
        varchar event_type "USER_REGISTERED | PASSWORD_RESET_REQUESTED | ..."
        varchar title
        varchar message
        varchar target_url
        varchar source_event_key UK "Idempotency key"
        boolean is_read
        timestamp read_on
        timestamp created_on
    }
    NTF_EMAIL_LOG {
        bigint id PK
        bigint recipient_user_id FK
        varchar recipient_email
        varchar event_type
        varchar subject
        varchar status "SENT | SKIPPED | FAILED"
        varchar error_message
        timestamp sent_on
        timestamp created_on
    }
```
