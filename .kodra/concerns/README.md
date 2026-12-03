# Cross-cutting concerns index

Architectural, security, concurrency, JDK/Boot compatibility, and library integration concerns identified across the legacy Job Shop codebase and `D:\Projects\common lib`. Module-specific concerns live in each module's `platform/<module>/.docs/review/` folder.

| ID | Status | Severity | Title | File |
|---|---|---|---|---|
| `G-01` | `[Pending]` | High | Hardcoded JWT signing secret, Gmail SMTP app password, and DB credentials in source | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#1-pending-hardcoded-secrets-in-source-control) |
| `G-02` | `[Pending]` | High | JWT issuance omits authorities while validator parses `"null"` authority; unguarded `substring(7)` | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#2-pending-broken-jwt-authorities-and-unguarded-bearer-parsing) |
| `G-03` | `[Pending]` | High | Missing resource-ownership checks on post, application, company, and job-seeker mutations | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#3-pending-missing-ownership-and-tenant-isolation-checks) |
| `G-04` | `[Pending]` | High | Mutable instance fields in singleton `@Service` (`applicationServiceImpl`) cause race conditions | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#4-pending-mutable-state-in-singleton-service-beans) |
| `G-05` | `[Resolved]` | High | Python ML scripts, CSVs, and `.joblib` binaries embedded inside Java `src/main/java` | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#5-resolved-python-ml-artifacts-embedded-inside-java-source-tree) |
| `G-06` | `[Pending]` | Medium | Hibernate `ddl-auto=update` without versioned migrations and mixed MVC/REST controllers | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#6-pending-ddl-auto-update-and-mixed-thymeleaf-rest-controllers) |
| `G-07` | `[Pending]` | Medium | Synchronous blocking SMTP mail and Flask `RestTemplate` calls inside HTTP request threads | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#7-pending-synchronous-blocking-mail-and-ml-calls-in-request-threads) |
| `G-08` | `[Resolved]` | High | Toolchain mismatch: `common lib` uses Java 25 / Spring Boot 4.2.0 while local JDK is 17/21/23 and Job Shop is Boot 3.2.2 | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#8-resolved-java-25--spring-boot-42-vs-local-jdk-17--boot-3x-baseline) |
| `G-09` | `[Pending]` | Medium | Hardcoded `common lib` caveats to avoid during `lib/` port (reserved `user` table, `catalog` annotations, `PaginationInfo` 25-row cap) | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#9-pending-common-lib-liquibase-and-pagination-caveats-to-resolve-during-port) |
