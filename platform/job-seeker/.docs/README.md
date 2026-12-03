# Job Seeker module (`24`)

Job Seeker profile, education, experience, verified technical skill/qualification inventory, and CV attachment metadata (Thesis FR-02).

- **Module Prefix:** `24` | **Target Table Prefix:** `js_`
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/jobSeeker/` (excluding matching/Flask & apply orchestration moved to `matching` and `application`)

## Contents

- [APIs](api/README.md): Job seeker profile, skills, qualifications, and CV endpoints.
- [Database](database/job-seeker-sql-structure.md): Current & target SQL tables and [entities](database/job-seeker-entity.md).
- [Domains & Errors](domain/README.md): `JOB_SEEKER` (`2401`), `JOB_SEEKER_SKILL` (`2402`), `JOB_SEEKER_CV` (`2403`).
- [Dependencies](job-seeker-dependencies.md): In-repo `lib/` and module dependencies.
- [Review](review/README.md): 4 open concerns (`1 High`, `2 Medium`, `1 Low`).
- [History](job-seeker-history.json): Scan log.
