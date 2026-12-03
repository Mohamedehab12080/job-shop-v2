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
 * RecommendationRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class RecommendationRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @Valid
    private List<String> skills = new ArrayList<>();

    private Integer topK = 25;

    private Double threshold = 0.2d;

    public RecommendationRequest skills(List<String> skills) {
        this.skills = skills;
        return this;
    }

    public RecommendationRequest addSkillsItem(String skillsItem) {
        if (this.skills == null) {
            this.skills = new ArrayList<>();
        }
        this.skills.add(skillsItem);
        return this;
    }

    /**
     * Get skills
     *
     * @return skills
     */
    @NotNull
    @Schema(name = "skills", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("skills")
    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public RecommendationRequest topK(Integer topK) {
        this.topK = topK;
        return this;
    }

    /**
     * Get topK
     *
     * @return topK
     */

    @Schema(name = "topK", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("topK")
    public Integer getTopK() {
        return topK;
    }

    public void setTopK(Integer topK) {
        this.topK = topK;
    }

    public RecommendationRequest threshold(Double threshold) {
        this.threshold = threshold;
        return this;
    }

    /**
     * Get threshold
     *
     * @return threshold
     */

    @Schema(name = "threshold", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("threshold")
    public Double getThreshold() {
        return threshold;
    }

    public void setThreshold(Double threshold) {
        this.threshold = threshold;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RecommendationRequest recommendationRequest = (RecommendationRequest) o;
        return Objects.equals(this.skills, recommendationRequest.skills)
                && Objects.equals(this.topK, recommendationRequest.topK)
                && Objects.equals(this.threshold, recommendationRequest.threshold);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skills, topK, threshold);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RecommendationRequest {\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    topK: ").append(toIndentedString(topK)).append("\n");
        sb.append("    threshold: ").append(toIndentedString(threshold)).append("\n");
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
