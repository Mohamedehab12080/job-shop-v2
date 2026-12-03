# Matching module — Sequence Diagrams

## 1. Deterministic Matched Job Feed (`GET /api/v1/matching/feed` — Thesis Eq. 3.1)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker (JWT)
    participant Ctrl as MatchingControllerImpl
    participant Svc as MatchingServiceImpl
    participant Prof as JobSeekerProfileService
    participant Inv as JobSeekerInventoryService
    participant Post as PostService

    Seeker->>Ctrl: GET /api/v1/matching/feed?page=0&size=20
    Ctrl->>Svc: getMatchedFeed(0, 20)
    Svc->>Prof: getOrCreateCurrentJobSeeker()
    Svc->>Inv: getSkillsAndQualifications(seekerId)
    Svc->>Post: searchPosts(page=0, size=200)
    Svc->>Svc: Deduplicate & compute R(u,p) = |M_s ∪ M_q| / (|S_p| + |Q_p|)
    Svc->>Svc: Sort DESC by matchRatio, matchedCount, postId & paginate
    Ctrl-->>Seeker: 200 MatchingFeedPageVTO
```

## 2. Hybrid AI Recommendation & Deterministic Fallback (`POST /api/v1/matching/recommendations`)

```mermaid
sequenceDiagram
    actor Seeker as Job Seeker (JWT)
    participant Ctrl as MatchingControllerImpl
    participant Svc as MatchingServiceImpl
    participant AI as AiMatchingClientImpl
    participant FastAPI as ai-service (FastAPI)
    participant Post as PostService

    Seeker->>Ctrl: POST /api/v1/matching/recommendations {skills, topK, threshold}
    Ctrl->>Svc: recommendBySkills(req)
    Svc->>AI: recommend(skills, topK, threshold)
    AI->>FastAPI: POST /v1/recommendations (connect/read timeoutMs=5000)
    alt AI service online (200 OK)
        FastAPI-->>AI: recommendedPosts + recommendedCareers + rfPredictedTitles
        AI-->>Svc: AiRecommendationDTO (fallbackUsed=false)
        Svc->>Post: getPostsByIds(livePostIds) & evaluateMatch(...)
        Ctrl-->>Seeker: 200 MatchingRecommendationVTO (fallbackUsed=false)
    else AI timeout / 5xx error
        AI-->>Svc: AiRecommendationDTO (fallbackUsed=true)
        Svc->>Post: searchPosts(...) & deterministic fallback scoring
        Ctrl-->>Seeker: 200 MatchingRecommendationVTO (fallbackUsed=true, DETERMINISTIC_FALLBACK)
    end
```

## 3. Event-Driven Live Corpus Sync (`POST_PUBLISHED` / `POST_DELETED`)

```mermaid
sequenceDiagram
    participant PostSvc as PostServiceImpl
    participant Broker as ActiveMQ Artemis (jobshop.platform.post.post)
    participant Listener as AMQPostEventListener
    participant Handler as PostEventMQHandler
    participant Outbox as mch_ai_sync_outbox
    participant AI as AiMatchingClientImpl (FastAPI /corpus/posts)

    PostSvc->>Broker: POST_PUBLISHED (250101) / POST_DELETED (250102)
    Broker-->>Listener: @JmsListener(destination = PostDomains.POST_DESTINATION)
    Listener->>Handler: handleEvent(event, payload)
    Handler->>Outbox: Insert row (sync_status=PENDING)
    Handler->>AI: POST /corpus/posts or DELETE /corpus/posts/{postId}
    alt Sync succeeded
        Handler->>Outbox: Update sync_status=SYNCED, synced_on=now
    else Sync failed
        Handler->>Outbox: Update sync_status=FAILED, attempts++, last_error
    end
```
