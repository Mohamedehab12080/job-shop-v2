package com.jobshop.platform.matching.api.client;

import com.jobshop.platform.matching.model.dto.AiRecommendationDTO;
import com.jobshop.platform.matching.model.dto.AiRetrainDTO;

import java.util.List;

public interface AiMatchingClient {
    AiRecommendationDTO recommend(List<String> skills, int topK, double threshold);

    AiRetrainDTO retrain();

    void syncPublishedPost(Long postId, String jobTitle, List<String> skills);

    void syncDeletedPost(Long postId);
}
