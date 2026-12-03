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
 * CompanyFieldQualificationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CompanyFieldQualificationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long qualificationId;

    private TitleTO title;

    public CompanyFieldQualificationVTO qualificationId(Long qualificationId) {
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

    public CompanyFieldQualificationVTO title(TitleTO title) {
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
        CompanyFieldQualificationVTO companyFieldQualificationVTO = (CompanyFieldQualificationVTO) o;
        return Objects.equals(this.qualificationId, companyFieldQualificationVTO.qualificationId)
                && Objects.equals(this.title, companyFieldQualificationVTO.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(qualificationId, title);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CompanyFieldQualificationVTO {\n");
        sb.append("    qualificationId: ").append(toIndentedString(qualificationId)).append("\n");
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
