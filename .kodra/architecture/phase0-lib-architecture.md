# Phase 0 — Reactor, Shared `lib/` Infrastructure & Cross-Cutting Flows

Phase 0 establishes the PIMS-aligned modular monolith baseline on **Java 17 + Spring Boot 3.4.5 + Jackson 2 + Liquibase**, embedding `lib/` directly inside the Job Shop repository under BOM management (`lib/lib-bom`, `platform/platform-bom`).

## 1. Layered Module & `lib/` Dependency Architecture

```mermaid
flowchart LR
    subgraph App["jobshop/jobshop-app (Host & Liquibase Master)"]
        MASTER["db.changelog-master.xml"]
    end

    subgraph Platform["platform/* (21..28)"]
        PMOD["<module>-controller & core\n(@Secured, @LogClass, MapStruct)"]
        PAPI["<module>-api\n(Service & Repository Contracts)"]
        PREPO["<module>-repository\n(JPA + AbstractQueryBuilderV2)"]
        PMOD_MODEL["<module>-model\n(Entities, Filters, Errors, OpenAPI VTOs)"]
        PMOD --> PAPI --> PMOD_MODEL
        PREPO --> PAPI
    end

    subgraph Lib["lib/* (10..20)"]
        SEC["lib/security (10)\nJWT + AuthenticationRESTFilter"]
        SDB["lib/sql-db-adapter (12)\nEmbeddables + AbstractQueryBuilderV2"]
        COM["lib/common (14)\nBusinessException + Domains/Events/Errors"]
        SC["lib/service-context (19)\nsc_domain + sc_event"]
        REST["lib/rest (20)\nRESTGlobalExceptionHandler"]
        LOG["lib/logger\n@LogClass + <hidden> masking"]
        SES["lib/session\nThreadLocal + SLF4J MDC"]
        USR["lib/user-adapter\nCreationAudit / ModificationAudit"]
        MQ["lib/mq\nArtemis TX Publishing"]
    end

    Platform --> Lib
    MASTER --> Platform
    MASTER --> SC
```

## 2. Security, RequestContext, JPA Auditing & Error Handling Sequence

```mermaid
sequenceDiagram
    actor Client as Client / SPA
    participant SEC as AuthenticationRESTFilter (lib/security)
    participant CTX as ThreadLocalRequestContext + MDC (lib/session)
    participant REST as InitRequestContextRESTFilter (lib/rest)
    participant CTRL as <Tag>ControllerImpl (@Secured)
    participant AOP as InputOutputLogAspect (lib/logger)
    participant SVC as <Module>ServiceImpl
    participant JPA as AuditEventListener (lib/sql-db-adapter)
    participant ERR as RESTGlobalExceptionHandler (lib/rest)

    Client->>SEC: HTTP Request + Authorization: Bearer <jwt>
    SEC->>SEC: JWTServiceImpl validates signature & purpose=SESSION
    alt Invalid / Missing / Expired JWT on protected route
        SEC-->>Client: 401 ErrorVTO (JWT_TOKEN-0005 + CORS headers)
    else Valid JWT
        SEC->>CTX: populate USER_ID, USERNAME, ROLES_IDS, scopes
        SEC->>REST: continue filter chain (set REQUEST_LANGUAGE EN/AR)
        REST->>CTRL: invoke @Secured handler
        alt Missing required PP00NN scope
            ERR-->>Client: 403 ErrorVTO (JWT_TOKEN-0006)
        else Authorized
            CTRL->>AOP: @LogClass intercepts service (masks secrets/JWTs)
            AOP->>SVC: execute transactional business logic
            opt Write Entity Implementing CreationAudited / ModificationAudited
                SVC->>JPA: save(entity) -> fill createdBy / lastModifiedBy via SyncedUserAdapterService
            end
            alt Throws BusinessException(Errors)
                SVC-->>ERR: Error code + Errors.httpStatusCode()
                ERR-->>Client: HTTP {400|401|403|404|409} ErrorVTO (EN/AR)
            else Success
                SVC-->>CTRL: VTO / StatusVTO
                CTRL-->>Client: 200 / 201 JSON Response
            end
        end
        REST->>CTX: clear ThreadLocal & MDC at request end
    end
```

## 3. Shared Platform Infrastructure ERD (`lib/service-context` & RBAC)

```mermaid
erDiagram
    SC_DOMAIN {
        int id PK "PPDD e.g. 2101, 2501"
        varchar title_en
        varchar title_ar
        varchar event_data_class_name
    }
    SC_EVENT {
        int id PK "PPDDEE e.g. 210101, 250101"
        int domain_id FK
        varchar title_en
        varchar title_ar
    }
    USR_ROLE {
        int id PK "1=ADMIN, 2=EMPLOYER, 3=JOB_SEEKER"
        varchar role_name UK
        varchar title_en
        varchar title_ar
    }
    USR_SCOPE {
        int id PK "PP00NN e.g. 220001..280001"
        varchar title_en
        varchar title_ar
    }
    USR_ROLE_SCOPE {
        int role_id FK
        int scope_id FK
    }

    SC_DOMAIN ||--o{ SC_EVENT : "defines"
    USR_ROLE ||--o{ USR_ROLE_SCOPE : "granted"
    USR_SCOPE ||--o{ USR_ROLE_SCOPE : "assigned"
```
