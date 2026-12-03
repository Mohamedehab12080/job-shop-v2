# Notification module — SQL structure

Target table prefix: `ntf_` (`ntf_notification`, `ntf_email_log`) managed via Liquibase.

```mermaid
erDiagram
    NTF_NOTIFICATION {
        bigint id PK
        bigint recipient_user_id FK
        varchar event_type
        varchar title
        varchar message
        varchar target_url
        boolean is_read
        datetime created_on
    }
```
