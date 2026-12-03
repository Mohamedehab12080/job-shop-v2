import shutil
from pathlib import Path

from config import Settings
from ml.matcher import RecommendationEngine


def _isolated_engine(tmp_path: Path) -> RecommendationEngine:
    corpus_copy = tmp_path / "output.csv"
    shutil.copy(Settings().corpus_path, corpus_copy)
    cfg = Settings(
        corpus_path=corpus_copy,
        artifacts_dir=tmp_path / "artifacts",
        similarity_threshold=0.15,
    )
    engine = RecommendationEngine(cfg)
    engine.initialize()
    return engine


def test_training_produces_high_accuracy_and_artifacts(tmp_path: Path):
    engine = _isolated_engine(tmp_path)
    health = engine.health()
    assert health.modelLoaded is True
    assert health.corpusSize >= 860
    assert (tmp_path / "artifacts" / "model.joblib").exists()
    assert (tmp_path / "artifacts" / "vectorizer.joblib").exists()
    assert (tmp_path / "artifacts" / "label_encoder.joblib").exists()
    assert engine.metrics["accuracy"] >= 0.85
    assert engine.metrics["top3Accuracy"] >= 0.90


def test_recommend_returns_ranked_results_with_skill_diagnostics(tmp_path: Path):
    engine = _isolated_engine(tmp_path)
    items, structured = engine.recommend("HTML, CSS, JS, React")
    assert len(items) > 0
    scores = [item.hybridScore for item in items]
    assert scores == sorted(scores, reverse=True)
    assert any("Web Developer" in item.jobTitle or "Frontend" in item.jobTitle for item in items)
    assert len(structured.rfPredictedTitles) > 0
    assert all(item.matchedSkills is not None for item in items)


def test_live_post_upsert_and_delete_updates_in_memory_corpus(tmp_path: Path):
    engine = _isolated_engine(tmp_path)
    live_count = engine.upsert_live_post(
        post_id=999001,
        job_title="Senior Spring Boot Backend Engineer",
        skills=["Java", "Spring Boot", "MySQL", "Kubernetes", "ActiveMQ"],
    )
    assert live_count >= 1

    items, structured = engine.recommend("Java, Spring Boot, K8s, MySQL")
    assert any(p.postId == "999001" for p in structured.recommendedPosts)
    assert any(item.postId == "999001" and item.rowType == "in site" for item in items)

    deleted = engine.delete_live_post(999001)
    assert deleted is True
    _, structured_after = engine.recommend("Java, Spring Boot, K8s, MySQL")
    assert all(p.postId != "999001" for p in structured_after.recommendedPosts)
