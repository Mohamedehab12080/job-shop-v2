package com.jobshop.platform.application.model.generated;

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
 * ApplicationEligibilityVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class ApplicationEligibilityVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long postId;

    private Long jobSeekerId;

    private Boolean alreadyApplied;

    private Boolean eligible;

    private Double requiredMinRatio;

    private Double matchRatio;

    private Integer matchPercentage;

    @Valid
    private List<String> matchedSkills = new ArrayList<>();

    @Valid
    private List<String> remainedSkills = new ArrayList<>();

    @Valid
    private List<String> matchedQualifications = new ArrayList<>();

    @Valid
    private List<String> remainedQualifications = new ArrayList<>();

    public ApplicationEligibilityVTO postId(Long postId) {
        this.postId = postId;
        return this;
    }

    /**
     * Get postId
     *
     * @return postId
     */

    @Schema(name = "postId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("postId")
    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public ApplicationEligibilityVTO jobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
        return this;
    }

    /**
     * Get jobSeekerId
     *
     * @return jobSeekerId
     */

    @Schema(name = "jobSeekerId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobSeekerId")
    public Long getJobSeekerId() {
        return jobSeekerId;
    }

    public void setJobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
    }

    public ApplicationEligibilityVTO alreadyApplied(Boolean alreadyApplied) {
        this.alreadyApplied = alreadyApplied;
        return this;
    }

    /**
     * Get alreadyApplied
     *
     * @return alreadyApplied
     */

    @Schema(name = "alreadyApplied", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("alreadyApplied")
    public Boolean getAlreadyApplied() {
        return alreadyApplied;
    }

    public void setAlreadyApplied(Boolean alreadyApplied) {
        this.alreadyApplied = alreadyApplied;
    }

    public ApplicationEligibilityVTO eligible(Boolean eligible) {
        this.eligible = eligible;
        return this;
    }

    /**
     * Get eligible
     *
     * @return eligible
     */

    @Schema(name = "eligible", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("eligible")
    public Boolean getEligible() {
        return eligible;
    }

    public void setEligible(Boolean eligible) {
        this.eligible = eligible;
    }

    public ApplicationEligibilityVTO requiredMinRatio(Double requiredMinRatio) {
        this.requiredMinRatio = requiredMinRatio;
        return this;
    }

    /**
     * Get requiredMinRatio
     *
     * @return requiredMinRatio
     */

    @Schema(name = "requiredMinRatio", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("requiredMinRatio")
    public Double getRequiredMinRatio() {
        return requiredMinRatio;
    }

    public void setRequiredMinRatio(Double requiredMinRatio) {
        this.requiredMinRatio = requiredMinRatio;
    }

    public ApplicationEligibilityVTO matchRatio(Double matchRatio) {
        this.matchRatio = matchRatio;
        return this;
    }

    /**
     * Get matchRatio
     *
     * @return matchRatio
     */

    @Schema(name = "matchRatio", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchRatio")
    public Double getMatchRatio() {
        return matchRatio;
    }

    public void setMatchRatio(Double matchRatio) {
        this.matchRatio = matchRatio;
    }

    public ApplicationEligibilityVTO matchPercentage(Integer matchPercentage) {
        this.matchPercentage = matchPercentage;
        return this;
    }

    /**
     * Get matchPercentage
     *
     * @return matchPercentage
     */

    @Schema(name = "matchPercentage", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchPercentage")
    public Integer getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(Integer matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public ApplicationEligibilityVTO matchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
        return this;
    }

    public ApplicationEligibilityVTO addMatchedSkillsItem(String matchedSkillsItem) {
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

    public ApplicationEligibilityVTO remainedSkills(List<String> remainedSkills) {
        this.remainedSkills = remainedSkills;
        return this;
    }

    public ApplicationEligibilityVTO addRemainedSkillsItem(String remainedSkillsItem) {
        if (this.remainedSkills == null) {
            this.remainedSkills = new ArrayList<>();
        }
        this.remainedSkills.add(remainedSkillsItem);
        return this;
    }

    /**
     * Get remainedSkills
     *
     * @return remainedSkills
     */

    @Schema(name = "remainedSkills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("remainedSkills")
    public List<String> getRemainedSkills() {
        return remainedSkills;
    }

    public void setRemainedSkills(List<String> remainedSkills) {
        this.remainedSkills = remainedSkills;
    }

    public ApplicationEligibilityVTO matchedQualifications(List<String> matchedQualifications) {
        this.matchedQualifications = matchedQualifications;
        return this;
    }

    public ApplicationEligibilityVTO addMatchedQualificationsItem(String matchedQualificationsItem) {
        if (this.matchedQualifications == null) {
            this.matchedQualifications = new ArrayList<>();
        }
        this.matchedQualifications.add(matchedQualificationsItem);
        return this;
    }

    /**
     * Get matchedQualifications
     *
     * @return matchedQualifications
     */

    @Schema(name = "matchedQualifications", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchedQualifications")
    public List<String> getMatchedQualifications() {
        return matchedQualifications;
    }

    public void setMatchedQualifications(List<String> matchedQualifications) {
        this.matchedQualifications = matchedQualifications;
    }

    public ApplicationEligibilityVTO remainedQualifications(List<String> remainedQualifications) {
        this.remainedQualifications = remainedQualifications;
        return this;
    }

    public ApplicationEligibilityVTO addRemainedQualificationsItem(String remainedQualificationsItem) {
        if (this.remainedQualifications == null) {
            this.remainedQualifications = new ArrayList<>();
        }
        this.remainedQualifications.add(remainedQualificationsItem);
        return this;
    }

    /**
     * Get remainedQualifications
     *
     * @return remainedQualifications
     */

    @Schema(name = "remainedQualifications", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("remainedQualifications")
    public List<String> getRemainedQualifications() {
        return remainedQualifications;
    }

    public void setRemainedQualifications(List<String> remainedQualifications) {
        this.remainedQualifications = remainedQualifications;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ApplicationEligibilityVTO applicationEligibilityVTO = (ApplicationEligibilityVTO) o;
        return Objects.equals(this.postId, applicationEligibilityVTO.postId)
                && Objects.equals(this.jobSeekerId, applicationEligibilityVTO.jobSeekerId)
                && Objects.equals(this.alreadyApplied, applicationEligibilityVTO.alreadyApplied)
                && Objects.equals(this.eligible, applicationEligibilityVTO.eligible)
                && Objects.equals(this.requiredMinRatio, applicationEligibilityVTO.requiredMinRatio)
                && Objects.equals(this.matchRatio, applicationEligibilityVTO.matchRatio)
                && Objects.equals(this.matchPercentage, applicationEligibilityVTO.matchPercentage)
                && Objects.equals(this.matchedSkills, applicationEligibilityVTO.matchedSkills)
                && Objects.equals(this.remainedSkills, applicationEligibilityVTO.remainedSkills)
                && Objects.equals(this.matchedQualifications, applicationEligibilityVTO.matchedQualifications)
                && Objects.equals(this.remainedQualifications, applicationEligibilityVTO.remainedQualifications);
    }

    @Override
    public int hashCode() {
        return Objects.hash(postId, jobSeekerId, alreadyApplied, eligible, requiredMinRatio, matchRatio,
                matchPercentage, matchedSkills, remainedSkills, matchedQualifications, remainedQualifications);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ApplicationEligibilityVTO {\n");
        sb.append("    postId: ").append(toIndentedString(postId)).append("\n");
        sb.append("    jobSeekerId: ").append(toIndentedString(jobSeekerId)).append("\n");
        sb.append("    alreadyApplied: ").append(toIndentedString(alreadyApplied)).append("\n");
        sb.append("    eligible: ").append(toIndentedString(eligible)).append("\n");
        sb.append("    requiredMinRatio: ").append(toIndentedString(requiredMinRatio)).append("\n");
        sb.append("    matchRatio: ").append(toIndentedString(matchRatio)).append("\n");
        sb.append("    matchPercentage: ").append(toIndentedString(matchPercentage)).append("\n");
        sb.append("    matchedSkills: ").append(toIndentedString(matchedSkills)).append("\n");
        sb.append("    remainedSkills: ").append(toIndentedString(remainedSkills)).append("\n");
        sb.append("    matchedQualifications: ").append(toIndentedString(matchedQualifications)).append("\n");
        sb.append("    remainedQualifications: ").append(toIndentedString(remainedQualifications)).append("\n");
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
