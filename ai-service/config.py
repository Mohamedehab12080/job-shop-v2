from pathlib import Path
from pydantic_settings import BaseSettings, SettingsConfigDict


class Settings(BaseSettings):
    """Runtime configuration for the Job Shop AI recommendation microservice."""

    base_dir: Path = Path(__file__).resolve().parent
    corpus_path: Path = Path(__file__).resolve().parent / "datasets" / "output.csv"
    artifacts_dir: Path = Path(__file__).resolve().parent / "artifacts"

    similarity_threshold: float = 0.20
    cosine_weight: float = 0.65
    coverage_weight: float = 0.20
    rf_weight: float = 0.15
    top_k: int = 25
    rf_top_k: int = 5
    rf_min_confidence: float = 0.05

    host: str = "0.0.0.0"
    port: int = 5000
    log_level: str = "INFO"
    cors_origins: str = "*"

    model_config = SettingsConfigDict(env_prefix="AI_", env_file=".env", extra="ignore")


settings = Settings()
