from contextlib import asynccontextmanager
import logging
from pathlib import Path
from typing import List

from fastapi import FastAPI, HTTPException, Response, status

from config import settings
from ml.matcher import RecommendationEngine
from ml.schemas import (
    CorpusPostUpsertRequest,
    HealthResponse,
    MatchItem,
    MatchSkillsRequest,
    RecommendationResponse,
    TrainModelRequest,
    TrainModelResponse,
)

logging.basicConfig(
    level=getattr(logging, settings.log_level.upper(), logging.INFO),
    format="%(asctime)s %(levelname)s [%(name)s] %(message)s",
)
logger = logging.getLogger("jobshop.ai-service")

engine = RecommendationEngine(settings)


@asynccontextmanager
async def lifespan(_: FastAPI):
    logger.info("Initializing AI Recommendation Engine from %s", settings.corpus_path)
    engine.initialize()
    logger.info("AI Recommendation Engine ready (corpusSize=%s)", engine.health().corpusSize)
    yield


app = FastAPI(
    title="Job Shop AI Recommendation Microservice",
    version="1.0.0",
    description="Hybrid TF-IDF + Cosine Similarity + Random Forest job & career recommendation engine.",
    lifespan=lifespan,
)


@app.get("/health", response_model=HealthResponse, tags=["Operations"])
def health() -> HealthResponse:
    return engine.health()


@app.post("/train-model", response_model=TrainModelResponse, tags=["Training"])
def train_model(req: TrainModelRequest = TrainModelRequest()) -> TrainModelResponse:
    corpus_path = Path(req.corpusPath) if req.corpusPath else None
    if corpus_path is not None and not corpus_path.exists():
        raise HTTPException(status_code=404, detail=f"Corpus file not found: {corpus_path}")
    metrics = engine.retrain(corpus_path)
    return TrainModelResponse(**metrics)


@app.post("/match-skills", response_model=List[MatchItem], tags=["Recommendations"])
def match_skills(req: MatchSkillsRequest) -> List[MatchItem]:
    """Legacy-compatible endpoint returning ranked live posts + career roles."""
    items, _ = engine.recommend(
        raw_skills=req.skills,
        top_k=req.topK,
        threshold=req.threshold,
        row_type=req.rowType or "ALL",
    )
    return items


@app.post("/v1/recommendations", response_model=RecommendationResponse, tags=["Recommendations"])
def recommend_v1(req: MatchSkillsRequest) -> RecommendationResponse:
    """Structured V1 recommendation response splitting live posts, career titles, and RF top-K predictions."""
    _, structured = engine.recommend(
        raw_skills=req.skills,
        top_k=req.topK,
        threshold=req.threshold,
        row_type=req.rowType or "ALL",
    )
    return structured


@app.post("/corpus/posts", status_code=status.HTTP_200_OK, tags=["Corpus Sync"])
def upsert_corpus_post(req: CorpusPostUpsertRequest):
    live_count = engine.upsert_live_post(req.postId, req.jobTitle, req.skills)
    return {"status": "upserted", "postId": str(req.postId), "livePostsCount": live_count}


@app.delete("/corpus/posts/{post_id}", status_code=status.HTTP_204_NO_CONTENT, tags=["Corpus Sync"])
def delete_corpus_post(post_id: str):
    removed = engine.delete_live_post(post_id)
    if not removed:
        raise HTTPException(status_code=404, detail=f"Live post {post_id} not found in corpus")
    return Response(status_code=status.HTTP_204_NO_CONTENT)


if __name__ == "__main__":
    import uvicorn

    uvicorn.run("app:app", host=settings.host, port=settings.port, reload=False)
