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
 * SaveSkillsQualificationsRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class SaveSkillsQualificationsRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @Valid
    private List<@Valid SkillItemRequest> skills = new ArrayList<>();

    @Valid
    private List<@Valid QualificationItemRequest> qualifications = new ArrayList<>();

    public SaveSkillsQualificationsRequest skills(List<@Valid SkillItemRequest> skills) {
        this.skills = skills;
        return this;
    }

    public SaveSkillsQualificationsRequest addSkillsItem(SkillItemRequest skillsItem) {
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
    public List<@Valid SkillItemRequest> getSkills() {
        return skills;
    }

    public void setSkills(List<@Valid SkillItemRequest> skills) {
        this.skills = skills;
    }

    public SaveSkillsQualificationsRequest qualifications(List<@Valid QualificationItemRequest> qualifications) {
        this.qualifications = qualifications;
        return this;
    }

    public SaveSkillsQualificationsRequest addQualificationsItem(QualificationItemRequest qualificationsItem) {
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
    public List<@Valid QualificationItemRequest> getQualifications() {
        return qualifications;
    }

    public void setQualifications(List<@Valid QualificationItemRequest> qualifications) {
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
        SaveSkillsQualificationsRequest saveSkillsQualificationsRequest = (SaveSkillsQualificationsRequest) o;
        return Objects.equals(this.skills, saveSkillsQualificationsRequest.skills)
                && Objects.equals(this.qualifications, saveSkillsQualificationsRequest.qualifications);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skills, qualifications);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class SaveSkillsQualificationsRequest {\n");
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
