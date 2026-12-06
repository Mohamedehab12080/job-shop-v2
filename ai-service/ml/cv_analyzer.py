import base64
import io
import re
from typing import Iterable, List, Optional, Set, Tuple

from docx import Document
from pypdf import PdfReader

from ml.schemas import CvAnalysisResponse, CvAtsBreakdown, CvExtractedData

EMAIL_RE = re.compile(r"[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\.[A-Za-z]{2,}")
PHONE_RE = re.compile(r"(?:\+?\d[\d\s\-().]{7,}\d)")
URL_RE = re.compile(r"(?:https?://)?(?:www\.)?(?:linkedin\.com/[^\s,;)]+|github\.com/[^\s,;)]+|gitlab\.com/[^\s,;)]+|[a-zA-Z0-9-]+\.(?:dev|io|me|com|org)/[^\s,;)]*)", re.IGNORECASE)
YEAR_RANGE_RE = re.compile(r"(20\d{2}|19\d{2})\s*[-–to]+\s*(20\d{2}|present|current|now)", re.IGNORECASE)
YEARS_EXP_RE = re.compile(r"(\d+(?:\.\d+)?)\+?\s+years?\s+(?:of\s+)?experience", re.IGNORECASE)
METRIC_RE = re.compile(r"(?:\b\d+(?:\.\d+)?%|\$\d[\d,.]*|\b\d{2,}\+?\s*(?:users|clients|requests|ms|x|projects|engineers|microservices|endpoints|customers|downloads)\b)", re.IGNORECASE)

ACTION_VERBS = {
    "built", "designed", "developed", "implemented", "architected", "led", "managed",
    "optimized", "reduced", "improved", "delivered", "deployed", "automated", "created",
    "launched", "engineered", "integrated", "mentored", "scaled", "migrated",
}

SECTION_PATTERNS = {
    "Summary": re.compile(r"\b(summary|profile|objective|about\s+me)\b", re.IGNORECASE),
    "Experience": re.compile(r"\b(experience|work\s+history|employment|career)\b", re.IGNORECASE),
    "Education": re.compile(r"\b(education|academic|university|degree|b\.?sc|m\.?sc|bachelor|master)\b", re.IGNORECASE),
    "Skills": re.compile(r"\b(skills|technical\s+skills|competencies|technologies|tech\s+stack)\b", re.IGNORECASE),
    "Projects": re.compile(r"\b(projects|portfolio|key\s+projects)\b", re.IGNORECASE),
    "Certifications": re.compile(r"\b(certifications?|licenses?|awards?)\b", re.IGNORECASE),
}

DEFAULT_SKILL_TAXONOMY = {
    "Java", "Spring Boot", "Python", "FastAPI", "React", "TypeScript", "JavaScript",
    "SQL", "MySQL", "PostgreSQL", "Docker", "Kubernetes", "AWS", "Azure", "GCP",
    "Git", "CI/CD", "REST API", "GraphQL", "Microservices", "Machine Learning",
    "Scikit-Learn", "TF-IDF", "NLP", "HTML", "CSS", "Tailwind", "Node.js",
    "Redis", "Kafka", "Linux", "C++", "C#", ".NET", "Angular", "Next.js",
    "Hibernate", "JPA", "Maven", "JUnit", "Selenium", "Agile", "Scrum",
}


def extract_text_from_bytes(file_name: str, content_type: Optional[str], raw_bytes: bytes) -> str:
    lower_name = (file_name or "").lower()
    lower_ct = (content_type or "").lower()

    if lower_name.endswith(".pdf") or "pdf" in lower_ct:
        try:
            reader = PdfReader(io.BytesIO(raw_bytes))
            text = "\n".join((page.extract_text() or "") for page in reader.pages).strip()
            if text:
                return text
        except Exception:
            pass

    if lower_name.endswith(".docx") or "wordprocessingml" in lower_ct:
        try:
            doc = Document(io.BytesIO(raw_bytes))
            parts = [p.text for p in doc.paragraphs if p.text and p.text.strip()]
            for table in doc.tables:
                for row in table.rows:
                    cells = [c.text.strip() for c in row.cells if c.text and c.text.strip()]
                    if cells:
                        parts.append(" | ".join(cells))
            text = "\n".join(parts).strip()
            if text:
                return text
        except Exception:
            pass

    # Fallback: UTF-8/Latin-1 readable text or printable ASCII stream (handles TXT, simple DOC, or text PDF streams)
    decoded = raw_bytes.decode("utf-8", errors="ignore").strip()
    if decoded and sum(ch.isprintable() or ch in "\r\n\t" for ch in decoded) / max(len(decoded), 1) > 0.7:
        return decoded

    printable_chunks = re.findall(r"[A-Za-z0-9@._+\-/(),:%|\n\r ]{4,}", raw_bytes.decode("latin-1", errors="ignore"))
    return "\n".join(c.strip() for c in printable_chunks if c.strip())


def _extract_name(lines: List[str], email: Optional[str]) -> Optional[str]:
    for line in lines[:5]:
        cleaned = line.strip()
        if not cleaned or "@" in cleaned or "http" in cleaned.lower():
            continue
        if any(char.isdigit() for char in cleaned):
            continue
        words = cleaned.split()
        if 2 <= len(words) <= 4 and all(len(w) >= 2 for w in words):
            return cleaned[:120]
    if email:
        local = email.split("@", 1)[0].replace(".", " ").replace("_", " ").strip()
        return local.title() if local else None
    return None


def _extract_skills(text: str, corpus_skills: Optional[Iterable[str]] = None) -> List[str]:
    candidates: Set[str] = set(DEFAULT_SKILL_TAXONOMY)
    if corpus_skills:
        for raw in corpus_skills:
            if not raw:
                continue
            for token in str(raw).split(","):
                tok = token.strip()
                if 2 <= len(tok) <= 40:
                    candidates.add(tok)

    lowered = f" {text.lower()} "
    matched: List[str] = []
    seen_lower: Set[str] = set()
    for skill in sorted(candidates, key=lambda s: (-len(s), s.lower())):
        sk_lower = skill.lower()
        if sk_lower in seen_lower:
            continue
        escaped = re.escape(sk_lower)
        # Word boundary when alphanumeric edges exist; substring boundary otherwise (e.g. C++, C#, .NET)
        left = r"(?<![A-Za-z0-9])" if sk_lower[0].isalnum() else ""
        right = r"(?![A-Za-z0-9])" if sk_lower[-1].isalnum() else ""
        if re.search(f"{left}{escaped}{right}", lowered):
            seen_lower.add(sk_lower)
            matched.append(skill)
    return matched[:40]


def _estimate_years(text: str) -> Optional[float]:
    explicit = [float(m.group(1)) for m in YEARS_EXP_RE.finditer(text)]
    if explicit:
        return max(explicit)
    spans = []
    for start_str, end_str in YEAR_RANGE_RE.findall(text):
        try:
            start_yr = int(start_str)
            end_yr = 2026 if not end_str.isdigit() else int(end_str)
            if 1970 <= start_yr <= end_yr <= 2030:
                spans.append(max(0.5, float(end_yr - start_yr)))
        except ValueError:
            continue
    if spans:
        return round(min(40.0, sum(spans)), 1)
    return None


def _extract_snippet(lines: List[str], heading_pattern: re.Pattern) -> Optional[str]:
    for idx, line in enumerate(lines):
        if heading_pattern.search(line) and len(line.strip()) <= 60:
            snippet_lines = [l.strip() for l in lines[idx + 1: idx + 5] if l.strip()]
            if snippet_lines:
                return " | ".join(snippet_lines)[:500]
    return None


def analyze_cv_bytes(
    file_name: str,
    content_type: Optional[str],
    content_base64: str,
    corpus_skills: Optional[Iterable[str]] = None,
) -> CvAnalysisResponse:
    try:
        raw_bytes = base64.b64decode(content_base64.strip(), validate=False)
    except Exception as exc:
        raise ValueError(f"Invalid base64 CV payload: {exc}") from exc

    text = extract_text_from_bytes(file_name, content_type, raw_bytes)
    lines = [ln.strip() for ln in text.splitlines() if ln.strip()]
    words = re.findall(r"\S+", text)
    word_count = len(words)

    email_match = EMAIL_RE.search(text)
    email = email_match.group(0) if email_match else None

    phone_match = PHONE_RE.search(text)
    phone = phone_match.group(0).strip() if phone_match else None

    links = []
    for m in URL_RE.finditer(text):
        url = m.group(0).rstrip(".,;)")
        if email and url in email:
            continue
        if url not in links:
            links.append(url)
    links = links[:8]

    detected_sections = [name for name, pat in SECTION_PATTERNS.items() if pat.search(text)]
    extracted_skills = _extract_skills(text, corpus_skills)
    full_name = _extract_name(lines, email)
    years_exp = _estimate_years(text)
    education_summary = _extract_snippet(lines, SECTION_PATTERNS["Education"])
    experience_summary = _extract_snippet(lines, SECTION_PATTERNS["Experience"])

    # ATS Validation Scoring (0-100)
    warnings: List[str] = []
    suggestions: List[str] = []

    # 1. Contact & Links (20)
    contact_score = 0
    if email:
        contact_score += 8
    else:
        warnings.append("No email address detected in readable text.")
        suggestions.append("Include a professional email address in plain text at the top of your CV.")
    if phone:
        contact_score += 6
    else:
        suggestions.append("Add a direct phone number in the contact header.")
    if links:
        contact_score += 6
    else:
        suggestions.append("Add LinkedIn, GitHub, or portfolio links so recruiters can inspect your work.")

    # 2. Core Resume Sections (25)
    core_sections = ["Summary", "Experience", "Education", "Skills"]
    core_hits = sum(1 for sec in core_sections if sec in detected_sections)
    extra_hits = sum(1 for sec in ["Projects", "Certifications"] if sec in detected_sections)
    sections_score = min(25, core_hits * 5 + min(extra_hits, 2) * 3 - (0 if core_hits < 4 else 1))
    if core_hits == 4 and extra_hits >= 1:
        sections_score = 25
    elif core_hits == 4:
        sections_score = 22
    for sec in core_sections:
        if sec not in detected_sections:
            suggestions.append(f"Add a clearly labeled '{sec}' section heading.")

    # 3. Impact & Action Verbs (20)
    metrics_found = len(METRIC_RE.findall(text))
    lower_words = {w.strip(".,;:!?()[]").lower() for w in words}
    verbs_found = len(lower_words & ACTION_VERBS)
    impact_score = min(10, metrics_found * 3) + min(10, verbs_found * 2)
    if metrics_found < 2:
        suggestions.append("Quantify achievements with numbers or percentages (e.g., 'Reduced API latency by 35%').")
    if verbs_found < 3:
        suggestions.append("Start bullet points with strong action verbs such as Built, Designed, Implemented, or Led.")

    # 4. Skills Density (20)
    skill_cnt = len(extracted_skills)
    if skill_cnt >= 8:
        skills_score = 20
    elif skill_cnt >= 5:
        skills_score = 16
    elif skill_cnt >= 3:
        skills_score = 11
    elif skill_cnt >= 1:
        skills_score = 6
    else:
        skills_score = 0
    if skill_cnt < 5:
        suggestions.append("List at least 5-8 concrete technical or domain skills matching target job postings.")

    # 5. Formatting & Readability Compliance (15)
    if word_count == 0:
        formatting_score = 0
        warnings.append("No extractable text found (your CV may be an image-only scan; ATS parsers require selectable text).")
    elif 200 <= word_count <= 1400:
        formatting_score = 15
    elif 80 <= word_count < 200 or 1400 < word_count <= 2200:
        formatting_score = 10
        suggestions.append("Aim for 300-1000 words so the resume is concise yet detailed enough for ATS ranking.")
    else:
        formatting_score = 5
        warnings.append(f"Detected word count ({word_count}) is outside the optimal ATS range (200-1400 words).")

    total_score = max(0, min(100, contact_score + sections_score + impact_score + skills_score + formatting_score))
    if total_score >= 80:
        grade = "EXCELLENT"
    elif total_score >= 65:
        grade = "GOOD"
    elif total_score >= 45:
        grade = "FAIR"
    else:
        grade = "NEEDS_WORK"

    return CvAnalysisResponse(
        atsScore=total_score,
        atsGrade=grade,
        source="AI_SERVICE",
        extractedData=CvExtractedData(
            fullName=full_name,
            email=email,
            phone=phone,
            links=links,
            detectedSections=detected_sections,
            extractedSkills=extracted_skills,
            yearsOfExperience=years_exp,
            educationSummary=education_summary,
            experienceSummary=experience_summary,
            wordCount=word_count,
        ),
        breakdown=CvAtsBreakdown(
            contactScore=contact_score,
            sectionsScore=sections_score,
            impactScore=impact_score,
            skillsScore=skills_score,
            formattingScore=formatting_score,
        ),
        warnings=warnings,
        suggestions=suggestions,
    )
