# Post module — Review Concerns

| # | Status | Severity | Title | File |
|---|---|---|---|---|
| `01` | `[Pending]` | High | Inverted `!Role.jobSeeker` check in `findPostById` + missing ownership check on `deletePost` | [01-inverted-role-and-missing-ownership.md](01-inverted-role-and-missing-ownership.md) |
| `02` | `[Pending]` | High | `postCotroller` declares `deleteApplication`, `acceptApplication`, `rejectApplication` as `private` methods | [02-private-controller-methods-and-spec-bug.md](02-private-controller-methods-and-spec-bug.md) |
| `03` | `[Pending]` | Medium | `postSpecification` calls `LocalDateTime.parse` with `"yyyy-MM-dd"` pattern (throws `DateTimeParseException`) | [02-private-controller-methods-and-spec-bug.md](02-private-controller-methods-and-spec-bug.md) |
| `04` | `[Pending]` | Medium | `postField.skills` / `qualifications` stored as unnormalized string columns instead of 3NF join tables | — |
| `05` | `[Pending]` | Medium | `postCotroller` is overloaded with application workflow and AI recommendation orchestration | — |
| `06` | `[Pending]` | Low | Class name typo `postCotroller`, field typo `jobRequirments`, and unused `socialPost` stub | — |
