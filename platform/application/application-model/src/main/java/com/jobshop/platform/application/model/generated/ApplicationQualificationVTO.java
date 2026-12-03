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
 * ApplicationQualificationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class ApplicationQualificationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long qualificationId;

    private String qualificationName;

    private Boolean matched;

    public ApplicationQualificationVTO qualificationId(Long qualificationId) {
        this.qualificationId = qualificationId;
        return this;
    }

    /**
     * Get qualificationId
     *
     * @return qualificationId
     */

    @Schema(name = "qualificationId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualificationId")
    public Long getQualificationId() {
        return qualificationId;
    }

    public void setQualificationId(Long qualificationId) {
        this.qualificationId = qualificationId;
    }

    public ApplicationQualificationVTO qualificationName(String qualificationName) {
        this.qualificationName = qualificationName;
        return this;
    }

    /**
     * Get qualificationName
     *
     * @return qualificationName
     */

    @Schema(name = "qualificationName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualificationName")
    public String getQualificationName() {
        return qualificationName;
    }

    public void setQualificationName(String qualificationName) {
        this.qualificationName = qualificationName;
    }

    public ApplicationQualificationVTO matched(Boolean matched) {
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
        ApplicationQualificationVTO applicationQualificationVTO = (ApplicationQualificationVTO) o;
        return Objects.equals(this.qualificationId, applicationQualificationVTO.qualificationId)
                && Objects.equals(this.qualificationName, applicationQualificationVTO.qualificationName)
                && Objects.equals(this.matched, applicationQualificationVTO.matched);
    }

    @Override
    public int hashCode() {
        return Objects.hash(qualificationId, qualificationName, matched);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ApplicationQualificationVTO {\n");
        sb.append("    qualificationId: ").append(toIndentedString(qualificationId)).append("\n");
        sb.append("    qualificationName: ").append(toIndentedString(qualificationName)).append("\n");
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
