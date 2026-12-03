package com.jobshop.platform.application.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.validator.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * ApplicationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class ApplicationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long jobSeekerId;

    private Long postId;

    private String postTitle;

    private String companyName;

    private String status;

    private String experience;

    private Double matchRatio;

    private Integer matchPercentage;

    @Valid
    private List<String> remainedSkills = new ArrayList<>();

    @Valid
    private List<String> remainedQualifications = new ArrayList<>();

    @Valid
    private List<@Valid ApplicationSkillVTO> skills = new ArrayList<>();

    @Valid
    private List<@Valid ApplicationQualificationVTO> qualifications = new ArrayList<>();

    private String attachedCvFileName;

    private String attachedCvFid;

    private Long decidedByUserId;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime decidedOn;

    private CreationVTO creation;

    private ModificationVTO lastModification;

    public ApplicationVTO id(Long id) {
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

    public ApplicationVTO jobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
        return this;
    }

    /**
     * Get jobSeekerId
     *
     * @return jobSeekerId
     */

    @Schema(name = "jobSeekerId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobSeekerId")
    public Long getJobSeekerId() {
        return jobSeekerId;
    }

    public void setJobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
    }

    public ApplicationVTO postId(Long postId) {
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

    public ApplicationVTO postTitle(String postTitle) {
        this.postTitle = postTitle;
        return this;
    }

    /**
     * Get postTitle
     *
     * @return postTitle
     */

    @Schema(name = "postTitle", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("postTitle")
    public String getPostTitle() {
        return postTitle;
    }

    public void setPostTitle(String postTitle) {
        this.postTitle = postTitle;
    }

    public ApplicationVTO companyName(String companyName) {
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

    public ApplicationVTO status(String status) {
        this.status = status;
        return this;
    }

    /**
     * PENDING | ACCEPTED | REJECTED | WITHDRAWN
     *
     * @return status
     */

    @Schema(name = "status", description = "PENDING | ACCEPTED | REJECTED | WITHDRAWN", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("status")
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ApplicationVTO experience(String experience) {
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

    public ApplicationVTO matchRatio(Double matchRatio) {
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

    public ApplicationVTO matchPercentage(Integer matchPercentage) {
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

    public ApplicationVTO remainedSkills(List<String> remainedSkills) {
        this.remainedSkills = remainedSkills;
        return this;
    }

    public ApplicationVTO addRemainedSkillsItem(String remainedSkillsItem) {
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

    public ApplicationVTO remainedQualifications(List<String> remainedQualifications) {
        this.remainedQualifications = remainedQualifications;
        return this;
    }

    public ApplicationVTO addRemainedQualificationsItem(String remainedQualificationsItem) {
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

    public ApplicationVTO skills(List<@Valid ApplicationSkillVTO> skills) {
        this.skills = skills;
        return this;
    }

    public ApplicationVTO addSkillsItem(ApplicationSkillVTO skillsItem) {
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
    public List<@Valid ApplicationSkillVTO> getSkills() {
        return skills;
    }

    public void setSkills(List<@Valid ApplicationSkillVTO> skills) {
        this.skills = skills;
    }

    public ApplicationVTO qualifications(List<@Valid ApplicationQualificationVTO> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public ApplicationVTO addQualificationsItem(ApplicationQualificationVTO qualificationsItem) {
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
    public List<@Valid ApplicationQualificationVTO> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<@Valid ApplicationQualificationVTO> qualifications) {
        this.qualifications = qualifications;
    }

    public ApplicationVTO attachedCvFileName(String attachedCvFileName) {
        this.attachedCvFileName = attachedCvFileName;
        return this;
    }

    /**
     * Get attachedCvFileName
     *
     * @return attachedCvFileName
     */

    @Schema(name = "attachedCvFileName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("attachedCvFileName")
    public String getAttachedCvFileName() {
        return attachedCvFileName;
    }

    public void setAttachedCvFileName(String attachedCvFileName) {
        this.attachedCvFileName = attachedCvFileName;
    }

    public ApplicationVTO attachedCvFid(String attachedCvFid) {
        this.attachedCvFid = attachedCvFid;
        return this;
    }

    /**
     * Get attachedCvFid
     *
     * @return attachedCvFid
     */

    @Schema(name = "attachedCvFid", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("attachedCvFid")
    public String getAttachedCvFid() {
        return attachedCvFid;
    }

    public void setAttachedCvFid(String attachedCvFid) {
        this.attachedCvFid = attachedCvFid;
    }

    public ApplicationVTO decidedByUserId(Long decidedByUserId) {
        this.decidedByUserId = decidedByUserId;
        return this;
    }

    /**
     * Get decidedByUserId
     *
     * @return decidedByUserId
     */

    @Schema(name = "decidedByUserId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("decidedByUserId")
    public Long getDecidedByUserId() {
        return decidedByUserId;
    }

    public void setDecidedByUserId(Long decidedByUserId) {
        this.decidedByUserId = decidedByUserId;
    }

    public ApplicationVTO decidedOn(LocalDateTime decidedOn) {
        this.decidedOn = decidedOn;
        return this;
    }

    /**
     * Get decidedOn
     *
     * @return decidedOn
     */
    @Valid
    @Schema(name = "decidedOn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("decidedOn")
    public LocalDateTime getDecidedOn() {
        return decidedOn;
    }

    public void setDecidedOn(LocalDateTime decidedOn) {
        this.decidedOn = decidedOn;
    }

    public ApplicationVTO creation(CreationVTO creation) {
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

    public ApplicationVTO lastModification(ModificationVTO lastModification) {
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
        ApplicationVTO applicationVTO = (ApplicationVTO) o;
        return Objects.equals(this.id, applicationVTO.id)
                && Objects.equals(this.jobSeekerId, applicationVTO.jobSeekerId)
                && Objects.equals(this.postId, applicationVTO.postId)
                && Objects.equals(this.postTitle, applicationVTO.postTitle)
                && Objects.equals(this.companyName, applicationVTO.companyName)
                && Objects.equals(this.status, applicationVTO.status)
                && Objects.equals(this.experience, applicationVTO.experience)
                && Objects.equals(this.matchRatio, applicationVTO.matchRatio)
                && Objects.equals(this.matchPercentage, applicationVTO.matchPercentage)
                && Objects.equals(this.remainedSkills, applicationVTO.remainedSkills)
                && Objects.equals(this.remainedQualifications, applicationVTO.remainedQualifications)
                && Objects.equals(this.skills, applicationVTO.skills)
                && Objects.equals(this.qualifications, applicationVTO.qualifications)
                && Objects.equals(this.attachedCvFileName, applicationVTO.attachedCvFileName)
                && Objects.equals(this.attachedCvFid, applicationVTO.attachedCvFid)
                && Objects.equals(this.decidedByUserId, applicationVTO.decidedByUserId)
                && Objects.equals(this.decidedOn, applicationVTO.decidedOn)
                && Objects.equals(this.creation, applicationVTO.creation)
                && Objects.equals(this.lastModification, applicationVTO.lastModification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, jobSeekerId, postId, postTitle, companyName, status, experience, matchRatio,
                matchPercentage, remainedSkills, remainedQualifications, skills, qualifications, attachedCvFileName,
                attachedCvFid, decidedByUserId, decidedOn, creation, lastModification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ApplicationVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    jobSeekerId: ").append(toIndentedString(jobSeekerId)).append("\n");
        sb.append("    postId: ").append(toIndentedString(postId)).append("\n");
        sb.append("    postTitle: ").append(toIndentedString(postTitle)).append("\n");
        sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    experience: ").append(toIndentedString(experience)).append("\n");
        sb.append("    matchRatio: ").append(toIndentedString(matchRatio)).append("\n");
        sb.append("    matchPercentage: ").append(toIndentedString(matchPercentage)).append("\n");
        sb.append("    remainedSkills: ").append(toIndentedString(remainedSkills)).append("\n");
        sb.append("    remainedQualifications: ").append(toIndentedString(remainedQualifications)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    qualifications: ").append(toIndentedString(qualifications)).append("\n");
        sb.append("    attachedCvFileName: ").append(toIndentedString(attachedCvFileName)).append("\n");
        sb.append("    attachedCvFid: ").append(toIndentedString(attachedCvFid)).append("\n");
        sb.append("    decidedByUserId: ").append(toIndentedString(decidedByUserId)).append("\n");
        sb.append("    decidedOn: ").append(toIndentedString(decidedOn)).append("\n");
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
