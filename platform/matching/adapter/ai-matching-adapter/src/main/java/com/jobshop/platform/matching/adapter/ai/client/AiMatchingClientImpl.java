package com.jobshop.platform.matching.adapter.ai.client;

import com.jobshop.lib.common.model.exception.BusinessException;
import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.matching.adapter.ai.config.MatchingAiProperties;
import com.jobshop.platform.matching.api.client.AiMatchingClient;
import com.jobshop.platform.matching.model.dto.AiCareerPredictionDTO;
import com.jobshop.platform.matching.model.dto.AiMatchItemDTO;
import com.jobshop.platform.matching.model.dto.AiRecommendationDTO;
import com.jobshop.platform.matching.model.dto.AiRetrainDTO;
import com.jobshop.platform.matching.model.enums.MatchingErrors;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.util.Collections;
import java.util.List;
import java.util.Map;

@Slf4j
@Component
@LogClass
@RequiredArgsConstructor
public class AiMatchingClientImpl implements AiMatchingClient {

    @Qualifier("matchingAiRestClient")
    private final RestClient restClient;
    private final MatchingAiProperties properties;

    @Override
    public AiRecommendationDTO recommend(List<String> skills, int topK, double threshold) {
        Map<String, Object> body = Map.of(
                "skills", skills != null ? skills : Collections.emptyList(),
                "topK", topK,
                "threshold", threshold,
                "rowType", "ALL"
        );
        try {
            AiV1RecommendationPayload response = restClient.post()
                    .uri("/v1/recommendations")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(body)
                    .retrieve()
                    .body(AiV1RecommendationPayload.class);
            if (response == null) {
                return emptyFallback();
            }
            return AiRecommendationDTO.builder()
                    .fallbackUsed(false)
                    .recommendedPosts(safeList(response.recommendedPosts()))
                    .recommendedCareers(safeList(response.recommendedCareers()))
                    .rfPredictedTitles(safeList(response.rfPredictedTitles()))
                    .build();
        } catch (Exception ex) {
            if (!properties.isFallbackEnabled()) {
                throw new BusinessException(ex, MatchingErrors.AI_SERVICE_UNAVAILABLE);
            }
            log.warn("AI service /v1/recommendations call failed ({}); falling back to deterministic matching",
                    ex.getMessage());
            return emptyFallback();
        }
    }

    @Override
    public AiRetrainDTO retrain() {
        try {
            AiRetrainDTO response = restClient.post()
                    .uri("/train-model")
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of())
                    .retrieve()
                    .body(AiRetrainDTO.class);
            if (response == null) {
                throw new BusinessException(MatchingErrors.AI_SERVICE_UNAVAILABLE);
            }
            return response;
        } catch (BusinessException ex) {
            throw ex;
        } catch (Exception ex) {
            throw new BusinessException(ex, MatchingErrors.AI_SERVICE_UNAVAILABLE);
        }
    }

    @Override
    public void syncPublishedPost(Long postId, String jobTitle, List<String> skills) {
        Map<String, Object> body = Map.of(
                "postId", postId,
                "jobTitle", jobTitle != null ? jobTitle : "",
                "skills", skills != null ? skills : Collections.emptyList()
        );
        restClient.post()
                .uri("/corpus/posts")
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .toBodilessEntity();
    }

    @Override
    public void syncDeletedPost(Long postId) {
        restClient.delete()
                .uri("/corpus/posts/{postId}", postId)
                .retrieve()
                .toBodilessEntity();
    }

    private AiRecommendationDTO emptyFallback() {
        return AiRecommendationDTO.builder()
                .fallbackUsed(true)
                .recommendedPosts(Collections.emptyList())
                .recommendedCareers(Collections.emptyList())
                .rfPredictedTitles(Collections.emptyList())
                .build();
    }

    private <T> List<T> safeList(List<T> list) {
        return list != null ? list : Collections.emptyList();
    }

    private record AiV1RecommendationPayload(
            List<AiMatchItemDTO> recommendedPosts,
            List<AiMatchItemDTO> recommendedCareers,
            List<AiCareerPredictionDTO> rfPredictedTitles
    ) {
    }
}
