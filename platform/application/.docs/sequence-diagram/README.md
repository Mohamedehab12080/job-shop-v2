# Application module — Sequence Diagrams

## Application Submission & >= 50% Eligibility Gate (Thesis Figure 3.8)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker
    participant Ctrl as ApplicationControllerImpl
    participant Svc as ApplicationServiceImpl
    participant Match as MatchingService
    participant Repo as ApplicationRepository
    participant Broker as Async Broker

    Seeker->>Ctrl: POST /api/v1/posts/{postId}/applications
    Ctrl->>Svc: submitApplication(seekerId, postId, dto)
    Svc->>Match: evaluateEligibility(seekerId, postId)
    Match-->>Svc: MatchResult(ratio, matchedSkills, remainedSkills)
    alt ratio >= 0.50
        Svc->>Repo: insert(Application + snapshots)
        Svc->>Broker: publish APPLICATION_SUBMITTED (AFTER_COMMIT)
        Ctrl-->>Seeker: 201 Created (ApplicationVTO + remainedSkills)
    else ratio < 0.50
        Svc-->>Ctrl: throw BusinessException(APPLICATION-0002, remainedSkills)
        Ctrl-->>Seeker: 422 Unprocessable Entity (ErrorResponse + gap report)
    end
```
