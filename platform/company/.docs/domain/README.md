# Company module — Domains & Errors

- **Module Prefix:** `23`

| ID | Enum Constant | Destination |
|---|---|---|
| `2301` | `COMPANY` | `jobshop.platform.company.company` |
| `2302` | `COMPANY_FIELD` | `jobshop.platform.company.company-field` |
| `2303` | `EMPLOYER` | `jobshop.platform.company.employer` |

## Target Error Codes
- `COMPANY-0001` (`404`): Company administrator or profile not found.
- `COMPANY-0002` (`409`): Company name already exists.
- `COMPANY-0003` (`403`): Cross-company access denied (admin does not own target field or employer).
- `COMPANY_FIELD-0001` (`404`): Company field not found.
- `COMPANY_FIELD-0002` (`409`): Field already assigned to company.
- `EMPLOYER-0001` (`404`): Employer not found.
- `EMPLOYER-0002` (`400`): Employer not authorized to post in target company field.
