from datetime import datetime, timezone
import json
from pathlib import Path
from typing import Any, Dict, Tuple

import joblib
import numpy as np
import pandas as pd
from sklearn.ensemble import RandomForestClassifier
from sklearn.feature_extraction.text import TfidfVectorizer
from sklearn.metrics import accuracy_score, precision_recall_fscore_support
from sklearn.model_selection import train_test_split
from sklearn.preprocessing import LabelEncoder

from ml.preprocessing import cleanup


def _stratified_or_safe_split(X, y, test_size: float = 0.2, random_state: int = 42):
    """Perform a stratified split while safely keeping singleton classes in the training set."""
    unique, counts = np.unique(y, return_counts=True)
    singleton_classes = set(unique[counts < 2].tolist())

    if not singleton_classes:
        return train_test_split(X, y, test_size=test_size, random_state=random_state, stratify=y)

    mask_multi = np.array([label not in singleton_classes for label in y])
    mask_single = ~mask_multi

    if mask_multi.sum() < 2 or len(np.unique(y[mask_multi])) < 2:
        return train_test_split(X, y, test_size=test_size, random_state=random_state)

    X_m_train, X_m_test, y_m_train, y_m_test = train_test_split(
        X[mask_multi], y[mask_multi], test_size=test_size, random_state=random_state, stratify=y[mask_multi]
    )
    from scipy.sparse import vstack

    X_train = vstack([X_m_train, X[mask_single]])
    y_train = np.concatenate([y_m_train, y[mask_single]])
    return X_train, X_m_test, y_train, y_m_test


def train_and_persist(corpus_path: Path, artifacts_dir: Path) -> Tuple[Dict[str, Any], Dict[str, Any]]:
    """Train TF-IDF + Random Forest on the skill corpus, evaluate metrics, and persist artifacts."""
    df = pd.read_csv(corpus_path)
    df["postId"] = df["postId"].astype(str)
    df["Job Title"] = df["Job Title"].fillna("Unknown").astype(str).str.strip()
    df["skills"] = df["skills"].fillna("").astype(str)
    df["rowType"] = df["rowType"].fillna("Train").astype(str)

    # Train classifier primarily on curated Train rows (fallback to full df if Train is empty)
    train_df = df[df["rowType"].str.lower() == "train"].copy()
    if train_df.empty:
        train_df = df.copy()

    label_encoder = LabelEncoder()
    y_encoded = label_encoder.fit_transform(train_df["Job Title"])

    vectorizer = TfidfVectorizer(
        ngram_range=(1, 2),
        min_df=1,
        sublinear_tf=True,
        stop_words="english",
    )
    # Fit vocabulary on the entire corpus so live site posts also get full vector coverage
    cleaned_all = cleanup(df["skills"].tolist())
    vectorizer.fit(cleaned_all)

    X_train_full = vectorizer.transform(cleanup(train_df["skills"].tolist()))
    X_train, X_test, y_train, y_test = _stratified_or_safe_split(X_train_full, y_encoded)

    rf_model = RandomForestClassifier(
        n_estimators=200,
        class_weight="balanced_subsample",
        random_state=42,
        n_jobs=-1,
    )
    rf_model.fit(X_train, y_train)

    y_pred = rf_model.predict(X_test)
    accuracy = float(accuracy_score(y_test, y_pred))
    macro_p, macro_r, macro_f1, _ = precision_recall_fscore_support(
        y_test, y_pred, average="macro", zero_division=0
    )
    weighted_p, weighted_r, weighted_f1, _ = precision_recall_fscore_support(
        y_test, y_pred, average="weighted", zero_division=0
    )

    # Top-3 accuracy across RF class probabilities
    proba = rf_model.predict_proba(X_test)
    top3_hits = 0
    top_k_n = min(3, proba.shape[1])
    top3_indices = np.argsort(proba, axis=1)[:, -top_k_n:]
    for idx, true_cls in enumerate(y_test):
        if true_cls in top3_indices[idx]:
            top3_hits += 1
    top3_accuracy = float(top3_hits / len(y_test)) if len(y_test) > 0 else 0.0

    # Refit final production model on all labeled training samples after evaluation
    rf_final = RandomForestClassifier(
        n_estimators=200,
        class_weight="balanced_subsample",
        random_state=42,
        n_jobs=-1,
    )
    rf_final.fit(X_train_full, y_encoded)

    corpus_matrix = vectorizer.transform(cleaned_all)
    trained_at = datetime.now(timezone.utc).isoformat()

    metrics: Dict[str, Any] = {
        "status": "trained",
        "accuracy": round(accuracy, 4),
        "top3Accuracy": round(top3_accuracy, 4),
        "macroPrecision": round(float(macro_p), 4),
        "macroRecall": round(float(macro_r), 4),
        "macroF1": round(float(macro_f1), 4),
        "weightedPrecision": round(float(weighted_p), 4),
        "weightedRecall": round(float(weighted_r), 4),
        "weightedF1": round(float(weighted_f1), 4),
        "numSamples": int(len(train_df)),
        "numClasses": int(len(label_encoder.classes_)),
        "trainedAt": trained_at,
    }

    artifacts_dir.mkdir(parents=True, exist_ok=True)
    joblib.dump(rf_final, artifacts_dir / "model.joblib")
    joblib.dump(vectorizer, artifacts_dir / "vectorizer.joblib")
    joblib.dump(label_encoder, artifacts_dir / "label_encoder.joblib")
    (artifacts_dir / "metrics.json").write_text(json.dumps(metrics, indent=2), encoding="utf-8")

    bundle = {
        "model": rf_final,
        "vectorizer": vectorizer,
        "label_encoder": label_encoder,
        "corpus_df": df,
        "corpus_matrix": corpus_matrix,
        "metrics": metrics,
    }
    return bundle, metrics
