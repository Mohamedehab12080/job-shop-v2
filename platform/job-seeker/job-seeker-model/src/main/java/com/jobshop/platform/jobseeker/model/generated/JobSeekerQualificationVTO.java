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
 * JobSeekerQualificationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class JobSeekerQualificationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long qualificationId;

    private String qualificationTitleEn;

    private String qualificationTitleAr;

    private String qualificationDegree;

    public JobSeekerQualificationVTO id(Long id) {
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

    public JobSeekerQualificationVTO qualificationId(Long qualificationId) {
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

    public JobSeekerQualificationVTO qualificationTitleEn(String qualificationTitleEn) {
        this.qualificationTitleEn = qualificationTitleEn;
        return this;
    }

    /**
     * Get qualificationTitleEn
     *
     * @return qualificationTitleEn
     */

    @Schema(name = "qualificationTitleEn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualificationTitleEn")
    public String getQualificationTitleEn() {
        return qualificationTitleEn;
    }

    public void setQualificationTitleEn(String qualificationTitleEn) {
        this.qualificationTitleEn = qualificationTitleEn;
    }

    public JobSeekerQualificationVTO qualificationTitleAr(String qualificationTitleAr) {
        this.qualificationTitleAr = qualificationTitleAr;
        return this;
    }

    /**
     * Get qualificationTitleAr
     *
     * @return qualificationTitleAr
     */

    @Schema(name = "qualificationTitleAr", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("qualificationTitleAr")
    public String getQualificationTitleAr() {
        return qualificationTitleAr;
    }

    public void setQualificationTitleAr(String qualificationTitleAr) {
        this.qualificationTitleAr = qualificationTitleAr;
    }

    public JobSeekerQualificationVTO qualificationDegree(String qualificationDegree) {
        this.qualificationDegree = qualificationDegree;
        return this;
    }

    /**
     * Get qualificationDegree
     *
     * @return qualificationDegree
     */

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
        JobSeekerQualificationVTO jobSeekerQualificationVTO = (JobSeekerQualificationVTO) o;
        return Objects.equals(this.id, jobSeekerQualificationVTO.id)
                && Objects.equals(this.qualificationId, jobSeekerQualificationVTO.qualificationId)
                && Objects.equals(this.qualificationTitleEn, jobSeekerQualificationVTO.qualificationTitleEn)
                && Objects.equals(this.qualificationTitleAr, jobSeekerQualificationVTO.qualificationTitleAr)
                && Objects.equals(this.qualificationDegree, jobSeekerQualificationVTO.qualificationDegree);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, qualificationId, qualificationTitleEn, qualificationTitleAr, qualificationDegree);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class JobSeekerQualificationVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    qualificationId: ").append(toIndentedString(qualificationId)).append("\n");
        sb.append("    qualificationTitleEn: ").append(toIndentedString(qualificationTitleEn)).append("\n");
        sb.append("    qualificationTitleAr: ").append(toIndentedString(qualificationTitleAr)).append("\n");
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
