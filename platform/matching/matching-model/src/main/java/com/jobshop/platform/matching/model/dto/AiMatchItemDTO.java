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
public class AiMatchItemDTO {
    private String postId;
    private String jobTitle;
    private String skills;
    private String rowType;
    private double similarityScore;
    private double skillCoverage;
    private double rfConfidence;
    private double hybridScore;
    private String matchSource;
    private List<String> matchedSkills;
    private List<String> missingSkills;
}
