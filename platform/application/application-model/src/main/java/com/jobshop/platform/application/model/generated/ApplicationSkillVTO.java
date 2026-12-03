package com.jobshop.platform.application.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * ApplicationSkillVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class ApplicationSkillVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long skillId;

    private String skillName;

    private Boolean matched;

    public ApplicationSkillVTO skillId(Long skillId) {
        this.skillId = skillId;
        return this;
    }

    /**
     * Get skillId
     *
     * @return skillId
     */

    @Schema(name = "skillId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillId")
    public Long getSkillId() {
        return skillId;
    }

    public void setSkillId(Long skillId) {
        this.skillId = skillId;
    }

    public ApplicationSkillVTO skillName(String skillName) {
        this.skillName = skillName;
        return this;
    }

    /**
     * Get skillName
     *
     * @return skillName
     */

    @Schema(name = "skillName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillName")
    public String getSkillName() {
        return skillName;
    }

    public void setSkillName(String skillName) {
        this.skillName = skillName;
    }

    public ApplicationSkillVTO matched(Boolean matched) {
        this.matched = matched;
        return this;
    }

    /**
     * Get matched
     *
     * @return matched
     */

    @Schema(name = "matched", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("matched")
    public Boolean getMatched() {
        return matched;
    }

    public void setMatched(Boolean matched) {
        this.matched = matched;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ApplicationSkillVTO applicationSkillVTO = (ApplicationSkillVTO) o;
        return Objects.equals(this.skillId, applicationSkillVTO.skillId)
                && Objects.equals(this.skillName, applicationSkillVTO.skillName)
                && Objects.equals(this.matched, applicationSkillVTO.matched);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skillId, skillName, matched);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ApplicationSkillVTO {\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    skillName: ").append(toIndentedString(skillName)).append("\n");
        sb.append("    matched: ").append(toIndentedString(matched)).append("\n");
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
