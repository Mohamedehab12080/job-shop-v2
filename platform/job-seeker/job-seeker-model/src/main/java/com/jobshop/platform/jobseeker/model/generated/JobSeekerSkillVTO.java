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
 * JobSeekerSkillVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class JobSeekerSkillVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long skillId;

    private String skillTitleEn;

    private String skillTitleAr;

    private Integer skillLevel;

    private String skillCategory;

    private String skillDegree;

    public JobSeekerSkillVTO id(Long id) {
        this.id = id;
        return this;
    }

    /**
     * Get id
     *
     * @return id
     */

    @Schema(name = "id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("id")
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public JobSeekerSkillVTO skillId(Long skillId) {
        this.skillId = skillId;
        return this;
    }

    /**
     * Get skillId
     *
     * @return skillId
     */

    @Schema(name = "skillId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillId")
    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public JobSeekerSkillVTO skillTitleEn(String skillTitleEn) {
        this.skillTitleEn = skillTitleEn;
        return this;
    }

    /**
     * Get skillTitleEn
     *
     * @return skillTitleEn
     */

    @Schema(name = "skillTitleEn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillTitleEn")
    public String getSkillTitleEn() {
        return skillTitleEn;
    }

    public void setSkillTitleEn(String skillTitleEn) {
        this.skillTitleEn = skillTitleEn;
    }

    public JobSeekerSkillVTO skillTitleAr(String skillTitleAr) {
        this.skillTitleAr = skillTitleAr;
        return this;
    }

    /**
     * Get skillTitleAr
     *
     * @return skillTitleAr
     */

    @Schema(name = "skillTitleAr", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillTitleAr")
    public String getSkillTitleAr() {
        return skillTitleAr;
    }

    public void setSkillTitleAr(String skillTitleAr) {
        this.skillTitleAr = skillTitleAr;
    }

    public JobSeekerSkillVTO skillLevel(Integer skillLevel) {
        this.skillLevel = skillLevel;
        return this;
    }

    /**
     * Get skillLevel minimum: 1 maximum: 10
     *
     * @return skillLevel
     */
    @Min(1)
    @Max(10)
    @Schema(name = "skillLevel", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillLevel")
    public Integer getSkillLevel() {
        return skillLevel;
    }

    public void setSkillLevel(Integer skillLevel) {
        this.skillLevel = skillLevel;
    }

    public JobSeekerSkillVTO skillCategory(String skillCategory) {
        this.skillCategory = skillCategory;
        return this;
    }

    /**
     * Human-readable level category mapped from skillLevel: Beginner, Intermediate, or Advanced
     *
     * @return skillCategory
     */

    @Schema(name = "skillCategory", description = "Human-readable level category mapped from skillLevel: Beginner, Intermediate, or Advanced", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillCategory")
    public String getSkillCategory() {
        return skillCategory;
    }

    public void setSkillCategory(String skillCategory) {
        this.skillCategory = skillCategory;
    }

    public JobSeekerSkillVTO skillDegree(String skillDegree) {
        this.skillDegree = skillDegree;
        return this;
    }

    /**
     * Get skillDegree
     *
     * @return skillDegree
     */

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
        JobSeekerSkillVTO jobSeekerSkillVTO = (JobSeekerSkillVTO) o;
        return Objects.equals(this.id, jobSeekerSkillVTO.id) && Objects.equals(this.skillId, jobSeekerSkillVTO.skillId)
                && Objects.equals(this.skillTitleEn, jobSeekerSkillVTO.skillTitleEn)
                && Objects.equals(this.skillTitleAr, jobSeekerSkillVTO.skillTitleAr)
                && Objects.equals(this.skillLevel, jobSeekerSkillVTO.skillLevel)
                && Objects.equals(this.skillCategory, jobSeekerSkillVTO.skillCategory)
                && Objects.equals(this.skillDegree, jobSeekerSkillVTO.skillDegree);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, skillId, skillTitleEn, skillTitleAr, skillLevel, skillCategory, skillDegree);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class JobSeekerSkillVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    skillTitleEn: ").append(toIndentedString(skillTitleEn)).append("\n");
        sb.append("    skillTitleAr: ").append(toIndentedString(skillTitleAr)).append("\n");
        sb.append("    skillLevel: ").append(toIndentedString(skillLevel)).append("\n");
        sb.append("    skillCategory: ").append(toIndentedString(skillCategory)).append("\n");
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
