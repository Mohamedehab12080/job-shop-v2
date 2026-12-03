# LinkedIn Post — Phase 1: From Embedded Python Scripts to a Hybrid ML Recommendation Microservice

## Post Copy

> Legacy anti-pattern #1 we tackled in our **Job Shop** backend refactor: Python ML training scripts (`.py`), `.csv` datasets, and `.joblib` binaries were sitting inside `src/main/java/.../Employer/service/` and spawned from HTTP request threads.
>
> Worse, auditing the legacy recommender uncovered two silent ML bugs:
> 1. Regex sanitization (`[^a-zA-Z0-9]`) stripped away the very tech tokens candidates search for: **`C#` -> `C`**, **`.NET` -> `NET`**, **`C++` -> `C`**, **`Node.js` -> `Nodejs`**.
> 2. A trained `RandomForestClassifier` was serialized on disk—yet `/match-skills` ignored it completely and split user input by commas one token at a time!
>
> In **Phase 1**, we extracted and re-engineered the engine into a standalone **FastAPI + scikit-learn microservice (`ai-service/`)**:
>
> - **Domain-Aware Tech Normalization:** Ordered symbol & synonym rules preserve `csharp`, `dotnet`, `cpp`, `nodejs`, `cicd`, and map abbreviations (`k8s -> kubernetes`, `py -> python`, `postgres -> postgresql`).
> - **True Hybrid Scoring Formula:** Combines sparse `TF-IDF (1,2)`-gram cosine similarity (`0.65`) + exact skill coverage ratio (`0.20`) + `RandomForestClassifier.predict_proba` career alignment (`0.15`), returning `matchedSkills` and `missingSkills` diagnostics so job seekers know *what to learn next*.
> - **Thread-Safe Zero-Downtime Corpus Updates:** Protected by an `RLock`-guarded `EngineState` container, `/train-model` swaps artifacts atomically and `/corpus/posts` inserts or deletes live job vacancies in memory in real time without restarting the service.
> - **Verified Metrics (N=860, 147 job roles):** Overall accuracy climbed from **95.00% -> 97.67%**, with **98.84% Top-3 accuracy** and **97.99% Macro F1**, covered by automated `pytest` lifecycle suites + OpenAPI 3 contract (`openapi.yaml`).
>
> Clean service boundaries make both Java engineering AND machine learning measurably better.
>
> #MachineLearning #FastAPI #Python #NLP #Microservices #RecommendationSystems #MLOps

---

## Presentation Diagram 1 — Legacy Coupling vs Standalone `ai-service` Microservice

```mermaid
flowchart LR
    subgraph Before["Before (Legacy Monolith)"]
        J1["Java RestTemplate per Request"] --> PY["Scripts inside src/main/java"]
        PY --> BUG1["Regex strips C#, .NET, C++"]
        PY --> BUG2["RF Classifier Loaded but Ignored"]
    end

    subgraph After["After (Phase 1 ai-service/)"]
        FAPI["FastAPI + OpenAPI + X-Process-Time-Ms"] --> ENG["RLock-Guarded EngineState"]
        ENG --> PRE["Symbol & Synonym Normalizer\n(C#->csharp, .NET->dotnet, k8s->kubernetes)"]
        PRE --> HYB["Hybrid Scorer\n0.65 Cosine + 0.20 Coverage + 0.15 RF proba"]
        FAPI <--> SYNC["Live Corpus Sync API\nPOST/DELETE /corpus/posts"]
    end
```

## Presentation Diagram 2 — Hybrid Scoring & Live Index Update Pipeline

```mermaid
sequenceDiagram
    participant Broker as Java Event Consumer (POST_PUBLISHED)
    participant API as FastAPI ai-service
    participant State as EngineState (RLock)
    participant TFIDF as TF-IDF + RandomForest

    Broker->>API: POST /corpus/posts (postId, title, skills)
    API->>State: Acquire RLock & normalize skill tokens
    State->>TFIDF: Incremental transform & swap sparse index
    API-->>Broker: 200 OK (livePostsCount updated, zero downtime)

    Note over Broker,TFIDF: Seeker requests tailored matches
    API->>TFIDF: Vectorize full profile + predict_proba(role)
    TFIDF-->>API: Cosine + Coverage + RF Score + missingSkills[]
```
