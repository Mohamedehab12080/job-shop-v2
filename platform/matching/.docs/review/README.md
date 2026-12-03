# Matching module — Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Pending]` | High | `jobSeekerService.callFlaskAPI` instantiates `new RestTemplate()` per request with hardcoded `http://localhost:5000/match-skills` and no timeouts or fallback |
| `02` | `[Pending]` | Medium | Deterministic matching logic and `LinkedHashMap` deduplication live inside 1,596-line `jobSeekerService` instead of a pure, unit-tested `MatchingService` |
| `03` | `[Pending]` | Medium | `callFlaskAPI` catches all exceptions with `e.printStackTrace()`, returning an empty `backEndResponse` with `200 OK` when Flask is down |
| `04` | `[Pending]` | Low | `findPostsWithProfileSkills/{id}` accepts arbitrary path `id` instead of reading authenticated `userId` from JWT |
