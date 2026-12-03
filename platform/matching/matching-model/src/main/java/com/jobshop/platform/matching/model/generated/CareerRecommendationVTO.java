package com.jobshop.platform.matching.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * CareerRecommendationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CareerRecommendationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String jobTitle;

    private Double hybridScore;

    private Double similarityScore;

    private Double skillCoverage;

    private Double rfConfidence;

    @Valid
    private List<String> matchedSkills = new ArrayList<>();

    @Valid
    private List<String> missingSkills = new ArrayList<>();

    public CareerRecommendationVTO jobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
        return this;
    }

    /**
     * Get jobTitle
     *
     * @return jobTitle
     */

    @Schema(name = "jobTitle", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobTitle")
    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public CareerRecommendationVTO hybridScore(Double hybridScore) {
        this.hybridScore = hybridScore;
        return this;
    }

    /**
     * Get hybridScore
     *
     * @return hybridScore
     */

    @Schema(name = "hybridScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("hybridScore")
    public Double getHybridScore() {
        return hybridScore;
    }

    public void setHybridScore(Double hybridScore) {
        this.hybridScore = hybridScore;
    }

    public CareerRecommendationVTO similarityScore(Double similarityScore) {
        this.similarityScore = similarityScore;
        return this;
    }

    /**
     * Get similarityScore
     *
     * @return similarityScore
     */

    @Schema(name = "similarityScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("similarityScore")
    public Double getSimilarityScore() {
        return similarityScore;
    }

    public void setSimilarityScore(Double similarityScore) {
        this.similarityScore = similarityScore;
    }

    public CareerRecommendationVTO skillCoverage(Double skillCoverage) {
        this.skillCoverage = skillCoverage;
        return this;
    }

    /**
     * Get skillCoverage
     *
     * @return skillCoverage
     */

    @Schema(name = "skillCoverage", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillCoverage")
    public Double getSkillCoverage() {
        return skillCoverage;
    }

    public void setSkillCoverage(Double skillCoverage) {
        this.skillCoverage = skillCoverage;
    }

    public CareerRecommendationVTO rfConfidence(Double rfConfidence) {
        this.rfConfidence = rfConfidence;
        return this;
    }

    /**
     * Get rfConfidence
     *
     * @return rfConfidence
     */

    @Schema(name = "rfConfidence", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("rfConfidence")
    public Double getRfConfidence() {
        return rfConfidence;
    }

    public void setRfConfidence(Double rfConfidence) {
        this.rfConfidence = rfConfidence;
    }

    public CareerRecommendationVTO matchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
        return this;
    }

    public CareerRecommendationVTO addMatchedSkillsItem(String matchedSkillsItem) {
        if (this.matchedSkills == null) {
            this.matchedSkills = new ArrayList<>();
        }
        this.matchedSkills.add(matchedSkillsItem);
        return this;
    }

    /**
     * Get matchedSkills
     *
     * @return matchedSkills
     */

    @Schema(name = "matchedSkills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchedSkills")
    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public CareerRecommendationVTO missingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
        return this;
    }

    public CareerRecommendationVTO addMissingSkillsItem(String missingSkillsItem) {
        if (this.missingSkills == null) {
            this.missingSkills = new ArrayList<>();
        }
        this.missingSkills.add(missingSkillsItem);
        return this;
    }

    /**
     * Get missingSkills
     *
     * @return missingSkills
     */

    @Schema(name = "missingSkills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("missingSkills")
    public List<String> getMissingSkills() {
        return missingSkills;
    }

    public void setMissingSkills(List<String> missingSkills) {
        this.missingSkills = missingSkills;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CareerRecommendationVTO careerRecommendationVTO = (CareerRecommendationVTO) o;
        return Objects.equals(this.jobTitle, careerRecommendationVTO.jobTitle)
                && Objects.equals(this.hybridScore, careerRecommendationVTO.hybridScore)
                && Objects.equals(this.similarityScore, careerRecommendationVTO.similarityScore)
                && Objects.equals(this.skillCoverage, careerRecommendationVTO.skillCoverage)
                && Objects.equals(this.rfConfidence, careerRecommendationVTO.rfConfidence)
                && Objects.equals(this.matchedSkills, careerRecommendationVTO.matchedSkills)
                && Objects.equals(this.missingSkills, careerRecommendationVTO.missingSkills);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobTitle, hybridScore, similarityScore, skillCoverage, rfConfidence, matchedSkills,
                missingSkills);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CareerRecommendationVTO {\n");
        sb.append("    jobTitle: ").append(toIndentedString(jobTitle)).append("\n");
        sb.append("    hybridScore: ").append(toIndentedString(hybridScore)).append("\n");
        sb.append("    similarityScore: ").append(toIndentedString(similarityScore)).append("\n");
        sb.append("    skillCoverage: ").append(toIndentedString(skillCoverage)).append("\n");
        sb.append("    rfConfidence: ").append(toIndentedString(rfConfidence)).append("\n");
        sb.append("    matchedSkills: ").append(toIndentedString(matchedSkills)).append("\n");
        sb.append("    missingSkills: ").append(toIndentedString(missingSkills)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces (except the first line).
     */
    private String toIndentedString(Object o) {
        if (o == null) {
            return "null";
        }
        return o.toString().replace("\n", "\n    ");
    }
}
