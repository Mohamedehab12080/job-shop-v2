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


class CvAnalyzeRequest(BaseModel):
    fileName: str = Field(..., min_length=1)
    contentType: Optional[str] = None
    contentBase64: str = Field(..., min_length=1)


class CvAtsBreakdown(BaseModel):
    contactScore: int
    contactMax: int = 20
    sectionsScore: int
    sectionsMax: int = 25
    impactScore: int
    impactMax: int = 20
    skillsScore: int
    skillsMax: int = 20
    formattingScore: int
    formattingMax: int = 15


class CvExtractedData(BaseModel):
    fullName: Optional[str] = None
    email: Optional[str] = None
    phone: Optional[str] = None
    links: List[str] = Field(default_factory=list)
    detectedSections: List[str] = Field(default_factory=list)
    extractedSkills: List[str] = Field(default_factory=list)
    yearsOfExperience: Optional[float] = None
    educationSummary: Optional[str] = None
    experienceSummary: Optional[str] = None
    wordCount: int = 0


class CvAnalysisResponse(BaseModel):
    atsScore: int
    atsGrade: Literal["EXCELLENT", "GOOD", "FAIR", "NEEDS_WORK"]
    source: str = "AI_SERVICE"
    extractedData: CvExtractedData
    breakdown: CvAtsBreakdown
    warnings: List[str] = Field(default_factory=list)
    suggestions: List[str] = Field(default_factory=list)
