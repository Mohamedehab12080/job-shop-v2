# Catalog module — Domains & Errors

- **Module Prefix:** `22`

| ID | Enum Constant | Destination |
|---|---|---|
| `2201` | `SKILL` | `jobshop.platform.catalog.skill` |
| `2202` | `QUALIFICATION` | `jobshop.platform.catalog.qualification` |
| `2203` | `FIELD` | `jobshop.platform.catalog.field` |
| `2204` | `JOB_TEMPLATE` | `jobshop.platform.catalog.job-template` |

## Target Error Codes
- `SKILL-0001` (`404`): Skill not found.
- `QUALIFICATION-0001` (`404`): Qualification not found.
- `FIELD-0001` (`404`): Technical field not found.
- `FIELD-0002` (`409`): Field name already exists.
- `JOB_TEMPLATE-0001` (`404`): Job template not found.
