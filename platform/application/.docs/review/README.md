# Application module — Review Concerns

| # | Status | Severity | Title | File / Resolution |
|---|---|---|---|---|
| `01` | `[Resolved in application-core]` | High | `applicationServiceImpl` stores per-request `remainedSkills` / `remainedQualifications` as mutable fields on a singleton `@Service` | [01-mutable-singleton-state.md](01-mutable-singleton-state.md) |
| `02` | `[Resolved in application-core & post-core]` | High | `/apply`, `/acceptApplication`, `/rejectApplication`, and `/deleteApplication` lack ownership verification | `getRankedPostApplications`, `acceptApplication`, `rejectApplication` invoke `postService.assertCallerOwnsPost(...)` (`403`); `withdrawApplication` verifies calling `JobSeeker` ownership (`403 APPLICATION-0004`) |
| `03` | `[Resolved in application/_liquibase & application-repository]` | Medium | No database unique constraint preventing duplicate applications per `(job_seeker_id, post_id)` | Added `uk_app_seeker_post` constraint + service guard returning `409 APPLICATION-0003` |
| `04` | `[Resolved in application-model & application-api]` | Medium | Missing explicit `ApplicationStatus` enum and multiple interface/class typos (`applicationServiceInerface`, `apllicationSkills`) | Introduced [`ApplicationStatus`](../../application-model/src/main/java/com/jobshop/platform/application/model/enums/ApplicationStatus.java) (`VARCHAR(20)`) and normalized PIMS Java/OpenAPI symbols |
