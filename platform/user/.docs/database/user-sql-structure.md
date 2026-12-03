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
    USR_USER ||--o{ USR_FOLLOW : "follower"
    USR_USER ||--o{ USR_FOLLOW : "following"
    USR_USER ||--o{ USR_VERIFICATION_TOKEN : "verifies"
    USR_USER ||--o{ USR_PASSWORD_RESET_TOKEN : "resets"
    USR_LOCATION {
        bigint id PK
        varchar location_value UK
    }
    USR_USER {
        bigint id PK
        varchar email UK
        varchar user_name
        varchar password_hash
        varchar role
        boolean is_enabled
    }
    USR_FOLLOW {
        bigint id PK
        bigint follower_id FK
        bigint following_id FK
    }
```
