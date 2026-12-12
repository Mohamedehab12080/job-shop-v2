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
 * CvAtsBreakdownVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CvAtsBreakdownVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Integer contactScore;

    private Integer contactMax;

    private Integer sectionsScore;

    private Integer sectionsMax;

    private Integer impactScore;

    private Integer impactMax;

    private Integer skillsScore;

    private Integer skillsMax;

    private Integer formattingScore;

    private Integer formattingMax;

    public CvAtsBreakdownVTO contactScore(Integer contactScore) {
        this.contactScore = contactScore;
        return this;
    }

    /**
     * Get contactScore
     *
     * @return contactScore
     */

    @Schema(name = "contactScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("contactScore")
    public Integer getContactScore() {
        return contactScore;
    }

    public void setContactScore(Integer contactScore) {
        this.contactScore = contactScore;
    }

    public CvAtsBreakdownVTO contactMax(Integer contactMax) {
        this.contactMax = contactMax;
        return this;
    }

    /**
     * Get contactMax
     *
     * @return contactMax
     */

    @Schema(name = "contactMax", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("contactMax")
    public Integer getContactMax() {
        return contactMax;
    }

    public void setContactMax(Integer contactMax) {
        this.contactMax = contactMax;
    }

    public CvAtsBreakdownVTO sectionsScore(Integer sectionsScore) {
        this.sectionsScore = sectionsScore;
        return this;
    }

    /**
     * Get sectionsScore
     *
     * @return sectionsScore
     */

    @Schema(name = "sectionsScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("sectionsScore")
    public Integer getSectionsScore() {
        return sectionsScore;
    }

    public void setSectionsScore(Integer sectionsScore) {
        this.sectionsScore = sectionsScore;
    }

    public CvAtsBreakdownVTO sectionsMax(Integer sectionsMax) {
        this.sectionsMax = sectionsMax;
        return this;
    }

    /**
     * Get sectionsMax
     *
     * @return sectionsMax
     */

    @Schema(name = "sectionsMax", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("sectionsMax")
    public Integer getSectionsMax() {
        return sectionsMax;
    }

    public void setSectionsMax(Integer sectionsMax) {
        this.sectionsMax = sectionsMax;
    }

    public CvAtsBreakdownVTO impactScore(Integer impactScore) {
        this.impactScore = impactScore;
        return this;
    }

    /**
     * Get impactScore
     *
     * @return impactScore
     */

    @Schema(name = "impactScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("impactScore")
    public Integer getImpactScore() {
        return impactScore;
    }

    public void setImpactScore(Integer impactScore) {
        this.impactScore = impactScore;
    }

    public CvAtsBreakdownVTO impactMax(Integer impactMax) {
        this.impactMax = impactMax;
        return this;
    }

    /**
     * Get impactMax
     *
     * @return impactMax
     */

    @Schema(name = "impactMax", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("impactMax")
    public Integer getImpactMax() {
        return impactMax;
    }

    public void setImpactMax(Integer impactMax) {
        this.impactMax = impactMax;
    }

    public CvAtsBreakdownVTO skillsScore(Integer skillsScore) {
        this.skillsScore = skillsScore;
        return this;
    }

    /**
     * Get skillsScore
     *
     * @return skillsScore
     */

    @Schema(name = "skillsScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillsScore")
    public Integer getSkillsScore() {
        return skillsScore;
    }

    public void setSkillsScore(Integer skillsScore) {
        this.skillsScore = skillsScore;
    }

    public CvAtsBreakdownVTO skillsMax(Integer skillsMax) {
        this.skillsMax = skillsMax;
        return this;
    }

    /**
     * Get skillsMax
     *
     * @return skillsMax
     */

    @Schema(name = "skillsMax", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillsMax")
    public Integer getSkillsMax() {
        return skillsMax;
    }

    public void setSkillsMax(Integer skillsMax) {
        this.skillsMax = skillsMax;
    }

    public CvAtsBreakdownVTO formattingScore(Integer formattingScore) {
        this.formattingScore = formattingScore;
        return this;
    }

    /**
     * Get formattingScore
     *
     * @return formattingScore
     */

    @Schema(name = "formattingScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("formattingScore")
    public Integer getFormattingScore() {
        return formattingScore;
    }

    public void setFormattingScore(Integer formattingScore) {
        this.formattingScore = formattingScore;
    }

    public CvAtsBreakdownVTO formattingMax(Integer formattingMax) {
        this.formattingMax = formattingMax;
        return this;
    }

    /**
     * Get formattingMax
     *
     * @return formattingMax
     */

    @Schema(name = "formattingMax", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("formattingMax")
    public Integer getFormattingMax() {
        return formattingMax;
    }

    public void setFormattingMax(Integer formattingMax) {
        this.formattingMax = formattingMax;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CvAtsBreakdownVTO cvAtsBreakdownVTO = (CvAtsBreakdownVTO) o;
        return Objects.equals(this.contactScore, cvAtsBreakdownVTO.contactScore)
                && Objects.equals(this.contactMax, cvAtsBreakdownVTO.contactMax)
                && Objects.equals(this.sectionsScore, cvAtsBreakdownVTO.sectionsScore)
                && Objects.equals(this.sectionsMax, cvAtsBreakdownVTO.sectionsMax)
                && Objects.equals(this.impactScore, cvAtsBreakdownVTO.impactScore)
                && Objects.equals(this.impactMax, cvAtsBreakdownVTO.impactMax)
                && Objects.equals(this.skillsScore, cvAtsBreakdownVTO.skillsScore)
                && Objects.equals(this.skillsMax, cvAtsBreakdownVTO.skillsMax)
                && Objects.equals(this.formattingScore, cvAtsBreakdownVTO.formattingScore)
                && Objects.equals(this.formattingMax, cvAtsBreakdownVTO.formattingMax);
    }

    @Override
    public int hashCode() {
        return Objects.hash(contactScore, contactMax, sectionsScore, sectionsMax, impactScore, impactMax, skillsScore,
                skillsMax, formattingScore, formattingMax);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CvAtsBreakdownVTO {\n");
        sb.append("    contactScore: ").append(toIndentedString(contactScore)).append("\n");
        sb.append("    contactMax: ").append(toIndentedString(contactMax)).append("\n");
        sb.append("    sectionsScore: ").append(toIndentedString(sectionsScore)).append("\n");
        sb.append("    sectionsMax: ").append(toIndentedString(sectionsMax)).append("\n");
        sb.append("    impactScore: ").append(toIndentedString(impactScore)).append("\n");
        sb.append("    impactMax: ").append(toIndentedString(impactMax)).append("\n");
        sb.append("    skillsScore: ").append(toIndentedString(skillsScore)).append("\n");
        sb.append("    skillsMax: ").append(toIndentedString(skillsMax)).append("\n");
        sb.append("    formattingScore: ").append(toIndentedString(formattingScore)).append("\n");
        sb.append("    formattingMax: ").append(toIndentedString(formattingMax)).append("\n");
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
