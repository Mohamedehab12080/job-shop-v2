# Company module (`23`)

Organizational governance hierarchy: Company Administrator -> Company Profile -> Company Fields (default skills, qualifications, job templates) -> Provisioned Employers & Employer Fields (Thesis FR-08).

- **Module Prefix:** `23` | **Target Table Prefix:** `cmp_`
- **Legacy Sources:** `src/main/java/com/example/JOBSHOP/JOBSHOP/companyAdministrator/`, `Employer/` (excluding Python ML scripts)

## Contents

- [APIs](api/README.md): Company admin, company fields, and employer endpoints.
- [Database](database/company-sql-structure.md): Current & target SQL tables and [entities](database/company-entity.md).
- [Domains & Errors](domain/README.md): `COMPANY` (`2301`), `COMPANY_FIELD` (`2302`), `EMPLOYER` (`2303`).
- [Sequence Diagrams](sequence-diagram/README.md): Employer provisioning & field governance (Thesis Appendix A.6–A.7).
- [Dependencies](company-dependencies.md): In-repo `lib/` and module dependencies.
- [Review](review/README.md): 5 open concerns (`2 High`, `2 Medium`, `1 Low`).
- [History](company-history.json): Scan log.
