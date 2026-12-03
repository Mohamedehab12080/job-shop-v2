# Catalog module — Review Concerns

| # | Status | Severity | Title |
|---|---|---|---|
| `01` | `[Resolved]` | Medium | `@RequestMapping` without explicit `GET` method on `jobModelRestController`, `jobQualRestController`, and `restController` — replaced by explicit OpenAPI `GET`/`POST` contracts under `/api/v1/catalog/**` |
| `02` | `[Resolved]` | Medium | `jobModel`, `jobSkillModel`, and `jobQualificationModel` do not extend `baseEntity` and lack audit columns / Liquibase DDL — implemented via `cat_job_template`, `cat_job_template_skill`, `cat_job_template_qualification` with `CreationAudit`/`ModificationAudit` in `_liquibase/changes/cs-2026-12-03-1.xml` |
| `03` | `[Resolved]` | Low | Generic controller names (`degrees/controller.java`, `fields/jobs/jobSkill/controller/restController.java`) and lowercase class names — replaced by `SkillControllerImpl`, `QualificationControllerImpl`, `FieldControllerImpl`, and `JobTemplateControllerImpl` |
| `04` | `[Pending]` | Low | Unused `courses/courses.java` entity stub (awaiting Phase 6 legacy package retirement) |
