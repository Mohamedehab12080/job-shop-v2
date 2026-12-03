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
public class MatchEvaluation {
    private Long postId;
    private String title;
    private String description;
    private String companyName;
    private String employerUserName;
    private String location;
    private String employmentType;
    private String fieldName;
    private List<String> skills;
    private List<String> qualifications;
    private List<String> matchedSkills;
    private List<String> remainedSkills;
    private List<String> matchedQualifications;
    private List<String> remainedQualifications;
    private double matchRatio;
    private int matchPercentage;
    private boolean eligible;
}
