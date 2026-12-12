import base64
from pathlib import Path
import shutil

from fastapi.testclient import TestClient

import app as app_module
from config import Settings
from ml.matcher import RecommendationEngine


def _client(tmp_path: Path) -> TestClient:
    corpus_copy = tmp_path / "output.csv"
    shutil.copy(Settings().corpus_path, corpus_copy)
    cfg = Settings(
        corpus_path=corpus_copy,
        artifacts_dir=tmp_path / "artifacts",
        similarity_threshold=0.15,
    )
    app_module.engine = RecommendationEngine(cfg)
    return TestClient(app_module.app)


def test_cv_analyze_extracts_fields_and_scores_ats(tmp_path: Path):
    sample_resume = (
        "Alice Developer\n"
        "alice.dev@example.com | +20 100 555 0199 | https://github.com/alicedev | https://linkedin.com/in/alicedev\n"
        "Summary\n"
        "Backend Software Engineer with 4 years of experience building scalable REST APIs.\n"
        "Skills\n"
        "Java, Spring Boot, Python, FastAPI, Docker, MySQL, React, Microservices\n"
        "Experience\n"
        "2022 - Present: Senior Backend Engineer\n"
        "- Built distributed microservices reducing API latency by 42% for 50000 users.\n"
        "- Designed CI/CD Docker pipelines and automated integration testing.\n"
        "Education\n"
        "B.Sc. in Computer Science, Cairo University\n"
        "Projects\n"
        "JobShop ATS & Career Matching Platform\n"
    )
    payload = {
        "fileName": "alice_resume.txt",
        "contentType": "text/plain",
        "contentBase64": base64.b64encode(sample_resume.encode("utf-8")).decode("ascii"),
    }

    with _client(tmp_path) as client:
        res = client.post("/v1/cv/analyze", json=payload)
        assert res.status_code == 200
        body = res.json()
        assert body["atsScore"] >= 75
        assert body["atsGrade"] in ("EXCELLENT", "GOOD")
        extracted = body["extractedData"]
        assert extracted["email"] == "alice.dev@example.com"
        assert "Java" in extracted["extractedSkills"]
        assert "Docker" in extracted["extractedSkills"]
        assert "Experience" in extracted["detectedSections"]
        assert "Education" in extracted["detectedSections"]
        assert extracted["wordCount"] > 40
