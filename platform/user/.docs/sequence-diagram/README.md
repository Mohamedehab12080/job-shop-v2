# User module — Sequence Diagrams

## Authentication & Password Reset Flows (Thesis Appendix A.1–A.2)

```mermaid
sequenceDiagram
    actor Client as React SPA
    participant Auth as AuthControllerImpl
    participant Svc as AuthServiceImpl
    participant Repo as UserRepository
    participant Broker as Async Broker (Artemis)
    participant Notif as NotificationListener

    Client->>Auth: POST /api/v1/auth/signin (email, password)
    Auth->>Svc: signIn(credentials)
    Svc->>Repo: findByEmail(email)
    Repo-->>Svc: User (BCrypt hash + UserRole)
    Svc->>Svc: verify password + generate JWT (sub, userId, roles, scopes)
    Svc-->>Auth: AuthResponse(jwt, userVTO)
    Auth-->>Client: 200 OK

    Client->>Auth: POST /api/v1/auth/password-reset/requests (email)
    Auth->>Svc: requestPasswordReset(email)
    Svc->>Repo: findByEmail(email)
    Svc->>Broker: publish PASSWORD_RESET_REQUESTED (after commit)
    Auth-->>Client: 202 Accepted
    Broker->>Notif: consume event & send 1h JWT link via SMTP
```
