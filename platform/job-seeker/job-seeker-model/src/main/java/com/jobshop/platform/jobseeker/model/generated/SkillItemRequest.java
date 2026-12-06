package com.jobshop.platform.jobseeker.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * SkillItemRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class SkillItemRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long skillId;

    private Integer skillLevel;

    private String skillDegree;

    public SkillItemRequest skillId(Long skillId) {
        this.skillId = skillId;
        return this;
    }

    /**
     * Get skillId
     *
     * @return skillId
     */
    @NotNull
    @Schema(name = "skillId", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("skillId")
    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public SkillItemRequest skillLevel(Integer skillLevel) {
        this.skillLevel = skillLevel;
        return this;
    }

    /**
     * Proficiency score from 1 to 10 (1-3 Beginner, 4-7 Intermediate, 8-10 Advanced) minimum: 1 maximum: 10
     *
     * @return skillLevel
     */
    @Min(1)
    @Max(10)
    @Schema(name = "skillLevel", description = "Proficiency score from 1 to 10 (1-3 Beginner, 4-7 Intermediate, 8-10 Advanced)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillLevel")
    public Integer getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(Integer skillLevel) {
        this.skillLevel = skillLevel;
    }

    public SkillItemRequest skillDegree(String skillDegree) {
        this.skillDegree = skillDegree;
        return this;
    }

    /**
     * Get skillDegree
     *
     * @return skillDegree
     */
    @Size(max = 50)
    @Schema(name = "skillDegree", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillDegree")
    public String getSkillDegree() {
        return skillDegree;
    }

    public void setSkillDegree(String skillDegree) {
        this.skillDegree = skillDegree;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        SkillItemRequest skillItemRequest = (SkillItemRequest) o;
        return Objects.equals(this.skillId, skillItemRequest.skillId)
                && Objects.equals(this.skillLevel, skillItemRequest.skillLevel)
                && Objects.equals(this.skillDegree, skillItemRequest.skillDegree);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skillId, skillLevel, skillDegree);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SkillItemRequest {\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    skillLevel: ").append(toIndentedString(skillLevel)).append("\n");
        sb.append("    skillDegree: ").append(toIndentedString(skillDegree)).append("\n");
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
