# Job Seeker module — Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Pending]` | High | `jobSeekerService.java` (1,596 lines) is a god-service mixing profile CRUD, matching math, Flask HTTP calls, and application submission |
| `02` | `[Pending]` | Medium | `deleteSkill` / `deleteQualification` / `findAllApplications` fail to verify caller owns the target skill/qualification/seeker ID |
| `03` | `[Pending]` | Medium | `jobSeekerRestController.deleteSkill` returns `"Deleted Successfully"` (`state=false`) on failure (`line 163`), and frontend calls non-existent `/api/jobSeekers/findProfile` |
| `04` | `[Pending]` | Low | Duplicate CV entities (`CV/CVFile` and `jobSeekerCVFile/jobSeekerCVFile`) and legacy MVC `jobSeekerController` |
