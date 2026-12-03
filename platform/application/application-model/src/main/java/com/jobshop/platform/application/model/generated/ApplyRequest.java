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
 * ApplyRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class ApplyRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String experience;

    private Long cvId;

    public ApplyRequest experience(String experience) {
        this.experience = experience;
        return this;
    }

    /**
     * Get experience
     *
     * @return experience
     */
    @Size(max = 255)
    @Schema(name = "experience", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("experience")
    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public ApplyRequest cvId(Long cvId) {
        this.cvId = cvId;
        return this;
    }

    /**
     * Optional owned JobSeekerCv id to attach as immutable snapshot
     *
     * @return cvId
     */

    @Schema(name = "cvId", description = "Optional owned JobSeekerCv id to attach as immutable snapshot", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("cvId")
    public Long getCvId() {
        return cvId;
    }

    public void setCvId(Long cvId) {
        this.cvId = cvId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ApplyRequest applyRequest = (ApplyRequest) o;
        return Objects.equals(this.experience, applyRequest.experience) && Objects.equals(this.cvId, applyRequest.cvId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(experience, cvId);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ApplyRequest {\n");
        sb.append("    experience: ").append(toIndentedString(experience)).append("\n");
        sb.append("    cvId: ").append(toIndentedString(cvId)).append("\n");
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
