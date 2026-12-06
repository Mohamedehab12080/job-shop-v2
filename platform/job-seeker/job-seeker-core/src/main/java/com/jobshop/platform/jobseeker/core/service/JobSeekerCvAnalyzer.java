package com.jobshop.platform.jobseeker.core.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.jobshop.platform.jobseeker.model.generated.CvAnalysisVTO;
import com.jobshop.platform.jobseeker.model.generated.CvAtsBreakdownVTO;
import com.jobshop.platform.jobseeker.model.generated.CvExtractedDataVTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Extracts structured resume fields and computes an ATS validation score by delegating
 * to {@code ai-service} ({@code /v1/cv/analyze}), falling back to deterministic local parsing
 * when the Python sidecar is unavailable.
 */
@Slf4j
@Component
public class JobSeekerCvAnalyzer {

    private static final Pattern EMAIL_RE = Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");
    private static final Pattern PHONE_RE = Pattern.compile("(?:\\+?\\d[\\d\\s\\-().]{7,}\\d)");
    private static final Pattern LINK_RE = Pattern.compile("(?:https?://)?(?:www\\.)?(?:linkedin\\.com/\\S+|github\\.com/\\S+)", Pattern.CASE_INSENSITIVE);
    private static final Pattern METRIC_RE = Pattern.compile("(?:\\b\\d+(?:\\.\\d+)?%|\\$\\d[\\d,.]*|\\b\\d{2,}\\+?\\s*(?:users|clients|requests|projects|ms)\\b)", Pattern.CASE_INSENSITIVE);
    private static final Set<String> KNOWN_SKILLS = Set.of(
            "Java", "Spring Boot", "Python", "FastAPI", "React", "JavaScript", "TypeScript",
            "SQL", "MySQL", "PostgreSQL", "Docker", "Kubernetes", "AWS", "Git", "REST API",
            "Microservices", "Machine Learning", "HTML", "CSS", "Node.js", "Hibernate", "JPA"
    );

    private final RestClient restClient;
    private final ObjectMapper objectMapper;

    public JobSeekerCvAnalyzer(
            @Value("${jobshop.platform.matching.ai.base-url:http://localhost:5000}") String aiBaseUrl,
            ObjectMapper objectMapper
    ) {
        SimpleClientHttpRequestFactory factory = new SimpleClientHttpRequestFactory();
        factory.setConnectTimeout(3000);
        factory.setReadTimeout(8000);
        this.restClient = RestClient.builder()
                .baseUrl(aiBaseUrl)
                .requestFactory(factory)
                .build();
        this.objectMapper = objectMapper;
    }

    public CvAnalysisVTO analyze(Long cvId, String fileName, String contentType, byte[] rawBytes) {
        String encoded = Base64.getEncoder().encodeToString(rawBytes != null ? rawBytes : new byte[0]);
        try {
            Map<String, Object> body = Map.of(
                    "fileName", fileName != null ? fileName : "resume.pdf",
                    "contentType", contentType != null ? contentType : "application/pdf",
                    "contentBase64", encoded
            );
            CvAnalysisVTO aiResult = restClient.post()
                    .uri("/v1/cv/analyze")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(CvAnalysisVTO.class);
            if (aiResult != null) {
                aiResult.setCvId(cvId);
                if (aiResult.getAnalyzedOn() == null) {
                    aiResult.setAnalyzedOn(LocalDateTime.now());
                }
                return aiResult;
            }
        } catch (Exception ex) {
            log.warn("AI CV analyzer unreachable ({}); using deterministic Java fallback", ex.getMessage());
        }
        return deterministicFallback(cvId, rawBytes);
    }

    public String serialize(CvAnalysisVTO analysis) {
        if (analysis == null) {
            return null;
        }
        try {
            return objectMapper.writeValueAsString(analysis);
        } catch (Exception ex) {
            log.warn("Could not serialize CV analysis JSON: {}", ex.getMessage());
            return null;
        }
    }

    private CvAnalysisVTO deterministicFallback(Long cvId, byte[] rawBytes) {
        String text = rawBytes == null ? "" : new String(rawBytes, StandardCharsets.UTF_8);
        String lower = text.toLowerCase(Locale.ROOT);

        Matcher emailMatcher = EMAIL_RE.matcher(text);
        String email = emailMatcher.find() ? emailMatcher.group() : null;

        Matcher phoneMatcher = PHONE_RE.matcher(text);
        String phone = phoneMatcher.find() ? phoneMatcher.group().trim() : null;

        List<String> links = new ArrayList<>();
        Matcher linkMatcher = LINK_RE.matcher(text);
        while (linkMatcher.find() && links.size() < 5) {
            links.add(linkMatcher.group());
        }

        List<String> sections = new ArrayList<>();
        if (lower.contains("summary") || lower.contains("objective")) sections.add("Summary");
        if (lower.contains("experience") || lower.contains("employment")) sections.add("Experience");
        if (lower.contains("education") || lower.contains("university") || lower.contains("degree")) sections.add("Education");
        if (lower.contains("skill") || lower.contains("technologies")) sections.add("Skills");

        List<String> skills = KNOWN_SKILLS.stream()
                .filter(s -> lower.contains(s.toLowerCase(Locale.ROOT)))
                .sorted()
                .toList();

        int words = text.isBlank() ? 0 : text.trim().split("\\s+").length;
        int contactScore = (email != null ? 8 : 0) + (phone != null ? 6 : 0) + (!links.isEmpty() ? 6 : 0);
        int sectionsScore = Math.min(25, sections.size() * 6);
        int metricsCount = 0;
        Matcher metricMatcher = METRIC_RE.matcher(text);
        while (metricMatcher.find()) metricsCount++;
        int impactScore = Math.min(20, metricsCount * 4 + (lower.contains("built") || lower.contains("developed") ? 6 : 0));
        int skillsScore = Math.min(20, skills.size() * 3);
        int formattingScore = words == 0 ? 0 : (words >= 80 ? 15 : 8);
        int total = Math.min(100, contactScore + sectionsScore + impactScore + skillsScore + formattingScore);
        String grade = total >= 80 ? "EXCELLENT" : total >= 65 ? "GOOD" : total >= 45 ? "FAIR" : "NEEDS_WORK";

        List<String> warnings = new ArrayList<>();
        List<String> suggestions = new ArrayList<>();
        if (email == null) warnings.add("No plain-text email address detected.");
        if (sections.size() < 3) suggestions.add("Include standard Summary, Experience, Education, and Skills headings.");
        if (skills.size() < 5) suggestions.add("List key technical and domain skills explicitly.");
        if (metricsCount < 1) suggestions.add("Quantify impact with numbers or percentages.");

        return CvAnalysisVTO.builder()
                .cvId(cvId)
                .atsScore(total)
                .atsGrade(grade)
                .source("JAVA_FALLBACK")
                .extractedData(CvExtractedDataVTO.builder()
                        .email(email)
                        .phone(phone)
                        .links(links)
                        .detectedSections(sections)
                        .extractedSkills(skills)
                        .wordCount(words)
                        .build())
                .breakdown(CvAtsBreakdownVTO.builder()
                        .contactScore(contactScore).contactMax(20)
                        .sectionsScore(sectionsScore).sectionsMax(25)
                        .impactScore(impactScore).impactMax(20)
                        .skillsScore(skillsScore).skillsMax(20)
                        .formattingScore(formattingScore).formattingMax(15)
                        .build())
                .warnings(warnings)
                .suggestions(suggestions)
                .analyzedOn(LocalDateTime.now())
                .build();
    }
}
