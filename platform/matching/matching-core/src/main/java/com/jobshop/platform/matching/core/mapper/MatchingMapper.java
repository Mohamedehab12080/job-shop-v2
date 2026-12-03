package com.jobshop.platform.matching.core.mapper;

import com.jobshop.platform.matching.model.dto.AiCareerPredictionDTO;
import com.jobshop.platform.matching.model.dto.AiMatchItemDTO;
import com.jobshop.platform.matching.model.dto.AiRetrainDTO;
import com.jobshop.platform.matching.model.dto.MatchEvaluation;
import com.jobshop.platform.matching.model.generated.AiRetrainResponseVTO;
import com.jobshop.platform.matching.model.generated.CareerRecommendationVTO;
import com.jobshop.platform.matching.model.generated.MatchedPostVTO;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;

@Component
public class MatchingMapper {

    public MatchedPostVTO toMatchedPostVTO(MatchEvaluation eval, String source) {
        return MatchedPostVTO.builder()
                .postId(eval.getPostId())
                .title(eval.getTitle())
                .description(eval.getDescription())
                .companyName(eval.getCompanyName())
                .employerUserName(eval.getEmployerUserName())
                .location(eval.getLocation())
                .employmentType(eval.getEmploymentType())
                .fieldName(eval.getFieldName())
                .skills(safeList(eval.getSkills()))
                .qualifications(safeList(eval.getQualifications()))
                .matchRatio(eval.getMatchRatio())
                .matchPercentage(eval.getMatchPercentage())
                .eligible(eval.isEligible())
                .matchedSkills(safeList(eval.getMatchedSkills()))
                .remainedSkills(safeList(eval.getRemainedSkills()))
                .matchedQualifications(safeList(eval.getMatchedQualifications()))
                .remainedQualifications(safeList(eval.getRemainedQualifications()))
                .source(source)
                .build();
    }

    public MatchedPostVTO toMatchedPostFromAiItem(AiMatchItemDTO item, Long parsedPostId) {
        double ratio = Math.max(0.0d, Math.min(1.0d, item.getHybridScore()));
        return MatchedPostVTO.builder()
                .postId(parsedPostId)
                .title(item.getJobTitle())
                .skills(Collections.emptyList())
                .qualifications(Collections.emptyList())
                .matchRatio(ratio)
                .matchPercentage((int) Math.round(ratio * 100.0d))
                .eligible(ratio + 1e-9 >= 0.50d)
                .matchedSkills(safeList(item.getMatchedSkills()))
                .remainedSkills(safeList(item.getMissingSkills()))
                .matchedQualifications(Collections.emptyList())
                .remainedQualifications(Collections.emptyList())
                .source(item.getMatchSource() != null ? item.getMatchSource() : "HYBRID")
                .build();
    }

    public CareerRecommendationVTO toCareerVTO(AiMatchItemDTO item) {
        return CareerRecommendationVTO.builder()
                .jobTitle(item.getJobTitle())
                .hybridScore(item.getHybridScore())
                .similarityScore(item.getSimilarityScore())
                .skillCoverage(item.getSkillCoverage())
                .rfConfidence(item.getRfConfidence())
                .matchedSkills(safeList(item.getMatchedSkills()))
                .missingSkills(safeList(item.getMissingSkills()))
                .build();
    }

    public String toRfTitle(AiCareerPredictionDTO prediction) {
        return prediction != null ? prediction.getJobTitle() : null;
    }

    public AiRetrainResponseVTO toRetrainVTO(AiRetrainDTO dto) {
        return AiRetrainResponseVTO.builder()
                .status(dto.getStatus())
                .accuracy(dto.getAccuracy())
                .corpusSize(dto.getNumSamples())
                .build();
    }

    private <T> List<T> safeList(List<T> items) {
        return items != null ? items : Collections.emptyList();
    }
}
