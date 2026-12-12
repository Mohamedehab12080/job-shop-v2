package com.jobshop.platform.matching.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.jobseeker.api.service.JobSeekerInventoryService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerInventoryVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerQualificationVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerSkillVTO;
import com.jobshop.platform.matching.api.client.AiMatchingClient;
import com.jobshop.platform.matching.api.repository.MatchAuditRepository;
import com.jobshop.platform.matching.api.service.MatchingService;
import com.jobshop.platform.matching.core.mapper.MatchingMapper;
import com.jobshop.platform.matching.model.dto.AiCareerPredictionDTO;
import com.jobshop.platform.matching.model.dto.AiMatchItemDTO;
import com.jobshop.platform.matching.model.dto.AiRecommendationDTO;
import com.jobshop.platform.matching.model.dto.MatchEvaluation;
import com.jobshop.platform.matching.model.entity.MatchAudit;
import com.jobshop.platform.matching.model.enums.MatchingErrors;
import com.jobshop.platform.matching.model.generated.AiRetrainResponseVTO;
import com.jobshop.platform.matching.model.generated.CareerRecommendationVTO;
import com.jobshop.platform.matching.model.generated.MatchedPostVTO;
import com.jobshop.platform.matching.model.generated.MatchingFeedPageVTO;
import com.jobshop.platform.matching.model.generated.MatchingRecommendationVTO;
import com.jobshop.platform.matching.model.generated.RecommendationRequest;
import com.jobshop.platform.post.api.service.PostService;
import com.jobshop.platform.post.model.generated.PostSearchPageVTO;
import com.jobshop.platform.post.model.generated.PostSearchRequest;
import com.jobshop.platform.post.model.generated.PostVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@LogClass
@RequiredArgsConstructor
public class MatchingServiceImpl implements MatchingService {

    private static final double DEFAULT_FEED_MIN_RATIO = 0.50d;
    private static final int FEED_CANDIDATE_WINDOW = 200;

    private final PostService postService;
    private final JobSeekerProfileService jobSeekerProfileService;
    private final JobSeekerInventoryService jobSeekerInventoryService;
    private final MatchAuditRepository matchAuditRepository;
    private final AiMatchingClient aiMatchingClient;
    private final MatchingMapper mapper;

    @Override
    @Transactional
    public MatchingFeedPageVTO getMatchedFeed(Integer page, Integer size) {
        int safePage = page != null && page >= 0 ? page : 0;
        int safeSize = size != null && size > 0 ? Math.min(size, 100) : 20;

        JobSeeker seeker = jobSeekerProfileService.getOrCreateCurrentJobSeeker();
        JobSeekerInventoryVTO inventory = jobSeekerInventoryService.getSkillsAndQualifications(seeker.getId());

        PostSearchPageVTO searchPage = postService.searchPosts(PostSearchRequest.builder()
                .page(0)
                .size(FEED_CANDIDATE_WINDOW)
                .build());
        List<PostVTO> candidates = searchPage != null && searchPage.getContent() != null
                ? searchPage.getContent()
                : Collections.emptyList();

        Map<Long, MatchEvaluation> deduplicated = new LinkedHashMap<>();
        for (PostVTO post : candidates) {
            if (post == null || post.getId() == null) {
                continue;
            }
            deduplicated.putIfAbsent(post.getId(), evaluateMatch(inventory, post, DEFAULT_FEED_MIN_RATIO));
        }

        List<MatchedPostVTO> ranked = deduplicated.values().stream()
                .sorted(Comparator
                        .comparingDouble(MatchEvaluation::getMatchRatio).reversed()
                        .thenComparing(Comparator.comparingInt(
                                (MatchEvaluation e) -> e.getMatchedSkills().size() + e.getMatchedQualifications().size()).reversed())
                        .thenComparing(MatchEvaluation::getPostId, Comparator.nullsLast(Comparator.reverseOrder())))
                .map(eval -> mapper.toMatchedPostVTO(eval, "DETERMINISTIC"))
                .toList();

        int total = ranked.size();
        int fromIndex = Math.min(safePage * safeSize, total);
        int toIndex = Math.min(fromIndex + safeSize, total);

        return MatchingFeedPageVTO.builder()
                .content(ranked.subList(fromIndex, toIndex))
                .totalElements((long) total)
                .page(safePage)
                .size(safeSize)
                .build();
    }

    @Override
    @Transactional(readOnly = true)
    public MatchingRecommendationVTO recommendBySkills(RecommendationRequest request) {
        List<String> cleanedSkills = normalizeInputSkills(request != null ? request.getSkills() : null);
        if (cleanedSkills.isEmpty()) {
            throw new BusinessException(MatchingErrors.INVALID_RECOMMENDATION_INPUT);
        }

        int topK = request.getTopK() != null && request.getTopK() > 0 ? request.getTopK() : 25;
        double threshold = request.getThreshold() != null && request.getThreshold() >= 0.0d
                ? request.getThreshold()
                : 0.20d;

        JobSeekerInventoryVTO syntheticInventory = buildSyntheticInventory(cleanedSkills);
        AiRecommendationDTO aiResponse = aiMatchingClient.recommend(cleanedSkills, topK, threshold);

        if (aiResponse.isFallbackUsed()) {
            List<MatchedPostVTO> fallbackPosts = buildDeterministicFallback(syntheticInventory, threshold, topK);
            return MatchingRecommendationVTO.builder()
                    .fallbackUsed(true)
                    .recommendedPosts(fallbackPosts)
                    .recommendedCareers(Collections.emptyList())
                    .rfPredictedTitles(Collections.emptyList())
                    .build();
        }

        List<Long> postIds = safeList(aiResponse.getRecommendedPosts()).stream()
                .map(item -> parseNumericId(item.getPostId()))
                .filter(Objects::nonNull)
                .distinct()
                .toList();

        Map<Long, PostVTO> hydratedPosts = postIds.isEmpty()
                ? Collections.emptyMap()
                : postService.getPostsByIds(postIds).stream()
                        .filter(p -> p.getId() != null)
                        .collect(Collectors.toMap(PostVTO::getId, p -> p, (a, b) -> a, LinkedHashMap::new));

        List<MatchedPostVTO> recommendedPosts = new ArrayList<>();
        for (AiMatchItemDTO item : safeList(aiResponse.getRecommendedPosts())) {
            Long parsedId = parseNumericId(item.getPostId());
            PostVTO hydrated = parsedId != null ? hydratedPosts.get(parsedId) : null;
            if (hydrated != null) {
                String source = item.getMatchSource() != null ? item.getMatchSource() : "HYBRID";
                recommendedPosts.add(mapper.toMatchedPostVTO(
                        evaluateMatch(syntheticInventory, hydrated, DEFAULT_FEED_MIN_RATIO),
                        source
                ));
            }
        }
        if (recommendedPosts.isEmpty()) {
            recommendedPosts = buildDeterministicFallback(syntheticInventory, threshold, topK);
        }

        List<CareerRecommendationVTO> careers = safeList(aiResponse.getRecommendedCareers()).stream()
                .map(mapper::toCareerVTO)
                .toList();

        List<String> rfTitles = safeList(aiResponse.getRfPredictedTitles()).stream()
                .map(AiCareerPredictionDTO::getJobTitle)
                .filter(title -> title != null && !title.isBlank())
                .distinct()
                .toList();

        return MatchingRecommendationVTO.builder()
                .fallbackUsed(false)
                .recommendedPosts(recommendedPosts)
                .recommendedCareers(careers)
                .rfPredictedTitles(rfTitles)
                .build();
    }

    @Override
    public AiRetrainResponseVTO retrainAiModel() {
        return mapper.toRetrainVTO(aiMatchingClient.retrain());
    }

    @Override
    public MatchEvaluation evaluateMatch(JobSeekerInventoryVTO inventory, PostVTO post, double minRatio) {
        if (post == null || post.getId() == null) {
            throw new BusinessException(MatchingErrors.POST_NOT_FOUND, post != null ? post.getId() : null);
        }

        Set<String> seekerSkills = extractNormalizedSkills(inventory);
        Set<String> seekerQualifications = extractNormalizedQualifications(inventory);

        List<String> postSkills = distinctPreservingOrder(post.getSkills());
        List<String> postQualifications = distinctPreservingOrder(post.getQualifications());

        List<String> matchedSkills = new ArrayList<>();
        List<String> remainedSkills = new ArrayList<>();
        for (String skill : postSkills) {
            if (seekerSkills.contains(normalize(skill))) {
                matchedSkills.add(skill);
            } else {
                remainedSkills.add(skill);
            }
        }

        List<String> matchedQuals = new ArrayList<>();
        List<String> remainedQuals = new ArrayList<>();
        for (String qual : postQualifications) {
            if (seekerQualifications.contains(normalize(qual))) {
                matchedQuals.add(qual);
            } else {
                remainedQuals.add(qual);
            }
        }

        int totalRequired = postSkills.size() + postQualifications.size();
        double ratio = totalRequired == 0
                ? 1.0d
                : (matchedSkills.size() + matchedQuals.size()) / (double) totalRequired;
        int percentage = (int) Math.round(ratio * 100.0d);
        boolean eligible = ratio + 1e-9 >= minRatio;

        return MatchEvaluation.builder()
                .postId(post.getId())
                .title(post.getTitle())
                .description(post.getDescription())
                .companyName(post.getCompanyName())
                .employerUserName(post.getEmployerUserName())
                .location(post.getLocation())
                .employmentType(post.getEmploymentType())
                .fieldName(post.getFieldName())
                .skills(postSkills)
                .qualifications(postQualifications)
                .matchedSkills(matchedSkills)
                .remainedSkills(remainedSkills)
                .matchedQualifications(matchedQuals)
                .remainedQualifications(remainedQuals)
                .matchRatio(ratio)
                .matchPercentage(percentage)
                .eligible(eligible)
                .build();
    }

    @Override
    @Transactional
    public MatchEvaluation evaluateMatchForCurrentSeeker(Long postId, double minRatio) {
        PostVTO post = postService.getPostsByIds(List.of(postId)).stream()
                .findFirst()
                .orElseThrow(() -> new BusinessException(MatchingErrors.POST_NOT_FOUND, postId));
        JobSeeker seeker = jobSeekerProfileService.getOrCreateCurrentJobSeeker();
        JobSeekerInventoryVTO inventory = jobSeekerInventoryService.getSkillsAndQualifications(seeker.getId());

        MatchEvaluation evaluation = evaluateMatch(inventory, post, minRatio);
        matchAuditRepository.insert(MatchAudit.builder()
                .jobSeekerId(seeker.getId())
                .postId(postId)
                .matchRatio(evaluation.getMatchRatio())
                .matchPercentage(evaluation.getMatchPercentage())
                .matchedSkills(joinTruncated(evaluation.getMatchedSkills()))
                .remainedSkills(joinTruncated(evaluation.getRemainedSkills()))
                .matchedQualifications(joinTruncated(evaluation.getMatchedQualifications()))
                .remainedQualifications(joinTruncated(evaluation.getRemainedQualifications()))
                .eligible(evaluation.isEligible())
                .createdById(seeker.getUserId())
                .build());
        return evaluation;
    }

    private List<MatchedPostVTO> buildDeterministicFallback(
            JobSeekerInventoryVTO syntheticInventory,
            double threshold,
            int topK
    ) {
        PostSearchPageVTO page = postService.searchPosts(PostSearchRequest.builder()
                .page(0)
                .size(Math.max(topK * 4, 50))
                .build());
        List<PostVTO> candidates = page != null && page.getContent() != null
                ? page.getContent()
                : Collections.emptyList();

        return candidates.stream()
                .filter(Objects::nonNull)
                .map(post -> evaluateMatch(syntheticInventory, post, DEFAULT_FEED_MIN_RATIO))
                .filter(eval -> eval.getMatchRatio() >= threshold || eval.getMatchRatio() > 0.0d)
                .sorted(Comparator.comparingDouble(MatchEvaluation::getMatchRatio).reversed()
                        .thenComparing(MatchEvaluation::getPostId, Comparator.nullsLast(Comparator.reverseOrder())))
                .limit(topK)
                .map(eval -> mapper.toMatchedPostVTO(eval, "DETERMINISTIC_FALLBACK"))
                .toList();
    }

    private JobSeekerInventoryVTO buildSyntheticInventory(List<String> skills) {
        List<JobSeekerSkillVTO> skillVtos = skills.stream()
                .map(skill -> JobSeekerSkillVTO.builder().skillTitleEn(skill).build())
                .toList();
        return JobSeekerInventoryVTO.builder()
                .skills(skillVtos)
                .qualifications(Collections.emptyList())
                .build();
    }

    private List<String> normalizeInputSkills(List<String> raw) {
        if (raw == null || raw.isEmpty()) {
            return Collections.emptyList();
        }
        Set<String> seen = new LinkedHashSet<>();
        List<String> cleaned = new ArrayList<>();
        for (String item : raw) {
            if (item == null || item.isBlank()) {
                continue;
            }
            String trimmed = item.trim();
            if (seen.add(normalize(trimmed))) {
                cleaned.add(trimmed);
            }
        }
        return cleaned;
    }

    private Set<String> extractNormalizedSkills(JobSeekerInventoryVTO inventory) {
        if (inventory == null || inventory.getSkills() == null) {
            return Collections.emptySet();
        }
        return inventory.getSkills().stream()
                .map(JobSeekerSkillVTO::getSkillTitleEn)
                .filter(s -> s != null && !s.isBlank())
                .map(this::normalize)
                .collect(Collectors.toSet());
    }

    private Set<String> extractNormalizedQualifications(JobSeekerInventoryVTO inventory) {
        if (inventory == null || inventory.getQualifications() == null) {
            return Collections.emptySet();
        }
        return inventory.getQualifications().stream()
                .map(JobSeekerQualificationVTO::getQualificationTitleEn)
                .filter(q -> q != null && !q.isBlank())
                .map(this::normalize)
                .collect(Collectors.toSet());
    }

    private List<String> distinctPreservingOrder(List<String> values) {
        if (values == null || values.isEmpty()) {
            return Collections.emptyList();
        }
        Map<String, String> unique = new LinkedHashMap<>();
        for (String val : values) {
            if (val != null && !val.isBlank()) {
                unique.putIfAbsent(normalize(val), val.trim());
            }
        }
        return new ArrayList<>(unique.values());
    }

    private String normalize(String value) {
        return value == null ? "" : value.trim().toLowerCase(Locale.ROOT);
    }

    private Long parseNumericId(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        try {
            return Long.parseLong(raw.trim());
        } catch (NumberFormatException ex) {
            return null;
        }
    }

    private String joinTruncated(List<String> items) {
        if (items == null || items.isEmpty()) {
            return "";
        }
        String joined = String.join(", ", items);
        return joined.length() > 1000 ? joined.substring(0, 1000) : joined;
    }

    private <T> List<T> safeList(List<T> items) {
        return items != null ? items : Collections.emptyList();
    }
}
