# Job Seeker module — Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Resolved in platform/job-seeker]` | High | Legacy `jobSeekerService.java` (1,596 lines) mixed profile CRUD, matching math, and applications — split into focused `JobSeekerProfileServiceImpl`, `JobSeekerInventoryServiceImpl`, and `JobSeekerCvServiceImpl` |
| `02` | `[Resolved in platform/job-seeker]` | Medium | Missing ownership checks on `deleteSkill`, `deleteQualification`, and CV removal — caller identity now derived from `SyncedUserAdapterService.getCurrentUserId()` with `403 JOB_SEEKER_SKILL-0002` enforcement |
| `03` | `[Resolved in platform/job-seeker]` | Medium | `jobSeekerRestController.deleteSkill` returned `"Deleted Successfully"` with `state=false` on failure (`line 163`), and frontend called `/api/jobSeekers/findProfile` — replaced by REST `403`/`404` `ErrorVTO` + `/api/v1/job-seekers/me` |
| `04` | `[Resolved in platform/job-seeker]` | Low | Duplicate CV entities (`CVFile` and `jobSeekerCVFile`) unified into `JobSeekerCv` (`js_job_seeker_cv`); legacy MVC controller awaits Phase 6 retirement |
