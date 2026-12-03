# Cross-Cutting Concerns Index

Architectural, security, concurrency, JDK/Boot compatibility, and library integration concerns identified and resolved across the Job Shop backend modernization (Phases 0–6). Module-specific concerns live in each module's `platform/<module>/.docs/review/` folder.

| ID | Status | Severity | Title | Resolution Details |
|---|---|---|---|---|
| `G-01` | `[Resolved]` | High | Hardcoded JWT signing secret, Gmail SMTP app password, and DB credentials in legacy source | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#1-resolved-hardcoded-secrets-in-source-control) |
| `G-02` | `[Resolved]` | High | Legacy JWT issuance omitted authorities while validator parsed `"null"` authority | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#2-resolved-broken-jwt-authorities-and-unguarded-bearer-parsing) |
| `G-03` | `[Resolved]` | High | Missing resource-ownership checks on post, application, company, and job-seeker mutations | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#3-resolved-missing-ownership-and-tenant-isolation-checks) |
| `G-04` | `[Resolved]` | High | Mutable instance fields in singleton `@Service` (`applicationServiceImpl`) | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#4-resolved-mutable-state-in-singleton-service-beans) |
| `G-05` | `[Resolved]` | High | Python ML scripts, CSVs, and `.joblib` binaries embedded inside Java source tree | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#5-resolved-python-ml-artifacts-embedded-inside-java-source-tree) |
| `G-06` | `[Resolved]` | Medium | Hibernate `ddl-auto=update` without versioned migrations and mixed MVC/REST controllers | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#6-resolved-ddl-auto-update-and-mixed-thymeleaf-rest-controllers) |
| `G-07` | `[Resolved]` | Medium | Synchronous blocking SMTP mail and Flask `RestTemplate` calls inside HTTP request threads | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#7-resolved-synchronous-blocking-mail-and-ml-calls-in-request-threads) |
| `G-08` | `[Resolved]` | High | Toolchain alignment on Java 17 + Spring Boot 3.4.5 + Jackson 2 + Springdoc compatibility | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#8-resolved-java-17--spring-boot-345--springdoc-toolchain-alignment) |
| `G-09` | `[Resolved]` | Medium | Liquibase portability (`usr_user`, no hardcoded catalogs) and unbounded `PaginationInfo.noPagination()` | [global-architecture-and-security-concerns.md](global-architecture-and-security-concerns.md#9-resolved-liquibase-portability-and-pagination-safeguards) |
