import json
import os
from pathlib import Path
import threading
from typing import Any, Dict, List, Optional, Tuple, Union

import joblib
import numpy as np
import pandas as pd
from sklearn.metrics.pairwise import cosine_similarity

from config import Settings
from ml.preprocessing import cleanup, extract_skill_tokens, extract_word_set, normalize_text
from ml.schemas import (
    CareerPrediction,
    HealthResponse,
    MatchItem,
    RecommendationResponse,
)
from ml.trainer import train_and_persist


class RecommendationEngine:
    """Thread-safe, in-memory cached TF-IDF + Cosine Similarity + Random Forest recommendation engine."""

    def __init__(self, settings: Settings) -> None:
        self.settings = settings
        self._lock = threading.RLock()
        self.model = None
        self.vectorizer = None
        self.label_encoder = None
        self.corpus_df: Optional[pd.DataFrame] = None
        self.corpus_matrix = None
        self.corpus_word_sets: List[set] = []
        self.metrics: Dict[str, Any] = {}

    def initialize(self) -> None:
        """Load cached artifacts from disk or train on initial startup if artifacts are missing."""
        with self._lock:
            model_path = self.settings.artifacts_dir / "model.joblib"
            vec_path = self.settings.artifacts_dir / "vectorizer.joblib"
            le_path = self.settings.artifacts_dir / "label_encoder.joblib"
            metrics_path = self.settings.artifacts_dir / "metrics.json"

            if model_path.exists() and vec_path.exists() and le_path.exists():
                self.model = joblib.load(model_path)
                self.vectorizer = joblib.load(vec_path)
                self.label_encoder = joblib.load(le_path)
                self.metrics = json.loads(metrics_path.read_text(encoding="utf-8")) if metrics_path.exists() else {}
                self._reload_corpus_matrix_unlocked(self.settings.corpus_path)
            else:
                self.retrain(self.settings.corpus_path)

    def _reload_corpus_matrix_unlocked(self, corpus_path: Path) -> None:
        df = pd.read_csv(corpus_path)
        df["postId"] = df["postId"].astype(str)
        df["Job Title"] = df["Job Title"].fillna("Unknown").astype(str).str.strip()
        df["skills"] = df["skills"].fillna("").astype(str)
        df["rowType"] = df["rowType"].fillna("Train").astype(str)

        self.corpus_df = df
        self.corpus_matrix = self.vectorizer.transform(cleanup(df["skills"].tolist()))
        self.corpus_word_sets = [extract_word_set(s) for s in df["skills"].tolist()]

    def retrain(self, corpus_path: Optional[Path] = None) -> Dict[str, Any]:
        target_corpus = corpus_path or self.settings.corpus_path
        bundle, metrics = train_and_persist(target_corpus, self.settings.artifacts_dir)
        with self._lock:
            self.model = bundle["model"]
            self.vectorizer = bundle["vectorizer"]
            self.label_encoder = bundle["label_encoder"]
            self.corpus_df = bundle["corpus_df"]
            self.corpus_matrix = bundle["corpus_matrix"]
            self.corpus_word_sets = [extract_word_set(s) for s in self.corpus_df["skills"].tolist()]
            self.metrics = metrics
        return metrics

    def upsert_live_post(self, post_id: Union[str, int], job_title: str, skills: Union[str, List[str]]) -> int:
        skills_str = ", ".join(skills) if isinstance(skills, list) else str(skills)
        pid = str(post_id)

        with self._lock:
            df = self.corpus_df.copy()
            mask = (df["postId"] == pid) & (df["rowType"] != "Train")
            if mask.any():
                df.loc[mask, "Job Title"] = job_title.strip()
                df.loc[mask, "skills"] = skills_str
            else:
                new_row = pd.DataFrame([{
                    "postId": pid,
                    "Job Title": job_title.strip(),
                    "skills": skills_str,
                    "rowType": "in site",
                }])
                df = pd.concat([df, new_row], ignore_index=True)

            self._persist_corpus_unlocked(df)
            return int((df["rowType"] != "Train").sum())

    def delete_live_post(self, post_id: Union[str, int]) -> bool:
        pid = str(post_id)
        with self._lock:
            df = self.corpus_df.copy()
            mask = (df["postId"] == pid) & (df["rowType"] != "Train")
            if not mask.any():
                return False
            df = df.loc[~mask].reset_index(drop=True)
            self._persist_corpus_unlocked(df)
            return True

    def _persist_corpus_unlocked(self, df: pd.DataFrame) -> None:
        tmp_path = self.settings.corpus_path.with_suffix(".csv.tmp")
        df.to_csv(tmp_path, index=False)
        os.replace(tmp_path, self.settings.corpus_path)

        self.corpus_df = df
        self.corpus_matrix = self.vectorizer.transform(cleanup(df["skills"].tolist()))
        self.corpus_word_sets = [extract_word_set(s) for s in df["skills"].tolist()]

    def health(self) -> HealthResponse:
        with self._lock:
            loaded = self.model is not None and self.vectorizer is not None and self.corpus_df is not None
            total = int(len(self.corpus_df)) if self.corpus_df is not None else 0
            live = int((self.corpus_df["rowType"] != "Train").sum()) if self.corpus_df is not None else 0
            train_cnt = total - live
            return HealthResponse(
                status="UP" if loaded else "DEGRADED",
                modelLoaded=loaded,
                corpusSize=total,
                trainRowsCount=train_cnt,
                livePostsCount=live,
                lastTrainedAt=self.metrics.get("trainedAt"),
                accuracy=self.metrics.get("accuracy"),
            )

    def recommend(
        self,
        raw_skills: Union[str, List[str]],
        top_k: Optional[int] = None,
        threshold: Optional[float] = None,
        row_type: str = "ALL",
    ) -> Tuple[List[MatchItem], RecommendationResponse]:
        normalized_tokens = extract_skill_tokens(raw_skills)
        query_doc = normalize_text(" ".join(normalized_tokens))
        effective_threshold = self.settings.similarity_threshold if threshold is None else threshold
        effective_top_k = self.settings.top_k if top_k is None else top_k

        if not query_doc:
            empty_resp = RecommendationResponse(
                recommendedPosts=[],
                recommendedCareers=[],
                rfPredictedTitles=[],
                normalizedSkills=[],
                thresholdUsed=effective_threshold,
            )
            return [], empty_resp

        user_word_set = set(query_doc.split())

        with self._lock:
            user_vec = self.vectorizer.transform([query_doc])
            cos_scores = cosine_similarity(user_vec, self.corpus_matrix)[0]

            rf_probs = self.model.predict_proba(user_vec)[0]
            rf_classes = self.label_encoder.classes_
            rf_prob_by_title = {str(title): float(prob) for title, prob in zip(rf_classes, rf_probs)}

            top_rf_idx = np.argsort(rf_probs)[::-1][: self.settings.rf_top_k]
            rf_predictions = [
                CareerPrediction(jobTitle=str(rf_classes[i]), confidence=round(float(rf_probs[i]), 4))
                for i in top_rf_idx
                if rf_probs[i] >= self.settings.rf_min_confidence
            ]
            rf_top_titles = {p.jobTitle for p in rf_predictions}

            candidates: List[MatchItem] = []
            for idx in range(len(self.corpus_df)):
                row = self.corpus_df.iloc[idx]
                r_type = str(row["rowType"])
                if row_type != "ALL" and r_type != row_type:
                    continue

                title = str(row["Job Title"])
                cos_val = float(cos_scores[idx])
                row_words = self.corpus_word_sets[idx]
                matched = sorted(user_word_set.intersection(row_words))
                missing = sorted(row_words.difference(user_word_set))
                coverage = float(len(matched) / len(row_words)) if row_words else 0.0
                rf_conf = rf_prob_by_title.get(title, 0.0)

                is_cos_hit = cos_val >= effective_threshold
                is_rf_hit = title in rf_top_titles and rf_conf >= self.settings.rf_min_confidence

                if not (is_cos_hit or is_rf_hit):
                    continue

                if is_cos_hit and is_rf_hit:
                    source = "HYBRID"
                elif is_cos_hit:
                    source = "COSINE_SIMILARITY"
                else:
                    source = "RF_CLASSIFIER"

                hybrid = (
                    self.settings.cosine_weight * cos_val
                    + self.settings.coverage_weight * coverage
                    + self.settings.rf_weight * rf_conf
                )

                candidates.append(
                    MatchItem(
                        postId=str(row["postId"]),
                        jobTitle=title,
                        skills=str(row["skills"]) if r_type == "Train" else None,
                        rowType=r_type,
                        similarityScore=round(cos_val, 4),
                        skillCoverage=round(coverage, 4),
                        rfConfidence=round(rf_conf, 4),
                        hybridScore=round(hybrid, 4),
                        matchSource=source,
                        matchedSkills=matched[:20],
                        missingSkills=missing[:20],
                    )
                )

        # Sort descending by hybridScore, then similarityScore, and deduplicate
        candidates.sort(key=lambda item: (item.hybridScore, item.similarityScore), reverse=True)

        deduped: List[MatchItem] = []
        seen = set()
        for item in candidates:
            dedup_key = (item.rowType, item.postId if item.rowType != "Train" else item.jobTitle)
            if dedup_key in seen:
                continue
            seen.add(dedup_key)
            deduped.append(item)
            if len(deduped) >= effective_top_k:
                break

        posts = [item for item in deduped if item.rowType != "Train"]
        careers = [item for item in deduped if item.rowType == "Train"]

        structured = RecommendationResponse(
            recommendedPosts=posts,
            recommendedCareers=careers,
            rfPredictedTitles=rf_predictions,
            normalizedSkills=normalized_tokens,
            thresholdUsed=effective_threshold,
        )
        return deduped, structured
