package com.jobshop.platform.company.model.generated;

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
 * CreateCompanyFieldRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CreateCompanyFieldRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long fieldId;

    @Valid
    private List<Long> skillIds = new ArrayList<>();

    @Valid
    private List<Long> qualificationIds = new ArrayList<>();

    @Valid
    private List<Long> jobTemplateIds = new ArrayList<>();

    public CreateCompanyFieldRequest fieldId(Long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    /**
     * Get fieldId
     *
     * @return fieldId
     */
    @NotNull
    @Schema(name = "fieldId", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("fieldId")
    public Long getFieldId() {
        return fieldId;
    }

    public void setFieldId(Long fieldId) {
        this.fieldId = fieldId;
    }

    public CreateCompanyFieldRequest skillIds(List<Long> skillIds) {
        this.skillIds = skillIds;
        return this;
    }

    public CreateCompanyFieldRequest addSkillIdsItem(Long skillIdsItem) {
        if (this.skillIds == null) {
            this.skillIds = new ArrayList<>();
        }
        this.skillIds.add(skillIdsItem);
        return this;
    }

    /**
     * Get skillIds
     *
     * @return skillIds
     */

    @Schema(name = "skillIds", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillIds")
    public List<Long> getSkillIds() {
        return skillIds;
    }

    public void setSkillIds(List<Long> skillIds) {
        this.skillIds = skillIds;
    }

    public CreateCompanyFieldRequest qualificationIds(List<Long> qualificationIds) {
        this.qualificationIds = qualificationIds;
        return this;
    }

    public CreateCompanyFieldRequest addQualificationIdsItem(Long qualificationIdsItem) {
        if (this.qualificationIds == null) {
            this.qualificationIds = new ArrayList<>();
        }
        this.qualificationIds.add(qualificationIdsItem);
        return this;
    }

    /**
     * Get qualificationIds
     *
     * @return qualificationIds
     */

    @Schema(name = "qualificationIds", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualificationIds")
    public List<Long> getQualificationIds() {
        return qualificationIds;
    }

    public void setQualificationIds(List<Long> qualificationIds) {
        this.qualificationIds = qualificationIds;
    }

    public CreateCompanyFieldRequest jobTemplateIds(List<Long> jobTemplateIds) {
        this.jobTemplateIds = jobTemplateIds;
        return this;
    }

    public CreateCompanyFieldRequest addJobTemplateIdsItem(Long jobTemplateIdsItem) {
        if (this.jobTemplateIds == null) {
            this.jobTemplateIds = new ArrayList<>();
        }
        this.jobTemplateIds.add(jobTemplateIdsItem);
        return this;
    }

    /**
     * Get jobTemplateIds
     *
     * @return jobTemplateIds
     */

    @Schema(name = "jobTemplateIds", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobTemplateIds")
    public List<Long> getJobTemplateIds() {
        return jobTemplateIds;
    }

    public void setJobTemplateIds(List<Long> jobTemplateIds) {
        this.jobTemplateIds = jobTemplateIds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CreateCompanyFieldRequest createCompanyFieldRequest = (CreateCompanyFieldRequest) o;
        return Objects.equals(this.fieldId, createCompanyFieldRequest.fieldId)
                && Objects.equals(this.skillIds, createCompanyFieldRequest.skillIds)
                && Objects.equals(this.qualificationIds, createCompanyFieldRequest.qualificationIds)
                && Objects.equals(this.jobTemplateIds, createCompanyFieldRequest.jobTemplateIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fieldId, skillIds, qualificationIds, jobTemplateIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CreateCompanyFieldRequest {\n");
        sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
        sb.append("    skillIds: ").append(toIndentedString(skillIds)).append("\n");
        sb.append("    qualificationIds: ").append(toIndentedString(qualificationIds)).append("\n");
        sb.append("    jobTemplateIds: ").append(toIndentedString(jobTemplateIds)).append("\n");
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
