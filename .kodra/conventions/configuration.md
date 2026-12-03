# Configuration conventions

## 1. Externalized Layout

Runtime environment settings and secrets live outside the Java code:

```
jobshop/config/<profile>/            profile = local | dev | test | prod
├── service.properties               server, JPA, Liquibase, broker, CORS, AI client URLs
├── logback-spring.xml               console + rolling file appenders (`./_logs`)
├── database.properties              JDBC URL, pool settings (credentials via env vars)
└── module/<module>.properties       `jobshop.platform.<module>.*` module settings
```

## 2. Secret Handling Rules

- **Never** hardcode DB passwords, JWT signing keys, or SMTP app passwords in `.properties`, `.yaml`, or `.java` files.
- Bind sensitive values exclusively to environment variables with safe placeholders or no defaults in production:
  - `DB_URL`, `DB_USERNAME`, `DB_PASSWORD`
  - `JWT_SECRET`
  - `MAIL_HOST`, `MAIL_PORT`, `MAIL_USERNAME`, `MAIL_PASSWORD`
  - `AI_SERVICE_BASE_URL` (e.g., `http://localhost:5000` locally, `http://ai-service:5000` in Docker)
  - `FRONTEND_BASE_URL` (e.g., `http://localhost:3000` for CORS and email links, replacing hardcoded `http://localhost:3000` strings in Java controllers/listeners)
- Every module binds its properties via `@ConfigurationProperties(prefix = <Module>Variables.MODULE_PATH)` + `@Validated`.

## 3. JPA & Hibernate Baseline

- `spring.jpa.hibernate.ddl-auto=validate` (never `update` in target environments; Liquibase owns DDL).
- `spring.jpa.open-in-view=false` (prevents lazy-loading outside service transactions and enforces proper DTO/VTO mapping).

## Recipe

1. Define typed `@ConfigurationProperties` classes in `<module>-model/config` for any configurable threshold (e.g., `jobshop.platform.application.min-match-ratio=0.50`, `jobshop.platform.matching.ai-timeout-ms=5000`).
2. Add environment variable placeholders to `jobshop/config/<profile>/` and `.env.example`.
3. Never copy secret values into `.md` documentation files.
