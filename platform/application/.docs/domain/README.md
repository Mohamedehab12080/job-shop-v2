# Application module — Domains, Events & Errors

- **Module Prefix:** `26`

| ID | Constant | Type | Destination / Payload |
|---|---|---|---|
| `2601` | `APPLICATION` | Domain | `jobshop.platform.application.application` |
| `260101` | `APPLICATION_SUBMITTED` | Event | `ApplicationSubmittedEventData(applicationId, postId, employerId, jobSeekerId, matchPercentage)` |
| `260102` | `APPLICATION_DECIDED` | Event | `ApplicationDecidedEventData(applicationId, postId, jobSeekerId, decision)` |

## Target Error Codes
- `APPLICATION-0001` (`404`): Application not found.
- `APPLICATION-0002` (`422`): Match ratio below 50% eligibility threshold (includes `remainedSkills` & `remainedQualifications` details).
- `APPLICATION-0003` (`409`): Candidate has already applied to this post.
- `APPLICATION-0004` (`403`): Caller does not own this application or target job post.
