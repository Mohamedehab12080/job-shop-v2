# Post module — Sequence Diagrams

```mermaid
sequenceDiagram
    actor Emp as Employer
    participant Ctrl as PostControllerImpl
    participant Svc as PostServiceImpl
    participant Repo as PostRepository
    participant Broker as Async Broker
    participant AI as ai-matching-adapter

    Emp->>Ctrl: POST /api/v1/posts (PostDTO)
    Ctrl->>Svc: createPost(employerId, dto)
    Svc->>Repo: verify EmployerField + save Post
    Svc->>Broker: publish POST_PUBLISHED (AFTER_COMMIT)
    Ctrl-->>Emp: 201 Created (PostVTO)
    Broker->>AI: sync live post to ai-service /corpus/posts
```
