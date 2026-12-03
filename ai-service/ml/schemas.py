from typing import List, Literal, Optional, Union
from pydantic import BaseModel, Field


class MatchSkillsRequest(BaseModel):
    skills: Union[str, List[str]] = Field(..., description="Comma-separated skill string or list of skill names")
    topK: Optional[int] = Field(default=None, ge=1, le=100)
    threshold: Optional[float] = Field(default=None, ge=0.0, le=1.0)
    rowType: Optional[Literal["ALL", "Train", "in site"]] = Field(default="ALL")


class MatchItem(BaseModel):
    postId: str
    jobTitle: str
    skills: Optional[str] = None
    rowType: str
    similarityScore: float
    skillCoverage: float
    rfConfidence: float
    hybridScore: float
    matchSource: Literal["COSINE_SIMILARITY", "RF_CLASSIFIER", "HYBRID"]
    matchedSkills: List[str] = Field(default_factory=list)
    missingSkills: List[str] = Field(default_factory=list)


class CareerPrediction(BaseModel):
    jobTitle: str
    confidence: float


class RecommendationResponse(BaseModel):
    recommendedPosts: List[MatchItem]
    recommendedCareers: List[MatchItem]
    rfPredictedTitles: List[CareerPrediction]
    normalizedSkills: List[str]
    thresholdUsed: float


class CorpusPostUpsertRequest(BaseModel):
    postId: Union[str, int]
    jobTitle: str = Field(..., min_length=1)
    skills: Union[str, List[str]]


class TrainModelRequest(BaseModel):
    corpusPath: Optional[str] = None


class TrainModelResponse(BaseModel):
    status: str
    accuracy: float
    top3Accuracy: float
    macroPrecision: float
    macroRecall: float
    macroF1: float
    weightedPrecision: float
    weightedRecall: float
    weightedF1: float
    numSamples: int
    numClasses: int
    trainedAt: str


class HealthResponse(BaseModel):
    status: str
    modelLoaded: bool
    corpusSize: int
    trainRowsCount: int
    livePostsCount: int
    lastTrainedAt: Optional[str] = None
    accuracy: Optional[float] = None
