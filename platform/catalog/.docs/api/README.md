# Catalog module — APIs

| Current Method & Path | Legacy Controller | Target OpenAPI Path | Auth / Scope |
|---|---|---|---|
| `GET /api/skills/findAll` | `skillsRestController` | `GET /api/v1/catalog/skills` | `220001` (`READ_CATALOG`) |
| `GET /api/qualification/findAll` | `degrees/controller` | `GET /api/v1/catalog/qualifications` | `220001` (`READ_CATALOG`) |
| `GET /api/fields/findAll` | `fieldsController` | `GET /api/v1/catalog/fields` | `220001` (`READ_CATALOG`) |
| `GET /api/fields/findAllForCompany` | `fieldsController` | `GET /api/v1/catalog/fields?availableForCompany=true` | `220001` (`READ_CATALOG`) |
| `GET/POST /api/jobModel/findAll` | `jobModelRestController` | `GET /api/v1/catalog/job-templates` | `220001` (`READ_CATALOG`) |
| `GET/POST /api/jobModel/findAllAndCheckForEachCompany` | `jobModelRestController` | `GET /api/v1/catalog/job-templates?companyScope=true` | `220001` (`READ_CATALOG`) |
| `GET/POST /api/jobQual/findByJobModel/{id}` | `jobQualRestController` | `GET /api/v1/catalog/job-templates/{id}/qualifications` | `220001` (`READ_CATALOG`) |
| `GET/POST /api/jobSkill/findByJobModel/{id}` | `fields/jobs/jobSkill/controller/restController` | `GET /api/v1/catalog/job-templates/{id}/skills` | `220001` (`READ_CATALOG`) |
