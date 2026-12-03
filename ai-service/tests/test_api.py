import shutil
from pathlib import Path

from fastapi.testclient import TestClient

import app as app_module
from config import Settings
from ml.matcher import RecommendationEngine


def _client_with_isolated_engine(tmp_path: Path) -> TestClient:
    corpus_copy = tmp_path / "output.csv"
    shutil.copy(Settings().corpus_path, corpus_copy)
    cfg = Settings(
        corpus_path=corpus_copy,
        artifacts_dir=tmp_path / "artifacts",
        similarity_threshold=0.15,
    )
    app_module.engine = RecommendationEngine(cfg)
    return TestClient(app_module.app)


def test_api_end_to_end_lifecycle(tmp_path: Path):
    with _client_with_isolated_engine(tmp_path) as client:
        health_res = client.get("/health")
        assert health_res.status_code == 200
        assert "X-Process-Time-Ms" in health_res.headers
        assert health_res.json()["modelLoaded"] is True

        upsert_res = client.post(
            "/corpus/posts",
            json={
                "postId": 888001,
                "jobTitle": "Python ML Engineer",
                "skills": ["Python", "Scikit-Learn", "TF-IDF", "FastAPI"],
            },
        )
        assert upsert_res.status_code == 200

        match_res = client.post("/match-skills", json={"skills": "Python, Scikit-Learn, FastAPI"})
        assert match_res.status_code == 200
        items = match_res.json()
        assert len(items) > 0
        assert any(i["postId"] == "888001" for i in items)

        v1_res = client.post("/v1/recommendations", json={"skills": ["Python", "FastAPI"], "topK": 10})
        assert v1_res.status_code == 200
        body = v1_res.json()
        assert "recommendedPosts" in body
        assert "recommendedCareers" in body
        assert "rfPredictedTitles" in body

        del_res = client.delete("/corpus/posts/888001")
        assert del_res.status_code == 204
