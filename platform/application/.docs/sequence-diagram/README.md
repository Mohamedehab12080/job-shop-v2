# Application module — Sequence Diagrams

## 1. Eligibility Preview, 50% Gate Enforcement & Submission (`APPLICATION_SUBMITTED` `260101`)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker (JWT 260001)
    participant Ctrl as ApplicationControllerImpl
    participant AppSvc as ApplicationServiceImpl
    participant MatchSvc as MatchingServiceImpl
    participant CvSvc as JobSeekerCvService
    participant Repo as ApplicationRepository
    participant MQ as Artemis MQ
    participant Notif as ApplicationEventMQHandler

    Seeker->>Ctrl: POST /api/v1/posts/{postId}/applications
    Ctrl->>AppSvc: submitApplication(postId, req)
    AppSvc->>Repo: existsActiveByJobSeekerIdAndPostId(seekerId, postId)
    alt Already applied
        Ctrl-->>Seeker: 409 CONFLICT (APPLICATION-0003)
    end
    AppSvc->>MatchSvc: evaluateMatchForCurrentSeeker(postId, 0.50)
    alt matchRatio < 0.50
        Ctrl-->>Seeker: 422 UNPROCESSABLE ENTITY (APPLICATION-0002)
    end
    AppSvc->>CvSvc: getCvValidatedForSeeker / getLatestCv
    AppSvc->>Repo: Persist app_application + skills + qualifications + app_application_cv
    AppSvc->>MQ: sendTransactionalMessage(APPLICATION_SUBMITTED 260101)
    MQ-->>Notif: createNotificationIdempotent(employerUserId, APPLICATION_SUBMITTED)
    Ctrl-->>Seeker: 201 Created ApplicationVTO
```

## 2. Ranked Post Review, Ownership Guard & Employer Decision (`APPLICATION_DECIDED` `260102`)

```mermaid
sequenceDiagram
    actor Emp as Owning Employer (260002)
    actor Other as Unauthorized Company
    participant Ctrl as ApplicationControllerImpl
    participant AppSvc as ApplicationServiceImpl
    participant PostSvc as PostServiceImpl
    participant Repo as ApplicationRepository
    participant MQ as Artemis MQ
    participant Notif as ApplicationEventMQHandler

    Other->>Ctrl: GET /api/v1/posts/{postId}/applications/ranked
    Ctrl->>AppSvc: getRankedPostApplications(postId)
    AppSvc->>PostSvc: assertCallerOwnsPost(postId)
    Ctrl-->>Other: 403 Forbidden (POST-0002)

    Emp->>Ctrl: GET /api/v1/posts/{postId}/applications/ranked
    Ctrl->>AppSvc: getRankedPostApplications(postId)
    AppSvc->>PostSvc: assertCallerOwnsPost(postId)
    AppSvc->>Repo: selectByPostIdOrderByMatchDesc(postId)
    Ctrl-->>Emp: 200 List<ApplicationVTO> (sorted DESC by matchPercentage)

    Emp->>Ctrl: PATCH /api/v1/applications/{id}/accept
    Ctrl->>AppSvc: acceptApplication(id)
    AppSvc->>PostSvc: assertCallerOwnsPost(postId)
    AppSvc->>Repo: Transition PENDING -> ACCEPTED (decidedByUserId, decidedOn)
    AppSvc->>MQ: sendTransactionalMessage(APPLICATION_DECIDED 260102)
    MQ-->>Notif: createNotificationIdempotent(jobSeekerUserId, APPLICATION_DECIDED)
    Ctrl-->>Emp: 200 ApplicationVTO (ACCEPTED)
```
