package com.jobshop.platform.catalog.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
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
 * JobTemplateVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class JobTemplateVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long fieldId;

    private TitleTO fieldTitle;

    private TitleTO title;

    private DescriptionTO description;

    @Valid
    private List<@Valid SkillVTO> skills = new ArrayList<>();

    @Valid
    private List<@Valid QualificationVTO> qualifications = new ArrayList<>();

    private Boolean isActive;

    private CreationVTO creation;

    private ModificationVTO lastModification;

    public JobTemplateVTO id(Long id) {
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

    public JobTemplateVTO fieldId(Long fieldId) {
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

    public JobTemplateVTO fieldTitle(TitleTO fieldTitle) {
        this.fieldTitle = fieldTitle;
        return this;
    }

    /**
     * Get fieldTitle
     *
     * @return fieldTitle
     */
    @Valid
    @Schema(name = "fieldTitle", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fieldTitle")
    public TitleTO getFieldTitle() {
        return fieldTitle;
    }

    public void setFieldTitle(TitleTO fieldTitle) {
        this.fieldTitle = fieldTitle;
    }

    public JobTemplateVTO title(TitleTO title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */
    @Valid
    @Schema(name = "title", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("title")
    public TitleTO getTitle() {
        return title;
    }

    public void setTitle(TitleTO title) {
        this.title = title;
    }

    public JobTemplateVTO description(DescriptionTO description) {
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

    public JobTemplateVTO skills(List<@Valid SkillVTO> skills) {
        this.skills = skills;
        return this;
    }

    public JobTemplateVTO addSkillsItem(SkillVTO skillsItem) {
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
    @Valid
    @Schema(name = "skills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skills")
    public List<@Valid SkillVTO> getSkills() {
        return skills;
    }

    public void setSkills(List<@Valid SkillVTO> skills) {
        this.skills = skills;
    }

    public JobTemplateVTO qualifications(List<@Valid QualificationVTO> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public JobTemplateVTO addQualificationsItem(QualificationVTO qualificationsItem) {
        if (this.qualifications == null) {
            this.qualifications = new ArrayList<>();
        }
        this.qualifications.add(qualificationsItem);
        return this;
    }

    /**
     * Get qualifications
     *
     * @return qualifications
     */
    @Valid
    @Schema(name = "qualifications", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualifications")
    public List<@Valid QualificationVTO> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<@Valid QualificationVTO> qualifications) {
        this.qualifications = qualifications;
    }

    public JobTemplateVTO isActive(Boolean isActive) {
        this.isActive = isActive;
        return this;
    }

    /**
     * Get isActive
     *
     * @return isActive
     */

    @Schema(name = "isActive", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("isActive")
    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public JobTemplateVTO creation(CreationVTO creation) {
        this.creation = creation;
        return this;
    }

    /**
     * Get creation
     *
     * @return creation
     */
    @Valid
    @Schema(name = "creation", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("creation")
    public CreationVTO getCreation() {
        return creation;
    }

    public void setCreation(CreationVTO creation) {
        this.creation = creation;
    }

    public JobTemplateVTO lastModification(ModificationVTO lastModification) {
        this.lastModification = lastModification;
        return this;
    }

    /**
     * Get lastModification
     *
     * @return lastModification
     */
    @Valid
    @Schema(name = "lastModification", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("lastModification")
    public ModificationVTO getLastModification() {
        return lastModification;
    }

    public void setLastModification(ModificationVTO lastModification) {
        this.lastModification = lastModification;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JobTemplateVTO jobTemplateVTO = (JobTemplateVTO) o;
        return Objects.equals(this.id, jobTemplateVTO.id) && Objects.equals(this.fieldId, jobTemplateVTO.fieldId)
                && Objects.equals(this.fieldTitle, jobTemplateVTO.fieldTitle)
                && Objects.equals(this.title, jobTemplateVTO.title)
                && Objects.equals(this.description, jobTemplateVTO.description)
                && Objects.equals(this.skills, jobTemplateVTO.skills)
                && Objects.equals(this.qualifications, jobTemplateVTO.qualifications)
                && Objects.equals(this.isActive, jobTemplateVTO.isActive)
                && Objects.equals(this.creation, jobTemplateVTO.creation)
                && Objects.equals(this.lastModification, jobTemplateVTO.lastModification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, fieldId, fieldTitle, title, description, skills, qualifications, isActive, creation,
                lastModification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class JobTemplateVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
        sb.append("    fieldTitle: ").append(toIndentedString(fieldTitle)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    qualifications: ").append(toIndentedString(qualifications)).append("\n");
        sb.append("    isActive: ").append(toIndentedString(isActive)).append("\n");
        sb.append("    creation: ").append(toIndentedString(creation)).append("\n");
        sb.append("    lastModification: ").append(toIndentedString(lastModification)).append("\n");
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
