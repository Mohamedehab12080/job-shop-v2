# Catalog module — Entities

- **Current entities:** `Skill`, `Qualification`, `Field` (`extends baseEntity<Long>`), `jobModel` (does not extend `baseEntity`), `jobSkillModel`, `jobQualificationModel`, `jobFieldSkill`, `courses`.
- **Target refactors:** Rename `jobModel` -> `JobTemplate`, `jobSkillModel` -> `JobTemplateSkill`, `jobQualificationModel` -> `JobTemplateQualification`; extend `BaseEntity` uniformly; archive or formalize unused `courses` stub.
