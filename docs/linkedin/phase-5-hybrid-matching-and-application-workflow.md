# LinkedIn Post — Phase 5: Hybrid AI Matching Engine, Outbox Corpus Sync & Stateless Application Gate

## Post Copy

> One subtle bug in high-concurrency recruitment platforms can quietly corrupt candidate trust: storing per-request eligibility results (`remainedSkills`, `remainedQualifications`) as mutable fields on a Spring singleton bean!
>
> In **Phase 5** of **Job Shop**, we shipped the two core value-delivery modules — **`platform/matching` (`27`, `mch_*`)** and **`platform/application` (`26`, `app_*`)** — bridging our Phase 1 FastAPI ML microservice, deterministic Thesis Equation 3.1 matching, and event-driven hiring notifications:
>
> 1. **Deterministic Matching Ratio Engine (Thesis Eq. 3.1):** Extracted pure case-insensitive evaluation $R(u,p) = \frac{|M_s \cup M_q|}{|S_p| + |Q_p|}$ into [`MatchingServiceImpl`](../../platform/matching/matching-core/src/main/java/com/jobshop/platform/matching/core/service/MatchingServiceImpl.java), ranking live feeds with audit persistence (`mch_match_audit`) and graceful deterministic fallback (`fallbackUsed=true`) when the AI service is unreachable or times out (`timeoutMs=5000`).
> 2. **Bounded `ai-matching-adapter` + Live Corpus Outbox:** Built Spring 6 `RestClient` integration extending `lib/ai-adapter` plus `PostEventMQHandler` listening to `POST_PUBLISHED` (`250101`) & `POST_DELETED` (`250102`) with transactional outbox tracking (`mch_ai_sync_outbox`).
> 3. **Stateless 50% Application Eligibility Gate & CV Snapshots:** Replaced mutable singleton fields with stateless local `MatchEvaluation` DTOs, rejecting below-50% candidates with `422 APPLICATION-0002` + missing skill diagnostics, enforcing `uk_app_seeker_post` (`409 APPLICATION-0003`), attaching immutable `app_application_cv` snapshots, and verifying post ownership (`403`) on ranked review and `accept` / `reject` transitions.
> 4. **End-to-End Event-Driven Notifications:** Emits `APPLICATION_SUBMITTED` (`260101`) to Employers and `APPLICATION_DECIDED` (`260102`) to Job Seekers, consumed idempotently by `ApplicationEventMQHandler` in `notification-core`.
>
> Verified end-to-end across unit tests, H2/Liquibase (`ddl-auto=validate` on `db.changelog-master.xml`), and MockMvc integration workflows (`ai-matching-adapter`, `matching-core`, `application-core`, `notification-core`, plus full cross-module regression suites).
>
> #SystemDesign #EventDrivenArchitecture #OutboxPattern #SpringBoot #MachineLearning #ModularMonolith

---

## Presentation Diagram 1 — Hybrid AI & Deterministic Matching Architecture (`matching` `27`)

```mermaid
flowchart LR
    Seeker["Job Seeker (JWT 270001 / 270002)"] --> MC["MatchingControllerImpl"]
    Admin["Admin (JWT 270003)"] --> MC
    MC --> MS["MatchingServiceImpl\n(Thesis Eq. 3.1 R(u,p))"]
    MS --> MA[("mch_match_audit")]
    MS --> PostAPI["post-api & job-seeker-api"]
    MS --> Client["AiMatchingClient (matching-api)"]
    Client --> Adapter["AiMatchingClientImpl\n(ai-matching-adapter: timeout=5000ms)"]
    Adapter -- "200 OK" --> FastAPI["Python FastAPI ai-service\n(/v1/recommendations, /train-model)"]
    Adapter -. "Timeout / 5xx -> fallbackUsed=true" .-> MS
    Broker["Artemis MQ (POST_PUBLISHED / POST_DELETED)"] --> Listener["AMQPostEventListener -> PostEventMQHandler"]
    Listener --> Outbox[("mch_ai_sync_outbox")]
    Listener --> Client
```

## Presentation Diagram 2 — Stateless 50% Eligibility Gate & Decision Event Choreography (`application` `26`)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker (260001)
    actor Employer as Owning Employer (260002)
    participant Ctrl as ApplicationControllerImpl
    participant AppSvc as ApplicationServiceImpl (Stateless)
    participant MatchSvc as MatchingServiceImpl
    participant DB as app_application (+ uk_app_seeker_post)
    participant MQ as Artemis MQ
    participant Notif as ApplicationEventMQHandler

    Seeker->>Ctrl: POST /api/v1/posts/{postId}/applications
    Ctrl->>AppSvc: submitApplication(postId, ApplyRequest)
    AppSvc->>MatchSvc: evaluateMatchForCurrentSeeker(postId, 0.50)
    alt Match < 50%
        AppSvc-->>Ctrl: 422 APPLICATION-0002 + remainedSkills/Qualifications
    else Duplicate (job_seeker_id, post_id)
        AppSvc-->>Ctrl: 409 APPLICATION-0003
    else Match >= 50%
        AppSvc->>DB: Save app_application + skills/quals + app_application_cv snapshot
        AppSvc->>MQ: Emit APPLICATION_SUBMITTED (260101)
        MQ-->>Notif: Notify Employer idempotently
        Ctrl-->>Seeker: 201 ApplicationVTO (PENDING)
    end

    Employer->>Ctrl: GET /api/v1/posts/{postId}/applications/ranked
    Ctrl-->>Employer: Applications ranked DESC by matchPercentage
    Employer->>Ctrl: PATCH /api/v1/applications/{id}/accept
    AppSvc->>MQ: Emit APPLICATION_DECIDED (260102)
    MQ-->>Notif: Notify Job Seeker idempotently
    Ctrl-->>Employer: 200 ApplicationVTO (ACCEPTED)
```
