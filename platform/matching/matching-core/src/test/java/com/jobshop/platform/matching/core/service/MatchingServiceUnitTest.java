package com.jobshop.platform.matching.core.service;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.platform.jobseeker.api.service.JobSeekerInventoryService;
import com.jobshop.platform.jobseeker.api.service.JobSeekerProfileService;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerInventoryVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerQualificationVTO;
import com.jobshop.platform.jobseeker.model.generated.JobSeekerSkillVTO;
import com.jobshop.platform.matching.api.client.AiMatchingClient;
import com.jobshop.platform.matching.api.repository.MatchAuditRepository;
import com.jobshop.platform.matching.core.mapper.MatchingMapper;
import com.jobshop.platform.matching.model.dto.AiMatchItemDTO;
import com.jobshop.platform.matching.model.dto.AiRecommendationDTO;
import com.jobshop.platform.matching.model.dto.MatchEvaluation;
import com.jobshop.platform.matching.model.generated.MatchingRecommendationVTO;
import com.jobshop.platform.matching.model.generated.RecommendationRequest;
import com.jobshop.platform.post.api.service.PostService;
import com.jobshop.platform.post.model.generated.PostSearchPageVTO;
import com.jobshop.platform.post.model.generated.PostSearchRequest;
import com.jobshop.platform.post.model.generated.PostVTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyDouble;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class MatchingServiceUnitTest {

    private PostService postService;
    private JobSeekerProfileService profileService;
    private JobSeekerInventoryService inventoryService;
    private MatchAuditRepository auditRepository;
    private AiMatchingClient aiMatchingClient;
    private MatchingServiceImpl matchingService;

    @BeforeEach
    void setUp() {
        postService = mock(PostService.class);
        profileService = mock(JobSeekerProfileService.class);
        inventoryService = mock(JobSeekerInventoryService.class);
        auditRepository = mock(MatchAuditRepository.class);
        aiMatchingClient = mock(AiMatchingClient.class);
        matchingService = new MatchingServiceImpl(
                postService,
                profileService,
                inventoryService,
                auditRepository,
                aiMatchingClient,
                new MatchingMapper()
        );
    }

    @Test
    void evaluatesThesisEquation31Boundary49Vs50AndZeroRequirements() {
        PostVTO emptyReqPost = PostVTO.builder()
                .id(1L)
                .title("Open Internship")
                .skills(Collections.emptyList())
                .qualifications(Collections.emptyList())
                .build();
        JobSeekerInventoryVTO emptyInv = JobSeekerInventoryVTO.builder().build();
        MatchEvaluation openEval = matchingService.evaluateMatch(emptyInv, emptyReqPost, 0.50);
        assertEquals(1.0d, openEval.getMatchRatio(), 0.0001);
        assertEquals(100, openEval.getMatchPercentage());
        assertTrue(openEval.isEligible());

        // 2 required skills + 1 qualification = 3 items; seeker has 1 -> 1/3 = 33% (< 50%, ineligible)
        PostVTO backendPost = PostVTO.builder()
                .id(2L)
                .title("Java Backend")
                .skills(List.of("Java", "Spring Boot"))
                .qualifications(List.of("B.Sc. CS"))
                .build();
        JobSeekerInventoryVTO partialInv = JobSeekerInventoryVTO.builder()
                .skills(List.of(JobSeekerSkillVTO.builder().skillTitleEn("java").build()))
                .qualifications(Collections.emptyList())
                .build();
        MatchEvaluation belowEval = matchingService.evaluateMatch(partialInv, backendPost, 0.50);
        assertFalse(belowEval.isEligible());
        assertEquals(33, belowEval.getMatchPercentage());
        assertEquals(List.of("Java"), belowEval.getMatchedSkills());
        assertEquals(List.of("Spring Boot"), belowEval.getRemainedSkills());
        assertEquals(List.of("B.Sc. CS"), belowEval.getRemainedQualifications());

        // 2 required items; seeker has 1 -> 1/2 = 50% (eligible == true)
        PostVTO halfPost = PostVTO.builder()
                .id(3L)
                .title("DevOps")
                .skills(List.of("Docker", "Kubernetes"))
                .qualifications(Collections.emptyList())
                .build();
        JobSeekerInventoryVTO halfInv = JobSeekerInventoryVTO.builder()
                .skills(List.of(JobSeekerSkillVTO.builder().skillTitleEn("DOCKER").build()))
                .build();
        MatchEvaluation halfEval = matchingService.evaluateMatch(halfInv, halfPost, 0.50);
        assertTrue(halfEval.isEligible());
        assertEquals(50, halfEval.getMatchPercentage());
    }

    @Test
    void recommendBySkillsFallsBackToDeterministicRankingWhenAiUnavailable() {
        when(aiMatchingClient.recommend(any(), anyInt(), anyDouble())).thenReturn(
                AiRecommendationDTO.builder()
                        .fallbackUsed(true)
                        .recommendedPosts(List.of())
                        .recommendedCareers(List.of())
                        .rfPredictedTitles(List.of())
                        .build()
        );
        when(postService.searchPosts(any(PostSearchRequest.class))).thenReturn(
                PostSearchPageVTO.builder()
                        .content(List.of(
                                PostVTO.builder().id(10L).title("Java Dev").skills(List.of("Java", "SQL")).qualifications(List.of()).build(),
                                PostVTO.builder().id(11L).title("React Dev").skills(List.of("React", "TS")).qualifications(List.of()).build()
                        ))
                        .totalElements(2L)
                        .build()
        );

        MatchingRecommendationVTO rec = matchingService.recommendBySkills(
                RecommendationRequest.builder().skills(List.of("Java")).topK(10).threshold(0.2).build()
        );

        assertTrue(rec.getFallbackUsed());
        assertEquals(1, rec.getRecommendedPosts().size());
        assertEquals(10L, rec.getRecommendedPosts().get(0).getPostId());
        assertEquals("DETERMINISTIC_FALLBACK", rec.getRecommendedPosts().get(0).getSource());
        assertEquals(50, rec.getRecommendedPosts().get(0).getMatchPercentage());
    }

    @Test
    void recommendBySkillsExcludesStaleUnpersistedAiPostIdsAndFallsBackToLiveDbPosts() {
        when(aiMatchingClient.recommend(any(), anyInt(), anyDouble())).thenReturn(
                AiRecommendationDTO.builder()
                        .fallbackUsed(false)
                        .recommendedPosts(List.of(
                                AiMatchItemDTO.builder().postId("999").jobTitle("Phantom CSV Post").hybridScore(0.90).build()
                        ))
                        .recommendedCareers(List.of(
                                AiMatchItemDTO.builder().jobTitle("Backend Developer").hybridScore(0.82).matchedSkills(List.of("Java")).missingSkills(List.of()).build()
                        ))
                        .rfPredictedTitles(List.of())
                        .build()
        );
        when(postService.getPostsByIds(List.of(999L))).thenReturn(Collections.emptyList());
        when(postService.searchPosts(any(PostSearchRequest.class))).thenReturn(
                PostSearchPageVTO.builder()
                        .content(List.of(
                                PostVTO.builder().id(42L).title("Real DB Java Role").skills(List.of("Java")).qualifications(List.of()).build()
                        ))
                        .totalElements(1L)
                        .build()
        );

        MatchingRecommendationVTO rec = matchingService.recommendBySkills(
                RecommendationRequest.builder().skills(List.of("Java")).topK(10).threshold(0.2).build()
        );

        assertFalse(rec.getFallbackUsed());
        assertEquals(1, rec.getRecommendedPosts().size());
        assertEquals(42L, rec.getRecommendedPosts().get(0).getPostId());
        assertEquals(1, rec.getRecommendedCareers().size());
    }

    @Test
    void recommendBySkillsRejectsBlankSkillsWith400() {
        BusinessException ex = assertThrows(BusinessException.class, () ->
                matchingService.recommendBySkills(RecommendationRequest.builder().skills(List.of("   ")).build()));
        assertEquals(400, ex.getError().httpStatusCode());
    }
}
