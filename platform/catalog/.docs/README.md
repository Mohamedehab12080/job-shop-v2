# Catalog module (`22`)

Canonical IT skills, academic qualifications/degrees, technical fields, and reusable job templates (`jobModel`). Hosted by `jobshop/jobshop-app`.

- **Module Prefix:** `22` | **Target Table Prefix:** `cat_`
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/skills/`, `degrees/`, `fields/`, `courses/`

## Contents

- [APIs](api/README.md): Skills, qualifications, fields, and job-template endpoints.
- [Database](database/catalog-sql-structure.md): Current & target SQL tables and [entities](database/catalog-entity.md).
- [Domains & Errors](domain/README.md): `SKILL` (`2201`), `QUALIFICATION` (`2202`), `FIELD` (`2203`), `JOB_TEMPLATE` (`2204`).
- [Dependencies](catalog-dependencies.md): In-repo `lib/` and library dependencies.
- [Review](review/README.md): 4 open concerns (`0 High`, `2 Medium`, `2 Low`).
- [History](catalog-history.json): Scan log.
