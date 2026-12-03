# AI Recommendation Microservice (`ai-service`)

Standalone Python 3.11 + FastAPI NLP & Hybrid Machine Learning microservice providing normalized TF-IDF `(1,2)`-gram cosine similarity retrieval, supervised Random Forest job-title classification (`predict_proba` + top-3 support), token-level skill coverage (`matchedSkills` / `missingSkills`), and hybrid re-ranking for the Job Shop platform (Thesis §3.5, §4.2.4, §5.3).

> **Location:** Standalone [`ai-service/`](..) directory (extracted from legacy `src/main/java/.../Employer/service/` in Phase 1 of [`.kodra/plans/01-modular-architecture-refactor.md`](../../.kodra/plans/01-modular-architecture-refactor.md)).

## 1. Module Structure & Architecture

```text
ai-service/
├── app.py                   # FastAPI application, lifespan warmup, REST endpoints
├── config.py                # Pydantic BaseSettings (AI_* env vars, weights, thresholds)
├── Dockerfile               # Multi-stage/slim Python 3.11 runtime + /health check
├── openapi.yaml             # Generated OpenAPI 3.x contract
├── requirements.txt         # Pinned FastAPI, scikit-learn, pandas, nltk, joblib, pytest
├── datasets/
│   ├── output.csv           # Active corpus (871 rows: 860 Train + 11 in site, 158 titles)
│   ├── output2.csv          # Historical extended corpus (1,084 rows)
│   └── jobs.csv             # External job dataset reference (7,346 rows)
├── artifacts/               # Persisted model.joblib, vectorizer.joblib, label_encoder.joblib, metrics.json
├── ml/
│   ├── preprocessing.py     # Tech-symbol & synonym preservation + NLTK/fallback tokenizer
│   ├── schemas.py           # Request/response Pydantic models (v1 & legacy compat)
│   ├── trainer.py           # Stratified split, TF-IDF + RandomForest training & metrics
│   └── matcher.py           # Thread-safe in-memory EngineState cache & Hybrid scoring
└── tests/
    ├── test_preprocessing.py
    ├── test_matcher_and_trainer.py
    └── test_api.py
```

### Key Fixes Over Legacy `modelTrainAndResponse.py`
1. **Normalized Multi-Token Skill Parsing:** Replaced naive `word.replace(r'[^a-zA-Z0-9]', '')` (which erased `C#`, `.NET`, `C++`, `Node.js`) with ordered symbol normalization (`c# -> csharp`, `.net -> dotnet`, `c++ -> cpp`, `node.js -> nodejs`, `ci/cd -> cicd`) and IT synonym expansion (`k8s -> kubernetes`, `js -> javascript`, `ts -> typescript`, `py -> python`, `postgres -> postgresql`, `mongo -> mongodb`, `springboot -> spring boot`, `ml -> machine learning`).
2. **Thread-Safe In-Memory Cache (`EngineState` + `RLock`):** Corpus `DataFrame`, normalized skill strings, precomputed sparse TF-IDF document matrix, `LabelEncoder`, and `RandomForestClassifier` are loaded/warmed once at startup and swapped atomically on `/train-model` or `/corpus/posts`.
3. **True Hybrid Ranking (Replaces Unused Classifier & Comma-Split Bug):**
   - Legacy `/match-skills` ignored `model.pkl` and split user input by comma to score tokens one at a time.
   - Now computes full-profile vectorization and ranks posts via configurable weighted hybrid score (`config.py` defaults):
     - `0.65` × TF-IDF Cosine Similarity
     - `0.20` × Normalized Token Skill Coverage ($\frac{|\text{Matched}|}{|\text{Required}|}$)
     - `0.15` × Random Forest `predict_proba` alignment for the post's `Job Title` (plus top-`5` predicted career roles).
4. **Actionable Skill Diagnostics & Explainability:** Every recommendation returns `similarityScore`, `skillCoverage`, `rfConfidence`, `hybridScore`, `matchSource`, `matchedSkills`, and `missingSkills` so job seekers see *why* a post fits and *which skills to upskill*.

## 2. Verified Model Evaluation Metrics (`artifacts/metrics.json`)

Evaluated via `ml/trainer.py` (`TfidfVectorizer(ngram_range=(1, 2), sublinear_tf=True, min_df=1, stop_words='english')` + `RandomForestClassifier(n_estimators=200, class_weight='balanced_subsample', random_state=42)` on 80/20 split of `datasets/output.csv` `Train` rows, $N = 860$, $147$ classes):

| Metric | Legacy `modelTrainAndResponse.py` (Thesis §5.3) | Enhanced `ai-service` Engine |
|---|---|---|
| Overall Accuracy | `95.00%` | `97.67%` |
| Top-3 Class Accuracy | — (not measured) | `98.84%` |
| Macro-Averaged Precision | `94.00%` | `97.74%` |
| Macro-Averaged Recall | `94.00%` | `98.50%` |
| Macro-Averaged F1-Score | `93.00%` | `97.99%` |
| Weighted-Averaged F1-Score | `94.00%` | `96.90%` |

## 3. REST API Contract ([`openapi.yaml`](../openapi.yaml))

| Method & Path | Purpose | Request / Response Notes |
|---|---|---|
| `GET /health` | Readiness & corpus diagnostics | Returns `status`, `modelLoaded`, `corpusSize`, `trainRowsCount`, `livePostsCount`, `lastTrainedAt`, `accuracy` |
| `POST /train-model` | Retrain RF + TF-IDF and atomically swap in-memory state | Optional `{corpusPath?}`; returns `TrainModelResponse` evaluation metrics |
| `POST /match-skills` | Legacy-compatible skill matcher enhanced with hybrid scores | Accepts `{"skills": "...", "topK": 25, "threshold": 0.20, "rowType": "ALL"\|"Train"\|"in site"}` (`MatchItem[]` with `postId`, `jobTitle`, `skills`, `rowType` plus score & gap arrays) |
| `POST /v1/recommendations` | Full recommendation engine for Java `matching` module | Accepts `MatchSkillsRequest`; returns `recommendedPosts`, `recommendedCareers`, `rfPredictedTitles`, `normalizedSkills`, `thresholdUsed` |
| `POST /corpus/posts` | Live job-post upsert (invoked on `POST_PUBLISHED`) | Upserts row in `datasets/output.csv` (`rowType="in site"`), updates in-memory TF-IDF matrix + token sets immediately without downtime |
| `DELETE /corpus/posts/{postId}` | Live job-post removal (invoked on `POST_DELETED`) | Removes row from corpus CSV and in-memory index immediately (`204 No Content` / `404` if missing) |

## 4. Architecture Diagrams (Sequence & Data Model)

### Hybrid Recommendation & Live Corpus Sync Sequence

```mermaid
sequenceDiagram
    actor Caller as Client / Java Matching Adapter
    participant API as FastAPI (app.py + Timing Middleware)
    participant Engine as RecommendationEngine (RLock + EngineState)
    participant Pre as ml/preprocessing.py
    participant Vec as TF-IDF Matrix + Cosine
    participant RF as RandomForestClassifier
    participant CSV as datasets/output.csv

    Caller->>API: POST /v1/recommendations (skills, topK, threshold, rowType)
    API->>Engine: recommend(skills, topK, threshold, rowType)
    Engine->>Pre: cleanup & tech-symbol/synonym normalization (C#->csharp, .net->dotnet)
    Pre-->>Engine: normalized string + token set
    Engine->>Vec: transform user query & compute cosine similarities
    Engine->>RF: predict_proba(user vector) -> top career confidences
    Engine->>Engine: Hybrid Score = 0.65*Cosine + 0.20*Coverage + 0.15*RF_Proba
    API-->>Caller: 200 RecommendationResponse + X-Process-Time-Ms Header

    Note over Caller,CSV: Live Post Lifecycle Sync (triggered by POST_PUBLISHED / POST_DELETED)
    Caller->>API: POST /corpus/posts (postId, jobTitle, skills)
    API->>Engine: upsert_live_post() under RLock
    Engine->>CSV: persist "in site" row
    Engine->>Engine: rebuild sparse TF-IDF document matrix atomically
    API-->>Caller: 200 {status: "upserted", livePostsCount}
```

### AI Service Data & Artifact Schema (ERD)

```mermaid
erDiagram
    CORPUS_ROW {
        string post_id PK "Synthetic row id or live Post ID"
        string job_title
        string normalized_skills
        string row_type "Train | in site"
    }
    ENGINE_STATE {
        int corpus_size
        int train_rows_count
        int live_posts_count
        string last_trained_at
        float accuracy
    }
    ARTIFACT_BUNDLE {
        string vectorizer_file "artifacts/vectorizer.joblib"
        string rf_model_file "artifacts/model.joblib"
        string label_encoder_file "artifacts/label_encoder.joblib"
        string metrics_file "artifacts/metrics.json"
    }
    RECOMMENDATION_ITEM {
        string post_id
        string job_title
        float similarity_score "0.65 weight"
        float skill_coverage "0.20 weight"
        float rf_confidence "0.15 weight"
        float hybrid_score
        string[] matched_skills
        string[] missing_skills
    }

    ENGINE_STATE ||--o{ CORPUS_ROW : "indexes"
    ENGINE_STATE ||--|| ARTIFACT_BUNDLE : "loads"
    ENGINE_STATE ||--o{ RECOMMENDATION_ITEM : "ranks"
```

## 5. Verification Status

- `pytest -v tests` passes **`7/7`** tests covering preprocessing symbol/synonym expansion, high-accuracy training & artifact persistence, hybrid ranking diagnostics, live corpus upsert/delete, and FastAPI lifecycle endpoints (`/health`, `/corpus/posts`, `/match-skills`, `/v1/recommendations`, `DELETE /corpus/posts/{id}`).

## 5. Remaining Future Enhancements (Post-Phase 1)

1. **`[Deferred]` Java-Side Event Integration (Phase 5):** Wire `platform/matching/adapter/ai-matching-adapter` to push `POST_PUBLISHED`/`POST_DELETED` events to `/corpus/posts` via `lib/mq` and call `/v1/recommendations` with resilience timeouts.
2. **`[Deferred]` Dense Semantic Embeddings (Thesis §7.3):** Add optional Sentence-BERT / bi-encoder dense vectors alongside TF-IDF for unseen long-tail synonyms if deployment hardware permits.
