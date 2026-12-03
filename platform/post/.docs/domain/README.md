# Post module — Domains, Events & Errors

- **Module Prefix:** `25`

| ID | Enum / Event Constant | Type | Destination / Payload |
|---|---|---|---|
| `2501` | `POST` | Domain | `jobshop.platform.post.post` |
| `2502` | `POST_SEARCH` | Domain | `jobshop.platform.post.search` |
| `250101` | `POST_PUBLISHED` | Event | `PostPublishedEventData(postId, title, skills, qualifications, companyId)` |
| `250102` | `POST_DELETED` | Event | `PostDeletedEventData(postId)` |

```mermaid
classDiagram
    class PostPublishedEventData {
        +Long postId
        +String title
        +List~String~ skills
        +List~String~ qualifications
    }
```

## Target Error Codes
- `POST-0001` (`404`): Job post not found.
- `POST-0002` (`403`): Caller does not own this job post.
- `POST-0003` (`400`): Employer is not assigned to the selected company field.
