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
 * UpdateCompanyFieldRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class UpdateCompanyFieldRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @Valid
    private List<Long> skillIds = new ArrayList<>();

    @Valid
    private List<Long> qualificationIds = new ArrayList<>();

    @Valid
    private List<Long> jobTemplateIds = new ArrayList<>();

    public UpdateCompanyFieldRequest skillIds(List<Long> skillIds) {
        this.skillIds = skillIds;
        return this;
    }

    public UpdateCompanyFieldRequest addSkillIdsItem(Long skillIdsItem) {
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

    public UpdateCompanyFieldRequest qualificationIds(List<Long> qualificationIds) {
        this.qualificationIds = qualificationIds;
        return this;
    }

    public UpdateCompanyFieldRequest addQualificationIdsItem(Long qualificationIdsItem) {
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

    public UpdateCompanyFieldRequest jobTemplateIds(List<Long> jobTemplateIds) {
        this.jobTemplateIds = jobTemplateIds;
        return this;
    }

    public UpdateCompanyFieldRequest addJobTemplateIdsItem(Long jobTemplateIdsItem) {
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
        UpdateCompanyFieldRequest updateCompanyFieldRequest = (UpdateCompanyFieldRequest) o;
        return Objects.equals(this.skillIds, updateCompanyFieldRequest.skillIds)
                && Objects.equals(this.qualificationIds, updateCompanyFieldRequest.qualificationIds)
                && Objects.equals(this.jobTemplateIds, updateCompanyFieldRequest.jobTemplateIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skillIds, qualificationIds, jobTemplateIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCompanyFieldRequest {\n");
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
