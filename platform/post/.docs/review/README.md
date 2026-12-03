# Post module — Review Concerns

| # | Status | Severity | Title | File |
|---|---|---|---|---|
| `01` | `[Resolved in platform/post]` | High | Inverted `!Role.jobSeeker` check in `findPostById` + missing ownership check on `deletePost` | [01-inverted-role-and-missing-ownership.md](01-inverted-role-and-missing-ownership.md) |
| `02` | `[Resolved in platform/post]` | High | `postCotroller` declares `deleteApplication`, `acceptApplication`, `rejectApplication` as `private` methods | [02-private-controller-methods-and-spec-bug.md](02-private-controller-methods-and-spec-bug.md) |
| `03` | `[Resolved in platform/post]` | Medium | `postSpecification` calls `LocalDateTime.parse` with `"yyyy-MM-dd"` pattern (`DateTimeParseException`) — replaced by `LocalDate.parse` + `CreationFilter` in `PostQueryBuilder` | [02-private-controller-methods-and-spec-bug.md](02-private-controller-methods-and-spec-bug.md) |
| `04` | `[Resolved in platform/post]` | Medium | `postField.skills` / `qualifications` stored as unnormalized string columns — normalized into 3NF `pst_post_skill` and `pst_post_qualification` | — |
| `05` | `[Resolved in platform/post]` | Medium | `postCotroller` mixed post CRUD with application & AI recommendation endpoints — `PostControllerImpl` scopes strictly to post CRUD & search | — |
| `06` | `[Pending — Legacy Cleanup Phase 6]` | Low | Legacy `postCotroller` class typo, `jobRequirments` field typo, and unused `socialPost` stub remain in `src/main/java/com/example/...` until Phase 6 cutover | — |
