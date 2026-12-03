# Job Seeker module (`24`)

Job Seeker profile, education, experience, verified technical skill/qualification inventory, and unified CV storage (`JobSeekerCv`) — Thesis FR-02.

- **Module Prefix:** `24` | **Target Table Prefix:** `js_` | **OpenAPI Spec:** [`_swagger/`](../_swagger/)
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/jobSeeker/` (excluding matching/Flask & apply orchestration moved to `matching` and `application`)
- **Status:** Implemented (`job-seeker-model`, `job-seeker-api`, `job-seeker-repository`, `job-seeker-core`, [`_liquibase/changes/cs-2026-12-03-{1,2}.xml`](../_liquibase/changes/cs-2026-12-03-1.xml))

## Contents

- [APIs](api/README.md): Job seeker profile, skills, qualifications, and unified CV endpoints.
- [Database](database/job-seeker-sql-structure.md): Implemented `js_` SQL schema, ERD, and [entities](database/job-seeker-entity.md).
- [Domains & Errors](domain/README.md): `JOB_SEEKER` (`2401`), `JOB_SEEKER_SKILL` (`2402`), `JOB_SEEKER_CV` (`2403`).
- [Sequence Diagrams](sequence-diagram/README.md): Profile auto-provisioning, skill/qualification upsert & ownership delete, and CV upload/delete flows.
- [Dependencies](job-seeker-dependencies.md): In-repo `lib/`, `user-api`, and `catalog-api` dependencies.
- [Review](review/README.md): 4 concerns (`01`–`04` resolved in `platform/job-seeker`; legacy controller retirement deferred to Phase 6).
- [History](job-seeker-history.json): Scan log.
