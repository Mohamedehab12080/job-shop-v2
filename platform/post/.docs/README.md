# Post module (`25`)

Job vacancy publishing, field/skill/qualification attachments, and multi-criteria `AbstractQueryBuilderV2` / JPA Specification search (Thesis FR-03, FR-05).

- **Module Prefix:** `25` | **Target Table Prefix:** `pst_`
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/Post/`

## Contents

- [APIs](api/README.md): Post CRUD, search, and company/employer feeds.
- [Database](database/post-sql-structure.md): Current & target SQL tables and [entities](database/post-entity.md).
- [Domains & Errors](domain/README.md): `POST` (`2501`), `POST_SEARCH` (`2502`), `POST_PUBLISHED` (`250101`), `POST_DELETED` (`250102`).
- [Sequence Diagrams](sequence-diagram/README.md): Job posting & multi-criteria search flows (Thesis Appendix A.3–A.4).
- [Dependencies](post-dependencies.md): In-repo `lib/` and module dependencies.
- [Review](review/README.md): 6 open concerns (`2 High`, `3 Medium`, `1 Low`).
- [History](post-history.json): Scan log.
