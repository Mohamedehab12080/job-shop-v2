package com.jobshop.platform.jobseeker.model.generated;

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
 * JobSeekerInventoryVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class JobSeekerInventoryVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long jobSeekerId;

    @Valid
    private List<@Valid JobSeekerSkillVTO> skills = new ArrayList<>();

    @Valid
    private List<@Valid JobSeekerQualificationVTO> qualifications = new ArrayList<>();

    public JobSeekerInventoryVTO jobSeekerId(Long jobSeekerId) {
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

    public JobSeekerInventoryVTO skills(List<@Valid JobSeekerSkillVTO> skills) {
        this.skills = skills;
        return this;
    }

    public JobSeekerInventoryVTO addSkillsItem(JobSeekerSkillVTO skillsItem) {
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
    public List<@Valid JobSeekerSkillVTO> getSkills() {
        return skills;
    }

    public void setSkills(List<@Valid JobSeekerSkillVTO> skills) {
        this.skills = skills;
    }

    public JobSeekerInventoryVTO qualifications(List<@Valid JobSeekerQualificationVTO> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public JobSeekerInventoryVTO addQualificationsItem(JobSeekerQualificationVTO qualificationsItem) {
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
    public List<@Valid JobSeekerQualificationVTO> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<@Valid JobSeekerQualificationVTO> qualifications) {
        this.qualifications = qualifications;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JobSeekerInventoryVTO jobSeekerInventoryVTO = (JobSeekerInventoryVTO) o;
        return Objects.equals(this.jobSeekerId, jobSeekerInventoryVTO.jobSeekerId)
                && Objects.equals(this.skills, jobSeekerInventoryVTO.skills)
                && Objects.equals(this.qualifications, jobSeekerInventoryVTO.qualifications);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobSeekerId, skills, qualifications);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class JobSeekerInventoryVTO {\n");
        sb.append("    jobSeekerId: ").append(toIndentedString(jobSeekerId)).append("\n");
        sb.append("    skills: ").append(toIndentedString(skills)).append("\n");
        sb.append("    qualifications: ").append(toIndentedString(qualifications)).append("\n");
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
