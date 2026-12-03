# Matching module (`27`)

Dual-layer job recommendation and skill-gap diagnostics engine: (1) Deterministic skill+qualification match ratio $R(u,p)$ ranking live feeds and computing matched/remaining competencies (Thesis §3.5.1), and (2) `ai-matching-adapter` (extending `lib/ai-adapter`) integrating with `ai-service` (TF-IDF, Cosine Similarity $\ge 0.60$, Random Forest career titles — Thesis §3.3–3.5, Figure 3.4).

- **Module Prefix:** `27` | **Target Table Prefix:** `mch_`
- **Legacy Sources:** Matching & Flask methods in `jobSeeker/service/jobSeekerService.java` (lines 975–1150+), `Post/controller/postCotroller.java` (`/recommendation`, `/findPostsWithProfileSkills/{id}`), `backEndResponse.java`, `pythonApiResponse.java`

## Contents

- [APIs](api/README.md): Ranked public feed & AI recommendation endpoints.
- [Database](database/matching-sql-structure.md): Implemented Liquibase tables (`mch_match_audit`, `mch_ai_sync_outbox`) & column-level ERD.
- [Domains & Errors](domain/README.md): `MATCHING` (`2701`), `AI_RECOMMENDATION` (`2702`).
- [Sequence Diagrams](sequence-diagram/README.md): Deterministic feed, Hybrid AI + fallback, and outbox corpus sync flows.
- [Dependencies](matching-dependencies.md): In-repo `lib/`, module & HTTP client dependencies.
- [Configurations](matching-configs.md): AI service base URL, timeouts, and similarity/ratio settings.
- [Review](review/README.md): All 4 concerns resolved (`1 High`, `2 Medium`, `1 Low`).
- [History](matching-history.json): Implementation log.
