# Job Seeker module — SQL structure & Entities

- **Current tables (`database/jobShop.sql`):** `job_seeker`, `job_seeker_profile`, `job_seeker_skill`, `job_seeker_qualification` (+ `cvfile` and `job_seeker_cv_file` in code).
- **Target table prefix:** `js_` (`js_job_seeker`, `js_job_seeker_profile`, `js_job_seeker_skill`, `js_job_seeker_qualification`, `js_job_seeker_cv`).
- **Entity refactors:** Merge duplicate `CV/CVFile` and `jobSeekerCVFile/jobSeekerCVFile` entities into a single `JobSeekerCv` entity; replace `@Formula` `applicationCount` on `jobSeeker` with explicit count projection.

```mermaid
erDiagram
    JS_JOB_SEEKER ||--|| JS_JOB_SEEKER_PROFILE : "has"
    JS_JOB_SEEKER ||--o{ JS_JOB_SEEKER_SKILL : "possesses"
    JS_JOB_SEEKER ||--o{ JS_JOB_SEEKER_QUALIFICATION : "holds"
    JS_JOB_SEEKER ||--o{ JS_JOB_SEEKER_CV : "uploads"
```
