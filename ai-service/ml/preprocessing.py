import re
from typing import Iterable, List, Set, Tuple, Union

# Preserve technology tokens that naive punctuation stripping destroys (Thesis §6.4)
TECH_SYMBOL_REPLACEMENTS: Tuple[Tuple[str, str], ...] = (
    (r"\basp\.net\s*core\b", "aspdotnetcore"),
    (r"\basp\.net\b", "aspdotnet"),
    (r"(?<!\w)\.net\s*core\b", "dotnetcore"),
    (r"(?<!\w)\.net\s*framework\b", "dotnetframework"),
    (r"(?<!\w)\.net\b", "dotnet"),
    (r"\bc\+\+", "cpp"),
    (r"\bc#", "csharp"),
    (r"\bf#", "fsharp"),
    (r"\bnode\.js\b", "nodejs"),
    (r"\breact\.js\b", "reactjs"),
    (r"\bvue\.js\b", "vuejs"),
    (r"\bnext\.js\b", "nextjs"),
    (r"\bexpress\.js\b", "expressjs"),
    (r"\bci/cd\b", "cicd"),
    (r"\bui/ux\b", "ui ux"),
)

# Canonicalize common IT abbreviations / synonyms so TF-IDF & coverage match reliably
SYNONYM_MAP = {
    "js": "javascript",
    "ts": "typescript",
    "py": "python",
    "k8s": "kubernetes",
    "postgres": "postgresql",
    "mongo": "mongodb",
    "ml": "machine learning",
    "ai": "artificial intelligence",
    "dl": "deep learning",
    "nlp": "natural language processing",
    "oop": "object oriented programming",
    "rdbms": "relational database",
    "aws": "amazon web services",
    "gcp": "google cloud platform",
    "css3": "css",
    "html5": "html",
    "springboot": "spring boot",
    "restapi": "rest api",
    "restful": "rest api",
}

GENERIC_STOPWORDS: Set[str] = {
    "and", "or", "the", "a", "an", "in", "on", "for", "with", "of", "to", "e", "g", "eg",
    "etc", "using", "based", "knowledge", "experience", "skills", "skill", "ability", "strong",
    "good", "proficiency", "understanding", "familiarity", "best", "practices", "tools",
}


def normalize_text(raw: str) -> str:
    """Normalize raw skill text while preserving IT tokens (C#, .NET, C++, Node.js) and expanding synonyms."""
    if not raw or not isinstance(raw, str):
        return ""

    text = raw.lower().strip()
    for pattern, replacement in TECH_SYMBOL_REPLACEMENTS:
        text = re.sub(pattern, f" {replacement} ", text)

    # Replace remaining punctuation/separators with spaces
    text = re.sub(r"[^a-z0-9\s]", " ", text)
    tokens = []
    for tok in text.split():
        mapped = SYNONYM_MAP.get(tok, tok)
        for sub in mapped.split():
            if sub not in GENERIC_STOPWORDS and len(sub) > 1 or sub in {"c", "r"}:
                tokens.append(sub)
    return " ".join(tokens)


def cleanup(sentences: Iterable[str]) -> List[str]:
    """Batch-normalize an iterable of skill strings."""
    return [normalize_text(s if isinstance(s, str) else "") for s in sentences]


def extract_skill_tokens(raw_skills: Union[str, List[str]]) -> List[str]:
    """Split raw comma/semicolon-separated or list skill inputs into normalized unique skill phrases."""
    if isinstance(raw_skills, list):
        parts = [str(item) for item in raw_skills]
    else:
        parts = re.split(r"[,;\n|]+", str(raw_skills or ""))

    seen = set()
    result: List[str] = []
    for part in parts:
        cleaned = normalize_text(part)
        if cleaned and cleaned not in seen:
            seen.add(cleaned)
            result.append(cleaned)
    return result


def extract_word_set(raw: str) -> Set[str]:
    """Return the normalized unigram token set for explainable overlap diagnostics."""
    return set(normalize_text(raw).split())
