# Matching module — SQL structure & Entities

- **Implemented Liquibase tables (`mch_` prefix):** [`cs-2026-12-03-1.xml`](../../_liquibase/changes/cs-2026-12-03-1.xml) (`mch_match_audit`, `mch_ai_sync_outbox`).
- **Domain/Scope seeds:** [`cs-2026-12-03-2.xml`](../../_liquibase/changes/cs-2026-12-03-2.xml) (`sc_domain` `2701` `MATCHING` & `2702` `AI_RECOMMENDATION`, scopes `270001`–`270003`, role-scope mappings for `ROLE_JOB_SEEKER` and `ROLE_ADMIN`).

```mermaid
erDiagram
    JS_JOB_SEEKER ||--o{ MCH_MATCH_AUDIT : "evaluated_for"
    PST_POST ||--o{ MCH_MATCH_AUDIT : "evaluated_against"
    PST_POST ||--o{ MCH_AI_SYNC_OUTBOX : "queued_for_ai_sync"

    MCH_MATCH_AUDIT {
        bigint id PK
        bigint job_seeker_id FK "-> js_job_seeker.id"
        bigint post_id FK "-> pst_post.id"
        double match_ratio
        int match_percentage
        varchar matched_skills "1000"
        varchar remained_skills "1000"
        varchar matched_qualifications "1000"
        varchar remained_qualifications "1000"
        boolean eligible
        datetime created_on
        bigint created_by_id
    }
    MCH_AI_SYNC_OUTBOX {
        bigint id PK
        bigint post_id
        varchar event_type "POST_PUBLISHED | POST_DELETED"
        varchar payload_json "2000"
        varchar sync_status "PENDING | SYNCED | FAILED"
        int attempts
        varchar last_error "1000"
        datetime synced_on
        datetime created_on
    }
```
