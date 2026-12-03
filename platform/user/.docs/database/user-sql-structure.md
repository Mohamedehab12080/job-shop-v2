# User module — SQL structure

- **Current tables (`database/jobShop.sql`):** `user`, `follow`, `user_followers`, `user_followings`, `location`, `verification_token`, `password_reset_token`
- **Target table prefix:** `usr_` (`usr_user`, `usr_follow`, `usr_location`, `usr_verification_token`, `usr_password_reset_token`)

## Current Tables & Relationships

- `user`: PK `id`, `user_name`, `email` (unique), `password`, `role`, `user_type`, `address`, `contacts`, `cover_image`, `picture`, `gender`, `is_enabled`, `is_login_with_google`, `req_user`, `code`, `status`, `created_date`.
- `follow`: PK `id`, FK `follower_id -> user.id`, FK `following_id -> user.id` (+ `baseEntity` audit columns).
- `user_followers` & `user_followings`: redundant Hibernate `@ManyToMany` join tables duplicating `follow`.
- `location`: PK `id`, `location_value`.
- `verification_token` & `password_reset_token`: PK `id`, `token`, `expiration_time`, FK `user_id -> user.id`.

```mermaid
erDiagram
    USR_ROLE ||--o{ USR_ROLE_SCOPE : "grants"
    USR_SCOPE ||--o{ USR_ROLE_SCOPE : "included_in"
    USR_ROLE ||--o{ USR_USER : "classifies"
    USR_USER ||--o{ USR_USER_CONTACT : "owns"
    USR_USER ||--o{ USR_FOLLOW : "follower"
    USR_USER ||--o{ USR_FOLLOW : "following"
    USR_USER ||--o{ USR_VERIFICATION_TOKEN : "verifies"
    USR_USER ||--o{ USR_PASSWORD_RESET_TOKEN : "resets"

    USR_ROLE {
        int id PK
        varchar role_name UK "ROLE_ADMIN | ROLE_EMPLOYER | ROLE_JOB_SEEKER"
        varchar title_en
        varchar title_ar
    }
    USR_SCOPE {
        int id PK "PP00NN"
        varchar title_en
        varchar title_ar
    }
    USR_ROLE_SCOPE {
        int role_id PK,FK
        int scope_id PK,FK
    }
    USR_USER {
        bigint id PK
        varchar user_name
        varchar email UK
        varchar password_hash
        varchar role "Enum STRING"
        int role_id FK
        varchar address
        varchar picture
        varchar gender
        boolean is_enabled
        boolean is_login_with_google
        varchar default_language
        boolean is_active
        boolean is_deleted
        timestamp created_on
        bigint created_by_id
    }
    USR_USER_CONTACT {
        bigint user_id FK
        varchar contact_value
    }
    USR_FOLLOW {
        bigint id PK
        bigint follower_id FK
        bigint following_id FK
        timestamp created_on
    }
    USR_LOCATION {
        bigint id PK
        varchar location_value UK
        timestamp created_on
    }
    USR_VERIFICATION_TOKEN {
        bigint id PK
        varchar token UK
        bigint user_id FK
        timestamp expires_on
        timestamp used_on
    }
    USR_PASSWORD_RESET_TOKEN {
        bigint id PK
        varchar token UK
        bigint user_id FK
        timestamp expires_on
        timestamp used_on
    }
```
