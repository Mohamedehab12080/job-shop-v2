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
 * MatchedPostVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class MatchedPostVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long postId;

    private String title;

    private String description;

    private String companyName;

    private String employerUserName;

    private String location;

    private String employmentType;

    private String fieldName;

    @Valid
    private List<String> skills = new ArrayList<>();

    @Valid
    private List<String> qualifications = new ArrayList<>();

    private Double matchRatio;

    private Integer matchPercentage;

    private Boolean eligible;

    @Valid
    private List<String> matchedSkills = new ArrayList<>();

    @Valid
    private List<String> remainedSkills = new ArrayList<>();

    @Valid
    private List<String> matchedQualifications = new ArrayList<>();

    @Valid
    private List<String> remainedQualifications = new ArrayList<>();

    private String source;

    public MatchedPostVTO postId(Long postId) {
        this.postId = postId;
        return this;
    }

    /**
     * Get postId
     *
     * @return postId
     */

    @Schema(name = "postId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("postId")
    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public MatchedPostVTO title(String title) {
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

    public MatchedPostVTO description(String description) {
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

    public MatchedPostVTO companyName(String companyName) {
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

    public MatchedPostVTO employerUserName(String employerUserName) {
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

    public MatchedPostVTO location(String location) {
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

    public MatchedPostVTO employmentType(String employmentType) {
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

    public MatchedPostVTO fieldName(String fieldName) {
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

    public MatchedPostVTO skills(List<String> skills) {
        this.skills = skills;
        return this;
    }

    public MatchedPostVTO addSkillsItem(String skillsItem) {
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

    public MatchedPostVTO qualifications(List<String> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public MatchedPostVTO addQualificationsItem(String qualificationsItem) {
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

    public MatchedPostVTO matchRatio(Double matchRatio) {
        this.matchRatio = matchRatio;
        return this;
    }

    /**
     * Get matchRatio
     *
     * @return matchRatio
     */

    @Schema(name = "matchRatio", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchRatio")
    public Double getMatchRatio() {
        return matchRatio;
    }

    public void setMatchRatio(Double matchRatio) {
        this.matchRatio = matchRatio;
    }

    public MatchedPostVTO matchPercentage(Integer matchPercentage) {
        this.matchPercentage = matchPercentage;
        return this;
    }

    /**
     * Get matchPercentage
     *
     * @return matchPercentage
     */

    @Schema(name = "matchPercentage", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchPercentage")
    public Integer getMatchPercentage() {
        return matchPercentage;
    }

    public void setMatchPercentage(Integer matchPercentage) {
        this.matchPercentage = matchPercentage;
    }

    public MatchedPostVTO eligible(Boolean eligible) {
        this.eligible = eligible;
        return this;
    }

    /**
     * Get eligible
     *
     * @return eligible
     */

    @Schema(name = "eligible", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("eligible")
    public Boolean getEligible() {
        return eligible;
    }

    public void setEligible(Boolean eligible) {
        this.eligible = eligible;
    }

    public MatchedPostVTO matchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
        return this;
    }

    public MatchedPostVTO addMatchedSkillsItem(String matchedSkillsItem) {
        if (this.matchedSkills == null) {
            this.matchedSkills = new ArrayList<>();
        }
        this.matchedSkills.add(matchedSkillsItem);
        return this;
    }

    /**
     * Get matchedSkills
     *
     * @return matchedSkills
     */

    @Schema(name = "matchedSkills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchedSkills")
    public List<String> getMatchedSkills() {
        return matchedSkills;
    }

    public void setMatchedSkills(List<String> matchedSkills) {
        this.matchedSkills = matchedSkills;
    }

    public MatchedPostVTO remainedSkills(List<String> remainedSkills) {
        this.remainedSkills = remainedSkills;
        return this;
    }

    public MatchedPostVTO addRemainedSkillsItem(String remainedSkillsItem) {
        if (this.remainedSkills == null) {
            this.remainedSkills = new ArrayList<>();
        }
        this.remainedSkills.add(remainedSkillsItem);
        return this;
    }

    /**
     * Get remainedSkills
     *
     * @return remainedSkills
     */

    @Schema(name = "remainedSkills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("remainedSkills")
    public List<String> getRemainedSkills() {
        return remainedSkills;
    }

    public void setRemainedSkills(List<String> remainedSkills) {
        this.remainedSkills = remainedSkills;
    }

    public MatchedPostVTO matchedQualifications(List<String> matchedQualifications) {
        this.matchedQualifications = matchedQualifications;
        return this;
    }

    public MatchedPostVTO addMatchedQualificationsItem(String matchedQualificationsItem) {
        if (this.matchedQualifications == null) {
            this.matchedQualifications = new ArrayList<>();
        }
        this.matchedQualifications.add(matchedQualificationsItem);
        return this;
    }

    /**
     * Get matchedQualifications
     *
     * @return matchedQualifications
     */

    @Schema(name = "matchedQualifications", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matchedQualifications")
    public List<String> getMatchedQualifications() {
        return matchedQualifications;
    }

    public void setMatchedQualifications(List<String> matchedQualifications) {
        this.matchedQualifications = matchedQualifications;
    }

    public MatchedPostVTO remainedQualifications(List<String> remainedQualifications) {
        this.remainedQualifications = remainedQualifications;
        return this;
    }

    public MatchedPostVTO addRemainedQualificationsItem(String remainedQualificationsItem) {
        if (this.remainedQualifications == null) {
            this.remainedQualifications = new ArrayList<>();
        }
        this.remainedQualifications.add(remainedQualificationsItem);
        return this;
    }

    /**
     * Get remainedQualifications
     *
     * @return remainedQualifications
     */

    @Schema(name = "remainedQualifications", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("remainedQualifications")
    public List<String> getRemainedQualifications() {
        return remainedQualifications;
    }

    public void setRemainedQualifications(List<String> remainedQualifications) {
        this.remainedQualifications = remainedQualifications;
    }

    public MatchedPostVTO source(String source) {
        this.source = source;
        return this;
    }

    /**
     * DETERMINISTIC | HYBRID_AI | DETERMINISTIC_FALLBACK
     *
     * @return source
     */

    @Schema(name = "source", description = "DETERMINISTIC | HYBRID_AI | DETERMINISTIC_FALLBACK", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("source")
    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MatchedPostVTO matchedPostVTO = (MatchedPostVTO) o;
        return Objects.equals(this.postId, matchedPostVTO.postId) && Objects.equals(this.title, matchedPostVTO.title)
                && Objects.equals(this.description, matchedPostVTO.description)
                && Objects.equals(this.companyName, matchedPostVTO.companyName)
                && Objects.equals(this.employerUserName, matchedPostVTO.employerUserName)
                && Objects.equals(this.location, matchedPostVTO.location)
                && Objects.equals(this.employmentType, matchedPostVTO.employmentType)
                && Objects.equals(this.fieldName, matchedPostVTO.fieldName)
                && Objects.equals(this.skills, matchedPostVTO.skills)
                && Objects.equals(this.qualifications, matchedPostVTO.qualifications)
                && Objects.equals(this.matchRatio, matchedPostVTO.matchRatio)
                && Objects.equals(this.matchPercentage, matchedPostVTO.matchPercentage)
                && Objects.equals(this.eligible, matchedPostVTO.eligible)
                && Objects.equals(this.matchedSkills, matchedPostVTO.matchedSkills)
                && Objects.equals(this.remainedSkills, matchedPostVTO.remainedSkills)
                && Objects.equals(this.matchedQualifications, matchedPostVTO.matchedQualifications)
                && Objects.equals(this.remainedQualifications, matchedPostVTO.remainedQualifications)
                && Objects.equals(this.source, matchedPostVTO.source);
    }

    @Override
    public int hashCode() {
        return Objects.hash(postId, title, description, companyName, employerUserName, location, employmentType,
                fieldName, skills, qualifications, matchRatio, matchPercentage, eligible, matchedSkills, remainedSkills,
                matchedQualifications, remainedQualifications, source);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MatchedPostVTO {\n");
        sb.append("    postId: ").append(toIndentedString(postId)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
        sb.append("    employerUserName: ").append(toIndentedString(employerUserName)).append("\n");
        sb.append("    location: ").append(toIndentedString(location)).append("\n");
        sb.append("    employmentType: ").append(toIndentedString(employmentType)).append("\n");
        sb.append("    fieldName: ").append(toIndentedString(fieldName)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    qualifications: ").append(toIndentedString(qualifications)).append("\n");
        sb.append("    matchRatio: ").append(toIndentedString(matchRatio)).append("\n");
        sb.append("    matchPercentage: ").append(toIndentedString(matchPercentage)).append("\n");
        sb.append("    eligible: ").append(toIndentedString(eligible)).append("\n");
        sb.append("    matchedSkills: ").append(toIndentedString(matchedSkills)).append("\n");
        sb.append("    remainedSkills: ").append(toIndentedString(remainedSkills)).append("\n");
        sb.append("    matchedQualifications: ").append(toIndentedString(matchedQualifications)).append("\n");
        sb.append("    remainedQualifications: ").append(toIndentedString(remainedQualifications)).append("\n");
        sb.append("    source: ").append(toIndentedString(source)).append("\n");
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
