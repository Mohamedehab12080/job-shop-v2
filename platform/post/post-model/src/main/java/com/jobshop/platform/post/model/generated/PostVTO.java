package com.jobshop.platform.post.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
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
 * PostVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class PostVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String title;

    private String description;

    private String jobRequirements;

    private String location;

    private String employmentType;

    private String experience;

    private String imageUrl;

    private String state;

    private Long companyId;

    private String companyName;

    private Long companyProfileId;

    private Long employerId;

    private String employerUserName;

    private String employerEmail;

    private Long companyFieldId;

    private Long fieldId;

    private String fieldName;

    private Long jobTemplateId;

    private String jobTemplateName;

    @Valid
    private List<String> skills = new ArrayList<>();

    @Valid
    private List<String> qualifications = new ArrayList<>();

    private Boolean isActive;

    private Boolean isDeleted;

    private CreationVTO creation;

    private ModificationVTO lastModification;

    public PostVTO id(Long id) {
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

    public PostVTO title(String title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */

    @Schema(name = "title", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PostVTO description(String description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     *
     * @return description
     */

    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public PostVTO jobRequirements(String jobRequirements) {
        this.jobRequirements = jobRequirements;
        return this;
    }

    /**
     * Get jobRequirements
     *
     * @return jobRequirements
     */

    @Schema(name = "jobRequirements", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobRequirements")
    public String getJobRequirements() {
        return jobRequirements;
    }

    public void setJobRequirements(String jobRequirements) {
        this.jobRequirements = jobRequirements;
    }

    public PostVTO location(String location) {
        this.location = location;
        return this;
    }

    /**
     * Get location
     *
     * @return location
     */

    @Schema(name = "location", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("location")
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public PostVTO employmentType(String employmentType) {
        this.employmentType = employmentType;
        return this;
    }

    /**
     * Get employmentType
     *
     * @return employmentType
     */

    @Schema(name = "employmentType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employmentType")
    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public PostVTO experience(String experience) {
        this.experience = experience;
        return this;
    }

    /**
     * Get experience
     *
     * @return experience
     */

    @Schema(name = "experience", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("experience")
    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public PostVTO imageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    /**
     * Get imageUrl
     *
     * @return imageUrl
     */

    @Schema(name = "imageUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("imageUrl")
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public PostVTO state(String state) {
        this.state = state;
        return this;
    }

    /**
     * Get state
     *
     * @return state
     */

    @Schema(name = "state", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("state")
    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public PostVTO companyId(Long companyId) {
        this.companyId = companyId;
        return this;
    }

    /**
     * Get companyId
     *
     * @return companyId
     */

    @Schema(name = "companyId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyId")
    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public PostVTO companyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    /**
     * Get companyName
     *
     * @return companyName
     */

    @Schema(name = "companyName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyName")
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public PostVTO companyProfileId(Long companyProfileId) {
        this.companyProfileId = companyProfileId;
        return this;
    }

    /**
     * Get companyProfileId
     *
     * @return companyProfileId
     */

    @Schema(name = "companyProfileId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyProfileId")
    public Long getCompanyProfileId() {
        return companyProfileId;
    }

    public void setCompanyProfileId(Long companyProfileId) {
        this.companyProfileId = companyProfileId;
    }

    public PostVTO employerId(Long employerId) {
        this.employerId = employerId;
        return this;
    }

    /**
     * Get employerId
     *
     * @return employerId
     */

    @Schema(name = "employerId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employerId")
    public Long getEmployerId() {
        return employerId;
    }

    public void setEmployerId(Long employerId) {
        this.employerId = employerId;
    }

    public PostVTO employerUserName(String employerUserName) {
        this.employerUserName = employerUserName;
        return this;
    }

    /**
     * Get employerUserName
     *
     * @return employerUserName
     */

    @Schema(name = "employerUserName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employerUserName")
    public String getEmployerUserName() {
        return employerUserName;
    }

    public void setEmployerUserName(String employerUserName) {
        this.employerUserName = employerUserName;
    }

    public PostVTO employerEmail(String employerEmail) {
        this.employerEmail = employerEmail;
        return this;
    }

    /**
     * Get employerEmail
     *
     * @return employerEmail
     */

    @Schema(name = "employerEmail", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employerEmail")
    public String getEmployerEmail() {
        return employerEmail;
    }

    public void setEmployerEmail(String employerEmail) {
        this.employerEmail = employerEmail;
    }

    public PostVTO companyFieldId(Long companyFieldId) {
        this.companyFieldId = companyFieldId;
        return this;
    }

    /**
     * Get companyFieldId
     *
     * @return companyFieldId
     */

    @Schema(name = "companyFieldId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyFieldId")
    public Long getCompanyFieldId() {
        return companyFieldId;
    }

    public void setCompanyFieldId(Long companyFieldId) {
        this.companyFieldId = companyFieldId;
    }

    public PostVTO fieldId(Long fieldId) {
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

    public PostVTO fieldName(String fieldName) {
        this.fieldName = fieldName;
        return this;
    }

    /**
     * Get fieldName
     *
     * @return fieldName
     */

    @Schema(name = "fieldName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fieldName")
    public String getFieldName() {
        return fieldName;
    }

    public void setFieldName(String fieldName) {
        this.fieldName = fieldName;
    }

    public PostVTO jobTemplateId(Long jobTemplateId) {
        this.jobTemplateId = jobTemplateId;
        return this;
    }

    /**
     * Get jobTemplateId
     *
     * @return jobTemplateId
     */

    @Schema(name = "jobTemplateId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobTemplateId")
    public Long getJobTemplateId() {
        return jobTemplateId;
    }

    public void setJobTemplateId(Long jobTemplateId) {
        this.jobTemplateId = jobTemplateId;
    }

    public PostVTO jobTemplateName(String jobTemplateName) {
        this.jobTemplateName = jobTemplateName;
        return this;
    }

    /**
     * Get jobTemplateName
     *
     * @return jobTemplateName
     */

    @Schema(name = "jobTemplateName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobTemplateName")
    public String getJobTemplateName() {
        return jobTemplateName;
    }

    public void setJobTemplateName(String jobTemplateName) {
        this.jobTemplateName = jobTemplateName;
    }

    public PostVTO skills(List<String> skills) {
        this.skills = skills;
        return this;
    }

    public PostVTO addSkillsItem(String skillsItem) {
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

    @Schema(name = "skills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skills")
    public List<String> getSkills() {
        return skills;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public PostVTO qualifications(List<String> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public PostVTO addQualificationsItem(String qualificationsItem) {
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

    @Schema(name = "qualifications", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualifications")
    public List<String> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<String> qualifications) {
        this.qualifications = qualifications;
    }

    public PostVTO isActive(Boolean isActive) {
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

    public PostVTO isDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
        return this;
    }

    /**
     * Get isDeleted
     *
     * @return isDeleted
     */

    @Schema(name = "isDeleted", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("isDeleted")
    public Boolean getIsDeleted() {
        return isDeleted;
    }

    public void setIsDeleted(Boolean isDeleted) {
        this.isDeleted = isDeleted;
    }

    public PostVTO creation(CreationVTO creation) {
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

    public PostVTO lastModification(ModificationVTO lastModification) {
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
        PostVTO postVTO = (PostVTO) o;
        return Objects.equals(this.id, postVTO.id) && Objects.equals(this.title, postVTO.title)
                && Objects.equals(this.description, postVTO.description)
                && Objects.equals(this.jobRequirements, postVTO.jobRequirements)
                && Objects.equals(this.location, postVTO.location)
                && Objects.equals(this.employmentType, postVTO.employmentType)
                && Objects.equals(this.experience, postVTO.experience)
                && Objects.equals(this.imageUrl, postVTO.imageUrl) && Objects.equals(this.state, postVTO.state)
                && Objects.equals(this.companyId, postVTO.companyId)
                && Objects.equals(this.companyName, postVTO.companyName)
                && Objects.equals(this.companyProfileId, postVTO.companyProfileId)
                && Objects.equals(this.employerId, postVTO.employerId)
                && Objects.equals(this.employerUserName, postVTO.employerUserName)
                && Objects.equals(this.employerEmail, postVTO.employerEmail)
                && Objects.equals(this.companyFieldId, postVTO.companyFieldId)
                && Objects.equals(this.fieldId, postVTO.fieldId) && Objects.equals(this.fieldName, postVTO.fieldName)
                && Objects.equals(this.jobTemplateId, postVTO.jobTemplateId)
                && Objects.equals(this.jobTemplateName, postVTO.jobTemplateName)
                && Objects.equals(this.skills, postVTO.skills)
                && Objects.equals(this.qualifications, postVTO.qualifications)
                && Objects.equals(this.isActive, postVTO.isActive) && Objects.equals(this.isDeleted, postVTO.isDeleted)
                && Objects.equals(this.creation, postVTO.creation)
                && Objects.equals(this.lastModification, postVTO.lastModification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, jobRequirements, location, employmentType, experience, imageUrl,
                state, companyId, companyName, companyProfileId, employerId, employerUserName, employerEmail,
                companyFieldId, fieldId, fieldName, jobTemplateId, jobTemplateName, skills, qualifications, isActive,
                isDeleted, creation, lastModification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PostVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    jobRequirements: ").append(toIndentedString(jobRequirements)).append("\n");
        sb.append("    location: ").append(toIndentedString(location)).append("\n");
        sb.append("    employmentType: ").append(toIndentedString(employmentType)).append("\n");
        sb.append("    experience: ").append(toIndentedString(experience)).append("\n");
        sb.append("    imageUrl: ").append(toIndentedString(imageUrl)).append("\n");
        sb.append("    state: ").append(toIndentedString(state)).append("\n");
        sb.append("    companyId: ").append(toIndentedString(companyId)).append("\n");
        sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
        sb.append("    companyProfileId: ").append(toIndentedString(companyProfileId)).append("\n");
        sb.append("    employerId: ").append(toIndentedString(employerId)).append("\n");
        sb.append("    employerUserName: ").append(toIndentedString(employerUserName)).append("\n");
        sb.append("    employerEmail: ").append(toIndentedString(employerEmail)).append("\n");
        sb.append("    companyFieldId: ").append(toIndentedString(companyFieldId)).append("\n");
        sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
        sb.append("    fieldName: ").append(toIndentedString(fieldName)).append("\n");
        sb.append("    jobTemplateId: ").append(toIndentedString(jobTemplateId)).append("\n");
        sb.append("    jobTemplateName: ").append(toIndentedString(jobTemplateName)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    qualifications: ").append(toIndentedString(qualifications)).append("\n");
        sb.append("    isActive: ").append(toIndentedString(isActive)).append("\n");
        sb.append("    isDeleted: ").append(toIndentedString(isDeleted)).append("\n");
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
