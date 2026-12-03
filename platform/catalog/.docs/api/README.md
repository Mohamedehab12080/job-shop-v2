# Catalog module — APIs

OpenAPI specifications live in [`platform/catalog/_swagger/`](../../_swagger/) (`catalog-skill.yaml`, `catalog-qualification.yaml`, `catalog-field.yaml`, `catalog-job-template.yaml`) and generate `SkillController`, `QualificationController`, `FieldController`, and `JobTemplateController`.

| Current Method & Path | Legacy Controller | Implemented OpenAPI Path | Auth / Scope |
|---|---|---|---|
| `GET /api/skills/findAll` | `skillsRestController` | `GET /api/v1/catalog/skills`, `POST /api/v1/catalog/skills`, `GET /api/v1/catalog/skills/{id}` | `220001` (`SC_READ_CATALOG`) / `220002` (`SC_MANAGE_CATALOG`) |
| `GET /api/qualification/findAll` | `degrees/controller` | `GET /api/v1/catalog/qualifications`, `POST /api/v1/catalog/qualifications`, `GET /api/v1/catalog/qualifications/{id}` | `220001` (`SC_READ_CATALOG`) / `220002` (`SC_MANAGE_CATALOG`) |
| `GET /api/fields/findAll`, `/findAllForCompany` | `fieldsController` | `GET /api/v1/catalog/fields` (`?availableForCompany=true`), `POST /api/v1/catalog/fields`, `GET /api/v1/catalog/fields/{id}` | `220001` (`SC_READ_CATALOG`) / `220002` (`SC_MANAGE_CATALOG`) |
| `GET/POST /api/jobModel/findAll`, `/findAllAndCheckForEachCompany` | `jobModelRestController` | `GET /api/v1/catalog/job-templates` (`?companyScope=true`), `POST /api/v1/catalog/job-templates`, `GET /api/v1/catalog/job-templates/{id}` | `220001` (`SC_READ_CATALOG`) / `220002` (`SC_MANAGE_CATALOG`) |
| `GET/POST /api/jobQual/findByJobModel/{id}` | `jobQualRestController` | `GET /api/v1/catalog/job-templates/{id}/qualifications` | `220001` (`SC_READ_CATALOG`) |
| `GET/POST /api/jobSkill/findByJobModel/{id}` | `fields/jobs/jobSkill/controller/restController` | `GET /api/v1/catalog/job-templates/{id}/skills` | `220001` (`SC_READ_CATALOG`) |
