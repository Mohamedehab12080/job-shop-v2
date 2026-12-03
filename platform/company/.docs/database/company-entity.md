# Company module — Entities

- **Current entities:** `companyAdministrator extends User`, `companyProfile`, `companyField extends baseEntity<Long>`, `companyFieldSkill`, `companyFieldQualification`, `companyFieldJob`, `companyFieldJobSkill`, `Employer extends User`, `employerProfile`, `employerField`.
- **Target refactors:** Standardize PascalCase (`CompanyAdmin`, `CompanyProfile`, `CompanyField`, `Employer`, `EmployerProfile`, `EmployerField`), avoid `FetchType.EAGER` on `Employer.companyAdministrator`, and replace `@Formula` `postCount` on `Employer` with explicit repository count queries.
