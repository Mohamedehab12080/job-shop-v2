# Matching module — Sequence Diagrams

## On-Demand AI "Recommend Me" Flow (Thesis Figure 3.4 & 3.9)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker
    participant Ctrl as MatchingControllerImpl
    participant Svc as MatchingServiceImpl
    participant Adapter as AiMatchingAdapter
    participant AI as ai-service (Flask/FastAPI)
    participant PostApi as PostService

    Seeker->>Ctrl: POST /api/v1/matching/recommendations (skills[])
    Ctrl->>Svc: recommend(seekerId, skills)
    Svc->>Adapter: matchSkills(skills)
    Adapter->>AI: POST /match-skills (JSON)
    AI-->>Adapter: [{rowType: "Train", jobTitle, skills}, {rowType: "Site", postId}]
    Adapter-->>Svc: AiMatchResponse
    Svc->>PostApi: findByIds(livePostIds)
    PostApi-->>Svc: List<Post>
    Svc->>Svc: compute R(u,p), matched/remained skills, sort & deduplicate
    Ctrl-->>Seeker: 200 OK (recommendedPosts + recommendedCareerTitles)
```
