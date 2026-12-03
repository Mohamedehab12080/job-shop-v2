# Catalog module (`22`)

Canonical IT skills, academic qualifications/degrees, technical fields, and reusable job templates (`jobModel`). Hosted by `jobshop/jobshop-app`.

- **Module Prefix:** `22` | **Target Table Prefix:** `cat_` | **OpenAPI Spec:** [`_swagger/`](../_swagger/)
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/skills/`, `degrees/`, `fields/`, `courses/`
- **Status:** Implemented (`catalog-model`, `catalog-api`, `catalog-repository`, `catalog-core`, `_liquibase/changes/cs-2026-12-03-{1,2}.xml`)

## Contents

- [APIs](api/README.md): Skills, qualifications, fields, and job-template OpenAPI endpoints.
- [Database](database/catalog-sql-structure.md): Current & target SQL tables and [entities](database/catalog-entity.md).
- [Domains & Errors](domain/README.md): `SKILL` (`2201`), `QUALIFICATION` (`2202`), `FIELD` (`2203`), `JOB_TEMPLATE` (`2204`).
- [Sequence Diagrams](sequence-diagram/README.md): Field exclusion SPI & job template resolution flows.
- [Dependencies](catalog-dependencies.md): In-repo `lib/` and library dependencies.
- [Review](review/README.md): 4 concerns (`0` High, `0` open Medium — `01`–`03` resolved in `platform/catalog`, `04` deferred).
- [History](catalog-history.json): Scan log.
