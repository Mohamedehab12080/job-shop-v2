# Company module (`23`)

Organizational governance hierarchy: Company Administrator -> Company Profile -> Company Fields (default skills, qualifications, job templates) -> Provisioned Employers & Employer Fields (Thesis FR-08).

- **Module Prefix:** `23` | **Target Table Prefix:** `cmp_` | **OpenAPI Spec:** [`_swagger/`](../_swagger/)
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/companyAdministrator/`, `Employer/` (excluding Python ML scripts)
- **Status:** Implemented (`company-model`, `company-api`, `company-repository`, `company-core`, `_liquibase/changes/cs-2026-12-03-{1,2}.xml`)

## Contents

- [APIs](api/README.md): Company admin, company fields, and employer OpenAPI endpoints.
- [Database](database/company-sql-structure.md): Current & target SQL tables and [entities](database/company-entity.md).
- [Domains & Errors](domain/README.md): `COMPANY` (`2301`), `COMPANY_FIELD` (`2302`), `EMPLOYER` (`2303`).
- [Sequence Diagrams](sequence-diagram/README.md): Employer provisioning & field governance (Thesis Appendix A.6–A.7).
- [Dependencies](company-dependencies.md): In-repo `lib/`, `user-api`, and `catalog-api` dependencies.
- [Review](review/README.md): `0` open High concerns (`01`–`04` resolved in `platform/company`; `05` deferred to Phase 6).
- [History](company-history.json): Scan log.
