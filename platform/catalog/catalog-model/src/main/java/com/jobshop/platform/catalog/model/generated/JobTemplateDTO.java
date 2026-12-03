package com.jobshop.platform.catalog.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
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
 * JobTemplateDTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class JobTemplateDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long fieldId;

    private TitleTO title;

    private DescriptionTO description;

    @Valid
    private List<Long> skillIds = new ArrayList<>();

    @Valid
    private List<Long> qualificationIds = new ArrayList<>();

    public JobTemplateDTO fieldId(Long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    /**
     * Get fieldId
     *
     * @return fieldId
     */

    @Schema(name = "fieldId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fieldId")
    public Long getFieldId() {
        return fieldId;
    }

    public void setFieldId(Long fieldId) {
        this.fieldId = fieldId;
    }

    public JobTemplateDTO title(TitleTO title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */
    @NotNull
    @Valid
    @Schema(name = "title", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("title")
    public TitleTO getTitle() {
        return title;
    }

    public void setTitle(TitleTO title) {
        this.title = title;
    }

    public JobTemplateDTO description(DescriptionTO description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     *
     * @return description
     */
    @Valid
    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public DescriptionTO getDescription() {
        return description;
    }

    public void setDescription(DescriptionTO description) {
        this.description = description;
    }

    public JobTemplateDTO skillIds(List<Long> skillIds) {
        this.skillIds = skillIds;
        return this;
    }

    public JobTemplateDTO addSkillIdsItem(Long skillIdsItem) {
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

    public JobTemplateDTO qualificationIds(List<Long> qualificationIds) {
        this.qualificationIds = qualificationIds;
        return this;
    }

    public JobTemplateDTO addQualificationIdsItem(Long qualificationIdsItem) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JobTemplateDTO jobTemplateDTO = (JobTemplateDTO) o;
        return Objects.equals(this.fieldId, jobTemplateDTO.fieldId) && Objects.equals(this.title, jobTemplateDTO.title)
                && Objects.equals(this.description, jobTemplateDTO.description)
                && Objects.equals(this.skillIds, jobTemplateDTO.skillIds)
                && Objects.equals(this.qualificationIds, jobTemplateDTO.qualificationIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fieldId, title, description, skillIds, qualificationIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class JobTemplateDTO {\n");
        sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    skillIds: ").append(toIndentedString(skillIds)).append("\n");
        sb.append("    qualificationIds: ").append(toIndentedString(qualificationIds)).append("\n");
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
