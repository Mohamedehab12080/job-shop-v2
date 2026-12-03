# Matching module — Dependencies

| Type | Artifact | Purpose |
|---|---|---|
| In-repo `lib/` | `common-{model,api}`, `logger-adapter-api`, `rest-adapter-api`, `unit-test` | `BusinessException`, `@LogClass`, REST error contracts, unit tests |
| In-repo `lib/` | `ai-adapter-{model,api,core}` (prefix `18`) | Base `AIAdapterConfig` & `@ImportAIAdapter` foundation for AI microservice integration |
| In-repo `lib/` | `mq-adapter-api`, `service-context-api` | Async listener for `POST_PUBLISHED` (`250101`) / `POST_DELETED` (`250102`) live corpus sync |
| In-repo `platform/` | `post-api`, `job-seeker-api` | Post hydration and candidate skill/qualification sets |
| Adapter | `matching/adapter/ai-matching-adapter` | Resilient `RestClient`/`WebClient` integration with `ai-service/` |
| External Service | `ai-service` ([docs](../../../ai-service/.docs/README.md)) | Python Flask/FastAPI ML microservice (`/match-skills`, `/train-model`, `/corpus/posts`) |
