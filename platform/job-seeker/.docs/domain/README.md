# Job Seeker module — Domains & Errors

- **Module Prefix:** `24`

| ID | Enum Constant | Destination |
|---|---|---|
| `2401` | `JOB_SEEKER` | `jobshop.platform.job-seeker.job-seeker` |
| `2402` | `JOB_SEEKER_SKILL` | `jobshop.platform.job-seeker.skill` |
| `2403` | `JOB_SEEKER_CV` | `jobshop.platform.job-seeker.cv` |

## Target Error Codes
- `JOB_SEEKER-0001` (`404`): Job seeker profile not found.
- `JOB_SEEKER_SKILL-0001` (`404`): Job seeker skill or qualification entry not found.
- `JOB_SEEKER_SKILL-0002` (`403`): Caller does not own target skill/qualification record.
- `JOB_SEEKER_CV-0001` (`404`): CV file not found.
