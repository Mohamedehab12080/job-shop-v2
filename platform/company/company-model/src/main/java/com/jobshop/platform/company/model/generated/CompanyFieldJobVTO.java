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
 * CompanyFieldJobVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CompanyFieldJobVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long jobTemplateId;

    private TitleTO title;

    @Valid
    private List<String> skillNames = new ArrayList<>();

    public CompanyFieldJobVTO jobTemplateId(Long jobTemplateId) {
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

    public CompanyFieldJobVTO title(TitleTO title) {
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

    public CompanyFieldJobVTO skillNames(List<String> skillNames) {
        this.skillNames = skillNames;
        return this;
    }

    public CompanyFieldJobVTO addSkillNamesItem(String skillNamesItem) {
        if (this.skillNames == null) {
            this.skillNames = new ArrayList<>();
        }
        this.skillNames.add(skillNamesItem);
        return this;
    }

    /**
     * Get skillNames
     *
     * @return skillNames
     */

    @Schema(name = "skillNames", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("skillNames")
    public List<String> getSkillNames() {
        return skillNames;
    }

    public void setSkillNames(List<String> skillNames) {
        this.skillNames = skillNames;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CompanyFieldJobVTO companyFieldJobVTO = (CompanyFieldJobVTO) o;
        return Objects.equals(this.jobTemplateId, companyFieldJobVTO.jobTemplateId)
                && Objects.equals(this.title, companyFieldJobVTO.title)
                && Objects.equals(this.skillNames, companyFieldJobVTO.skillNames);
    }

    @Override
    public int hashCode() {
        return Objects.hash(jobTemplateId, title, skillNames);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CompanyFieldJobVTO {\n");
        sb.append("    jobTemplateId: ").append(toIndentedString(jobTemplateId)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    skillNames: ").append(toIndentedString(skillNames)).append("\n");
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
