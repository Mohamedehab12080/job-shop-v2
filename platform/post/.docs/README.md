# Post module (`25`)

Job vacancy publishing, 3NF field/skill/qualification attachments, multi-criteria `PostQueryBuilder` (`AbstractQueryBuilderV2`) search, and post-commit `POST_PUBLISHED` (`250101`) / `POST_DELETED` (`250102`) Artemis events — Thesis FR-03 & FR-05.

- **Module Prefix:** `25` | **Target Table Prefix:** `pst_` | **OpenAPI Spec:** [`_swagger/`](../_swagger/)
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/Post/`
- **Status:** Implemented (`post-model`, `post-api`, `post-repository`, `post-core`, [`_liquibase/changes/cs-2026-12-03-{1,2}.xml`](../_liquibase/changes/cs-2026-12-03-1.xml))

## Contents

- [APIs](api/README.md): Post CRUD, search, and company/employer feeds.
- [Database](database/post-sql-structure.md): Implemented `pst_` 3NF SQL schema, ERD, and [entities](database/post-entity.md).
- [Domains & Errors](domain/README.md): `POST` (`2501`), `POST_SEARCH` (`2502`), `POST_PUBLISHED` (`250101`), `POST_DELETED` (`250102`).
- [Sequence Diagrams](sequence-diagram/README.md): Publishing with template inheritance, `AbstractQueryBuilderV2` search, and cross-tenant isolation.
- [Dependencies](post-dependencies.md): In-repo `lib/`, `company-api`, `catalog-api`, and `user-api` dependencies.
- [Review](review/README.md): `0` open High/Medium concerns (`01`–`05` resolved in `platform/post`; legacy cleanup deferred to Phase 6).
- [History](post-history.json): Scan log.
