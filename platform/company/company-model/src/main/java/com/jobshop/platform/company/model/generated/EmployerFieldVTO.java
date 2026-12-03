package com.jobshop.platform.company.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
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
 * EmployerFieldVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class EmployerFieldVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long companyFieldId;

    private Long fieldId;

    private TitleTO fieldTitle;

    @Valid
    private List<@Valid CompanyFieldSkillVTO> skills = new ArrayList<>();

    @Valid
    private List<@Valid CompanyFieldQualificationVTO> qualifications = new ArrayList<>();

    @Valid
    private List<@Valid CompanyFieldJobVTO> jobs = new ArrayList<>();

    public EmployerFieldVTO id(Long id) {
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

    public EmployerFieldVTO companyFieldId(Long companyFieldId) {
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

    public EmployerFieldVTO fieldId(Long fieldId) {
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

    public EmployerFieldVTO fieldTitle(TitleTO fieldTitle) {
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

    public EmployerFieldVTO skills(List<@Valid CompanyFieldSkillVTO> skills) {
        this.skills = skills;
        return this;
    }

    public EmployerFieldVTO addSkillsItem(CompanyFieldSkillVTO skillsItem) {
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

    public EmployerFieldVTO qualifications(List<@Valid CompanyFieldQualificationVTO> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public EmployerFieldVTO addQualificationsItem(CompanyFieldQualificationVTO qualificationsItem) {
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

    public EmployerFieldVTO jobs(List<@Valid CompanyFieldJobVTO> jobs) {
        this.jobs = jobs;
        return this;
    }

    public EmployerFieldVTO addJobsItem(CompanyFieldJobVTO jobsItem) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EmployerFieldVTO employerFieldVTO = (EmployerFieldVTO) o;
        return Objects.equals(this.id, employerFieldVTO.id)
                && Objects.equals(this.companyFieldId, employerFieldVTO.companyFieldId)
                && Objects.equals(this.fieldId, employerFieldVTO.fieldId)
                && Objects.equals(this.fieldTitle, employerFieldVTO.fieldTitle)
                && Objects.equals(this.skills, employerFieldVTO.skills)
                && Objects.equals(this.qualifications, employerFieldVTO.qualifications)
                && Objects.equals(this.jobs, employerFieldVTO.jobs);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, companyFieldId, fieldId, fieldTitle, skills, qualifications, jobs);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EmployerFieldVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    companyFieldId: ").append(toIndentedString(companyFieldId)).append("\n");
        sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
        sb.append("    fieldTitle: ").append(toIndentedString(fieldTitle)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    qualifications: ").append(toIndentedString(qualifications)).append("\n");
        sb.append("    jobs: ").append(toIndentedString(jobs)).append("\n");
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
