# Matching module — APIs

| Current Method & Path | Legacy Controller | Target OpenAPI Path | Auth / Scope | Notes |
|---|---|---|---|---|
| `GET /api/Post/findPostsWithProfileSkills/{id}` | `postCotroller` | `GET /api/v1/matching/feed` | `270001` (`READ_MATCHED_FEED`) | Uses authenticated seeker ID; returns paginated, deduplicated `ResultSet<PostMatchListItem>` ranked by $R(u,p)$ |
| `POST /api/Post/recommendation` | `postCotroller` | `POST /api/v1/matching/recommendations` | `270002` (`REQUEST_AI_RECOMMENDATION`) | Invokes `ai-service` `/match-skills`, hydrates live posts, splits `recommendedPosts` vs `recommendedCareerTitles` |
| — (new admin/ops endpoint) | — | `POST /api/v1/matching/ai/retrain` | `270003` (`RETRAIN_AI_MODEL`) | Triggers `ai-service` `/train-model` asynchronously |
