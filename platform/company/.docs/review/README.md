# Company module — Review Concerns

| # | Status | Severity | Title | File |
|---|---|---|---|---|
| `01` | `[Resolved]` | High | Stream `.filter(...)` without terminal operation leaves `skillsName` always empty in `findComapnyFields` | [01-empty-stream-filter-and-null-returns.md](01-empty-stream-filter-and-null-returns.md) |
| `02` | `[Resolved]` | High | Python ML scripts, CSVs, and `.joblib` artifacts stored inside `Employer/service/` | [02-python-ml-files-in-java-source.md](02-python-ml-files-in-java-source.md) |
| `03` | `[Resolved]` | Medium | Cross-company ownership enforced via `COMPANY_OWNERSHIP_DENIED` (`COMPANY-0003` `403`) in `CompanyFieldServiceImpl` and `EmployerServiceImpl` | — |
| `04` | `[Resolved]` | Medium | Consolidated duplicate field creation into `POST /api/v1/companies/me/fields` and fixed path to `GET /api/v1/company-fields/{fieldId}/jobs` via OpenAPI specs | — |
| `05` | `[Pending]` | Low | Legacy Thymeleaf `companyAdminControllers` and `employerController.uploadFile` returning `null` on exception (awaiting Phase 6 retirement) | — |
