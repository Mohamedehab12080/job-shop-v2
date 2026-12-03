package com.jobshop.platform.notification.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * MarkAllReadResponseVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class MarkAllReadResponseVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Boolean status;

    private Integer updatedCount;

    public MarkAllReadResponseVTO status(Boolean status) {
        this.status = status;
        return this;
    }

    /**
     * Get status
     *
     * @return status
     */

    @Schema(name = "status", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("status")
    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public MarkAllReadResponseVTO updatedCount(Integer updatedCount) {
        this.updatedCount = updatedCount;
        return this;
    }

    /**
     * Get updatedCount
     *
     * @return updatedCount
     */

    @Schema(name = "updatedCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("updatedCount")
    public Integer getUpdatedCount() {
        return updatedCount;
    }

    public void setUpdatedCount(Integer updatedCount) {
        this.updatedCount = updatedCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MarkAllReadResponseVTO markAllReadResponseVTO = (MarkAllReadResponseVTO) o;
        return Objects.equals(this.status, markAllReadResponseVTO.status)
                && Objects.equals(this.updatedCount, markAllReadResponseVTO.updatedCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, updatedCount);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MarkAllReadResponseVTO {\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    updatedCount: ").append(toIndentedString(updatedCount)).append("\n");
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
