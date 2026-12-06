# LinkedIn Post — Phase 2: Contract-First APIs, Fine-Grained RBAC & Event-Driven Notifications

## Post Copy

> Shipping auth and email notifications looks simple—until an unauthenticated endpoint leaks `User` entities with password hashes, or SMTP downtime crashes your user signup HTTP request.
>
> In **Phase 2** of refactoring **Job Shop**, we built **`platform/user` (`21`, `usr_`)** and **`platform/notification` (`28`, `ntf_`)** using enterprise patterns:
>
> 1. **Contract-First OpenAPI `_swagger` Codegen:** Instead of hand-writing Spring mappings that drift from docs, every DTO, VTO, and REST Controller interface is generated cleanly from YAML specs (`mvn process-sources -Pservice-swagger-models,service-swagger-controllers`) with strict controller-to-service delegation (`*ControllerImpl implements <Generated>Controller`).
> 2. **Fine-Grained Database RBAC (`usr_role`, `usr_scope`, `usr_role_scope`):** Replaced brittle string checks and ordinal role enums with `ROLE_ADMIN > ROLE_EMPLOYER > ROLE_JOB_SEEKER` hierarchy and numeric scoped permissions (`210001`..`280001`) enforced via `@Secured`.
> 3. **Async Transactional Messaging via ActiveMQ Artemis:** Auth flows emit `USER_REGISTERED` (`210101`) and `PASSWORD_RESET_REQUESTED` (`210201`) after database commit using `MQClientService.sendTransactionalMessage`. No more blocking HTTP signup threads waiting on Gmail SMTP!
> 4. **Idempotent Event Consumption & Delivery Audit:** `AMQUserEventListener` delegates to stateless `UserEventMQHandler`, enforcing a unique `source_event_key` constraint on `ntf_notification` so redeliveries never duplicate inbox alerts, while recording every SMTP outcome (`SENT`/`SKIPPED`/`FAILED`) in `ntf_email_log`.
> 5. **Strict Ownership Enforcement:** Inbox endpoints filter by `callerUserId` from JWT and block cross-user mutations with `403 NOTIFICATION-0002`.
>
> Verified end-to-end with H2 + Liquibase (`ddl-auto=validate`) + MockMvc integration tests across both modules.
>
> #OpenAPI #Swagger #EventDrivenArchitecture #ActiveMQ #SpringSecurity #RBAC #CleanCode

---

## Presentation Diagram 1 — Contract-First OpenAPI Codegen & Module Boundary

```mermaid
flowchart LR
    YAML["platform/<mod>/_swagger/*.yaml\n(Single Source of Truth)"] --> GEN["OpenAPI Generator Plugin\n(Maven Swagger Codegen)"]
    GEN --> DTO["<mod>-model/model/generated/*\nDTOs & VTOs (Zero Manual Edits)"]
    GEN --> IFACE["<mod>-core/controller/generated/*\n@RequestMapping Interfaces"]
    IFACE -.-> IMPL["*ControllerImpl\n@Secured(SC_*) -> Service Layer"]
    SH["Shared lib/_swagger Schemas\n(ErrorVTO, TitleTO, CreationVTO)"] --> YAML
```

## Presentation Diagram 2 — Transactional Async Notification & Idempotency Flow

```mermaid
sequenceDiagram
    actor User
    participant Auth as AuthServiceImpl (user-core)
    participant DB1 as usr_user / tokens
    participant MQ as Artemis Broker (AFTER_COMMIT)
    participant Handler as UserEventMQHandler (notification-core)
    participant DB2 as ntf_notification + ntf_email_log
    participant SMTP as Externalized JavaMailSender

    User->>Auth: POST /api/v1/auth/password-reset/requests
    Auth->>DB1: Persist 1-hour JWT reset token
    Auth->>MQ: Queue PASSWORD_RESET_REQUESTED (210201)
    Auth-->>User: 202 Accepted (Immediate non-blocking response)

    MQ->>Handler: Deliver Event
    Handler->>DB2: Check source_event_key uniqueness
    Handler->>DB2: Save In-App Notification
    Handler->>SMTP: Send Reset Link (if MAIL_ENABLED=true)
    Handler->>DB2: Record SENT / SKIPPED / FAILED in ntf_email_log
```
