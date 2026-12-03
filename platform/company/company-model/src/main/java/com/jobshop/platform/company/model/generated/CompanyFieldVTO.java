package com.jobshop.platform.company.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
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
 * CompanyFieldVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CompanyFieldVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long companyAdminId;

    private Long fieldId;

    private TitleTO fieldTitle;

    @Valid
    private List<@Valid CompanyFieldSkillVTO> skills = new ArrayList<>();

    @Valid
    private List<@Valid CompanyFieldQualificationVTO> qualifications = new ArrayList<>();

    @Valid
    private List<@Valid CompanyFieldJobVTO> jobs = new ArrayList<>();

    private Boolean isActive;

    private CreationVTO creation;

    private ModificationVTO lastModification;

    public CompanyFieldVTO id(Long id) {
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

    public CompanyFieldVTO companyAdminId(Long companyAdminId) {
        this.companyAdminId = companyAdminId;
        return this;
    }

    /**
     * Get companyAdminId
     *
     * @return companyAdminId
     */

    @Schema(name = "companyAdminId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyAdminId")
    public Long getCompanyAdminId() {
        return companyAdminId;
    }

    public void setCompanyAdminId(Long companyAdminId) {
        this.companyAdminId = companyAdminId;
    }

    public CompanyFieldVTO fieldId(Long fieldId) {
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

    public CompanyFieldVTO fieldTitle(TitleTO fieldTitle) {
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

    public CompanyFieldVTO skills(List<@Valid CompanyFieldSkillVTO> skills) {
        this.skills = skills;
        return this;
    }

    public CompanyFieldVTO addSkillsItem(CompanyFieldSkillVTO skillsItem) {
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
    public List<@Valid CompanyFieldSkillVTO> getSkills() {
        return skills;
    }

    public void setSkills(List<@Valid CompanyFieldSkillVTO> skills) {
        this.skills = skills;
    }

    public CompanyFieldVTO qualifications(List<@Valid CompanyFieldQualificationVTO> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public CompanyFieldVTO addQualificationsItem(CompanyFieldQualificationVTO qualificationsItem) {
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
    public List<@Valid CompanyFieldQualificationVTO> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<@Valid CompanyFieldQualificationVTO> qualifications) {
        this.qualifications = qualifications;
    }

    public CompanyFieldVTO jobs(List<@Valid CompanyFieldJobVTO> jobs) {
        this.jobs = jobs;
        return this;
    }

    public CompanyFieldVTO addJobsItem(CompanyFieldJobVTO jobsItem) {
        if (this.jobs == null) {
            this.jobs = new ArrayList<>();
        }
        this.jobs.add(jobsItem);
        return this;
    }

    /**
     * Get jobs
     *
     * @return jobs
     */
    @Valid
    @Schema(name = "jobs", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobs")
    public List<@Valid CompanyFieldJobVTO> getJobs() {
        return jobs;
    }

    public void setJobs(List<@Valid CompanyFieldJobVTO> jobs) {
        this.jobs = jobs;
    }

    public CompanyFieldVTO isActive(Boolean isActive) {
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

    public CompanyFieldVTO creation(CreationVTO creation) {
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

    public CompanyFieldVTO lastModification(ModificationVTO lastModification) {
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
        CompanyFieldVTO companyFieldVTO = (CompanyFieldVTO) o;
        return Objects.equals(this.id, companyFieldVTO.id)
                && Objects.equals(this.companyAdminId, companyFieldVTO.companyAdminId)
                && Objects.equals(this.fieldId, companyFieldVTO.fieldId)
                && Objects.equals(this.fieldTitle, companyFieldVTO.fieldTitle)
                && Objects.equals(this.skills, companyFieldVTO.skills)
                && Objects.equals(this.qualifications, companyFieldVTO.qualifications)
                && Objects.equals(this.jobs, companyFieldVTO.jobs)
                && Objects.equals(this.isActive, companyFieldVTO.isActive)
                && Objects.equals(this.creation, companyFieldVTO.creation)
                && Objects.equals(this.lastModification, companyFieldVTO.lastModification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, companyAdminId, fieldId, fieldTitle, skills, qualifications, jobs, isActive, creation,
                lastModification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CompanyFieldVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    companyAdminId: ").append(toIndentedString(companyAdminId)).append("\n");
        sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
        sb.append("    fieldTitle: ").append(toIndentedString(fieldTitle)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    qualifications: ").append(toIndentedString(qualifications)).append("\n");
        sb.append("    jobs: ").append(toIndentedString(jobs)).append("\n");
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
