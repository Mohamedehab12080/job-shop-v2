# Application module — Review Concerns

| # | Status | Severity | Title | File |
|---|---|---|---|---|
| `01` | `[Pending]` | High | `applicationServiceImpl` stores per-request `remainedSkills` / `remainedQualifications` as mutable fields on a singleton `@Service` | [01-mutable-singleton-state.md](01-mutable-singleton-state.md) |
| `02` | `[Pending]` | High | `/apply`, `/acceptApplication`, `/rejectApplication`, and `/deleteApplication` lack ownership verification | — |
| `03` | `[Pending]` | Medium | No database unique constraint preventing duplicate applications per `(job_seeker_id, post_id)` | — |
| `04` | `[Pending]` | Medium | Missing explicit `ApplicationStatus` enum and multiple interface/class typos (`applicationServiceInerface`, `apllicationSkills`) | — |
