# LinkedIn Post — Phase 0: Building an In-Repo Shared `lib/` & Modular Monolith Foundation

## Post Copy

> Before writing a single new business endpoint in our **Job Shop** graduation project refactoring, we stopped and asked: **Why do most Spring Boot backends turn into unmaintainable spaghetti within 6 months?**
>
> Because cross-cutting concerns—JWT auth, request tracing, audit columns, exception serialization, and dynamic search queries—get copy-pasted across every controller and service.
>
> In **Phase 0**, we built a clean **14-module internal `lib/` suite** managed by Maven BOMs (`lib-bom` + `platform-bom`) on **Java 17 + Spring Boot 3.4.5 + Liquibase**:
>
> - **Clean 4-Layer Module Boundary (`model` -> `api` -> `repository` -> `core`):** Modules only talk through `-api` contracts; internal JPA entities and repositories stay invisible across compile boundaries.
> - **Explicit `@Import*` Annotation Wiring:** Instead of risky wide `@ComponentScan` wildcards, each module exposes clean `@Import<Module>Core` / `@Import<Module>Repository` compositions.
> - **Zero-Boilerplate Querying & Auditing:** `AbstractQueryBuilderV2` generates type-safe JPQL using Hibernate Metamodel (`Post_.TITLE`, `CreationAudit_.CREATED_ON`), while `AuditEventListener` populates `created_on` / `created_by_id` automatically from `ThreadLocalRequestContext` + SLF4J `MDC`.
> - **Unified Filter-Chain Error Contract (`ErrorVTO`):** Unauthenticated requests fail cleanly at `AuthenticationRESTFilter` (`401 JWT_TOKEN-0005` + CORS), and `@LogClass` AOP automatically masks tokens with `<hidden>` in logs.
> - **Real Engineering Catch:** While hardening `lib/sql-db-adapter`, we caught and fixed a subtle `PaginationInfo.noPagination()` builder-default bug that silently capped unpaged lookups at 25 rows, plus upgraded `SortingInfo` to resolve generics across multi-level filter inheritance hierarchies.
>
> Result: Schema drift eliminated (`ddl-auto=validate` + Liquibase) and zero duplicated security/query plumbing before touching business domain modules!
>
> #SoftwareArchitecture #Java #SpringBoot #ModularMonolith #CleanArchitecture #BackendEngineering

---

## Presentation Diagram 1 — In-Repo Shared Library & Strict Layering

```mermaid
flowchart TB
    APP["jobshop-app + Liquibase Master (db.changelog-master.xml)"]
    subgraph PLATFORM["Business Modules (21..28)"]
        C["*-core\n@RestController + @Secured + @LogClass Services + MapStruct"]
        A["*-api\nPublic Service & Repository Contracts + SPIs"]
        R["*-repository\nJpaRepository + AbstractQueryBuilderV2"]
        M["*-model\nEntities, Embeddables, SearchFilters, OpenAPI DTO/VTO"]
        C --> A
        R --> A
        A --> M
    end
    subgraph LIB["Shared Infrastructure Suite (10..20)"]
        L1["lib/security (JWT + Scope Filter)"]
        L2["lib/session (ThreadLocal + MDC)"]
        L3["lib/logger (@LogClass + Token Masking)"]
        L4["lib/sql-db-adapter (Embeddables + QueryBuilderV2)"]
        L5["lib/common + lib/rest (BusinessException -> ErrorVTO)"]
        L6["lib/mq (Transactional Artemis Broker)"]
    end

    APP --> C
    APP --> R
    PLATFORM --> LIB
```

## Presentation Diagram 2 — Cross-Cutting Request Lifecycle

```mermaid
sequenceDiagram
    actor Client
    participant Filter as Security + RequestContext Filters
    participant Aspect as @LogClass AOP
    participant Service as Domain @Service
    participant DB as AuditEventListener + JPA
    participant Handler as RESTGlobalExceptionHandler

    Client->>Filter: Request + Bearer JWT
    Filter->>Filter: Validate JWT & bind USER_ID + MDC trace
    Filter->>Aspect: Route to @Secured Controller -> Service
    Aspect->>Service: Mask sensitive args -> execute @Transactional
    Service->>DB: Persist Entity (auto-fills createdBy/modifiedBy)
    alt Domain rule violated
        Service-->>Handler: throw BusinessException(Errors)
        Handler-->>Client: HTTP {400|401|403|404|409} Bilingual ErrorVTO
    else Success
        Service-->>Client: 200 / 201 OpenAPI VTO
    end
```
