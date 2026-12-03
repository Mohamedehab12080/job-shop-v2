# Job Shop Platform & Library Modules — Documentation Index

Every business module under `platform/` documents its current legacy implementation, target PIMS-aligned structure, `lib/` infrastructure dependencies, API contracts, database/entity model, domains/events/errors, workflows, and code-review concerns in `<module>/.docs/`, following [`.kodra/conventions/module-docs.md`](../../.kodra/conventions/module-docs.md).

## Shared In-Repo Infrastructure (`lib/`, Prefixes `10`–`20`)

- **[`lib/.docs/README.md`](../../lib/.docs/README.md)** — In-repo shared library suite adapted from `D:\Projects\common lib` (`lib-bom`, `common`, `logger`, `json`, `session`, `rest`, `security`, `sql-db-adapter`, `user-adapter`, `service-context`, `mq`, `proxy-adapter`, `ai-adapter`, `swagger`, `unit-test`, and `_test` mocks).

## Business Modules (`platform/`, Prefixes `21`–`29`)

All 37 legacy concerns across the refactored modules have been resolved and the legacy `src/main/java/com/example/JOBSHOP/JOBSHOP/` monolith has been retired in Phase 6 (tracked in [`.kodra/plans/01-pims-architecture-refactor.md`](../../.kodra/plans/01-pims-architecture-refactor.md)).

| Prefix | Module | Legacy Sources (Retired) | Docs | Review | High | Medium | Low |
|---|---|---|---|---|---|---|---|
| `21` | `user` | `Registration/*`, `User/*`, `location/*`, `response/*`, `Validators/*` | [README](../user/.docs/README.md) | [review](../user/.docs/review/README.md) | 3 | 3 | 1 |
| `22` | `catalog` | `skills/*`, `degrees/*`, `fields/*`, `courses/*` | [README](../catalog/.docs/README.md) | [review](../catalog/.docs/review/README.md) | 0 | 2 | 2 |
| `23` | `company` | `companyAdministrator/*`, `Employer/*` | [README](../company/.docs/README.md) | [review](../company/.docs/review/README.md) | 2 | 2 | 1 |
| `24` | `job-seeker` | `jobSeeker/*` (profile, skills, qualifications, CV) | [README](../job-seeker/.docs/README.md) | [review](../job-seeker/.docs/review/README.md) | 1 | 2 | 1 |
| `25` | `post` | `Post/*` (posts, postField, search specifications) | [README](../post/.docs/README.md) | [review](../post/.docs/review/README.md) | 2 | 3 | 1 |
| `26` | `application` | `Application/*` + `/apply`, accept/reject/best-apps | [README](../application/.docs/README.md) | [review](../application/.docs/review/README.md) | 2 | 2 | 0 |
| `27` | `matching` | `jobSeekerService` matching/Flask + `postCotroller` recommendation/feed | [README](../matching/.docs/README.md) | [review](../matching/.docs/review/README.md) | 1 | 2 | 1 |
| `28` | `notification` | `Registration/event/*`, `Registration/config/mailSenderConfig` | [README](../notification/.docs/README.md) | [review](../notification/.docs/review/README.md) | 2 | 1 | 0 |
| `29` | `file` | `CVFile` / `applicationCVFile` DB BLOBs (replaced by `file_fid` + local disk versioning) | [README](../file/.docs/README.md) | — | — | — | — |
| **Total** | **9 modules** | **Executable Assembly:** [`jobshop-app`](../../jobshop/jobshop-app/.docs/overview.md) | | **37** | **13** | **17** | **7** |

## Companion Services & Frontend

- **Python ML Microservice (`ai-service`):** [ai-service/.docs/README.md](../../ai-service/.docs/README.md) — Currently embedded in `src/main/java/com/example/JOBSHOP/JOBSHOP/Employer/service/`; target standalone Flask/FastAPI service.
- **React.js SPA (`job_shop`):** [job_shop/.docs/api-migration-map.md](../../job_shop/.docs/api-migration-map.md) — Frontend Redux Thunk action to target `/api/v1/**` contract mapping.
- **Cross-Cutting Concerns:** [`.kodra/concerns/README.md`](../../.kodra/concerns/README.md) — Global security, secrets, JDK/Boot compatibility, `common lib` caveats, concurrency, and architecture findings.
