package com.jobshop.platform.jobseeker.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * QualificationItemRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class QualificationItemRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long qualificationId;

    private String qualificationDegree;

    public QualificationItemRequest qualificationId(Long qualificationId) {
        this.qualificationId = qualificationId;
        return this;
    }

    /**
     * Get qualificationId
     *
     * @return qualificationId
     */
    @NotNull
    @Schema(name = "qualificationId", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("qualificationId")
    public Long getQualificationId() {
        return qualificationId;
    }

    public void setQualificationId(Long qualificationId) {
        this.qualificationId = qualificationId;
    }

    public QualificationItemRequest qualificationDegree(String qualificationDegree) {
        this.qualificationDegree = qualificationDegree;
        return this;
    }

    /**
     * Get qualificationDegree
     *
     * @return qualificationDegree
     */
    @Size(max = 50)
    @Schema(name = "qualificationDegree", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualificationDegree")
    public String getQualificationDegree() {
        return qualificationDegree;
    }

    public void setQualificationDegree(String qualificationDegree) {
        this.qualificationDegree = qualificationDegree;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        QualificationItemRequest qualificationItemRequest = (QualificationItemRequest) o;
        return Objects.equals(this.qualificationId, qualificationItemRequest.qualificationId)
                && Objects.equals(this.qualificationDegree, qualificationItemRequest.qualificationDegree);
    }

    @Override
    public int hashCode() {
        return Objects.hash(qualificationId, qualificationDegree);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class QualificationItemRequest {\n");
        sb.append("    qualificationId: ").append(toIndentedString(qualificationId)).append("\n");
        sb.append("    qualificationDegree: ").append(toIndentedString(qualificationDegree)).append("\n");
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
