package com.jobshop.platform.matching.model.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AiCareerPredictionDTO {
    private String jobTitle;
    private double confidence;
}
