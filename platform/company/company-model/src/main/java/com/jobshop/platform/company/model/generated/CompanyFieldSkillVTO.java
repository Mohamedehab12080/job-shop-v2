package com.jobshop.platform.company.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.common.model.generated.TitleTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * CompanyFieldSkillVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CompanyFieldSkillVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long skillId;

    private TitleTO title;

    public CompanyFieldSkillVTO skillId(Long skillId) {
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

    public CompanyFieldSkillVTO title(TitleTO title) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CompanyFieldSkillVTO companyFieldSkillVTO = (CompanyFieldSkillVTO) o;
        return Objects.equals(this.skillId, companyFieldSkillVTO.skillId)
                && Objects.equals(this.title, companyFieldSkillVTO.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(skillId, title);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CompanyFieldSkillVTO {\n");
        sb.append("    skillId: ").append(toIndentedString(skillId)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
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
