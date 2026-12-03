package com.jobshop.platform.matching.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiRecommendationDTO {
    private boolean fallbackUsed;
    private List<AiMatchItemDTO> recommendedPosts;
    private List<AiMatchItemDTO> recommendedCareers;
    private List<AiCareerPredictionDTO> rfPredictedTitles;
}
