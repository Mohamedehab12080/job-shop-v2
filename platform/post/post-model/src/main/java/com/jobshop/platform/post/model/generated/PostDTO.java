package com.jobshop.platform.post.model.generated;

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
 * PostDTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class PostDTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String title;

    private String description;

    private String jobRequirements;

    private String location;

    private String employmentType;

    private String experience;

    private String imageUrl;

    private Long companyFieldId;

    private Long jobTemplateId;

    @Valid
    private List<Long> skillIds = new ArrayList<>();

    @Valid
    private List<Long> qualificationIds = new ArrayList<>();

    public PostDTO title(String title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */
    @NotNull
    @Size(max = 300)
    @Schema(name = "title", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PostDTO description(String description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     *
     * @return description
     */
    @Size(max = 2000)
    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public PostDTO jobRequirements(String jobRequirements) {
        this.jobRequirements = jobRequirements;
        return this;
    }

    /**
     * Get jobRequirements
     *
     * @return jobRequirements
     */
    @Size(max = 2000)
    @Schema(name = "jobRequirements", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobRequirements")
    public String getJobRequirements() {
        return jobRequirements;
    }

    public void setJobRequirements(String jobRequirements) {
        this.jobRequirements = jobRequirements;
    }

    public PostDTO location(String location) {
        this.location = location;
        return this;
    }

    /**
     * Get location
     *
     * @return location
     */
    @Size(max = 255)
    @Schema(name = "location", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("location")
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public PostDTO employmentType(String employmentType) {
        this.employmentType = employmentType;
        return this;
    }

    /**
     * Get employmentType
     *
     * @return employmentType
     */
    @Size(max = 100)
    @Schema(name = "employmentType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employmentType")
    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public PostDTO experience(String experience) {
        this.experience = experience;
        return this;
    }

    /**
     * Get experience
     *
     * @return experience
     */
    @Size(max = 150)
    @Schema(name = "experience", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("experience")
    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public PostDTO imageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
        return this;
    }

    /**
     * Get imageUrl
     *
     * @return imageUrl
     */
    @Size(max = 500)
    @Schema(name = "imageUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("imageUrl")
    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public PostDTO companyFieldId(Long companyFieldId) {
        this.companyFieldId = companyFieldId;
        return this;
    }

    /**
     * Get companyFieldId
     *
     * @return companyFieldId
     */
    @NotNull
    @Schema(name = "companyFieldId", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("companyFieldId")
    public Long getCompanyFieldId() {
        return companyFieldId;
    }

    public void setCompanyFieldId(Long companyFieldId) {
        this.companyFieldId = companyFieldId;
    }

    public PostDTO jobTemplateId(Long jobTemplateId) {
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

    public PostDTO skillIds(List<Long> skillIds) {
        this.skillIds = skillIds;
        return this;
    }

    public PostDTO addSkillIdsItem(Long skillIdsItem) {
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

    public PostDTO qualificationIds(List<Long> qualificationIds) {
        this.qualificationIds = qualificationIds;
        return this;
    }

    public PostDTO addQualificationIdsItem(Long qualificationIdsItem) {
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
        PostDTO postDTO = (PostDTO) o;
        return Objects.equals(this.title, postDTO.title) && Objects.equals(this.description, postDTO.description)
                && Objects.equals(this.jobRequirements, postDTO.jobRequirements)
                && Objects.equals(this.location, postDTO.location)
                && Objects.equals(this.employmentType, postDTO.employmentType)
                && Objects.equals(this.experience, postDTO.experience)
                && Objects.equals(this.imageUrl, postDTO.imageUrl)
                && Objects.equals(this.companyFieldId, postDTO.companyFieldId)
                && Objects.equals(this.jobTemplateId, postDTO.jobTemplateId)
                && Objects.equals(this.skillIds, postDTO.skillIds)
                && Objects.equals(this.qualificationIds, postDTO.qualificationIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, description, jobRequirements, location, employmentType, experience, imageUrl,
                companyFieldId, jobTemplateId, skillIds, qualificationIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PostDTO {\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    jobRequirements: ").append(toIndentedString(jobRequirements)).append("\n");
        sb.append("    location: ").append(toIndentedString(location)).append("\n");
        sb.append("    employmentType: ").append(toIndentedString(employmentType)).append("\n");
        sb.append("    experience: ").append(toIndentedString(experience)).append("\n");
        sb.append("    imageUrl: ").append(toIndentedString(imageUrl)).append("\n");
        sb.append("    companyFieldId: ").append(toIndentedString(companyFieldId)).append("\n");
        sb.append("    jobTemplateId: ").append(toIndentedString(jobTemplateId)).append("\n");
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
