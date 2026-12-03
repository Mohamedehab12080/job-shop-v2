package com.jobshop.platform.matching.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * AiRetrainResponseVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class AiRetrainResponseVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String status;

    private Double accuracy;

    private Integer corpusSize;

    public AiRetrainResponseVTO status(String status) {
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
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public AiRetrainResponseVTO accuracy(Double accuracy) {
        this.accuracy = accuracy;
        return this;
    }

    /**
     * Get accuracy
     *
     * @return accuracy
     */

    @Schema(name = "accuracy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("accuracy")
    public Double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(Double accuracy) {
        this.accuracy = accuracy;
    }

    public AiRetrainResponseVTO corpusSize(Integer corpusSize) {
        this.corpusSize = corpusSize;
        return this;
    }

    /**
     * Get corpusSize
     *
     * @return corpusSize
     */

    @Schema(name = "corpusSize", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("corpusSize")
    public Integer getCorpusSize() {
        return corpusSize;
    }

    public void setCorpusSize(Integer corpusSize) {
        this.corpusSize = corpusSize;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        AiRetrainResponseVTO aiRetrainResponseVTO = (AiRetrainResponseVTO) o;
        return Objects.equals(this.status, aiRetrainResponseVTO.status)
                && Objects.equals(this.accuracy, aiRetrainResponseVTO.accuracy)
                && Objects.equals(this.corpusSize, aiRetrainResponseVTO.corpusSize);
    }

    @Override
    public int hashCode() {
        return Objects.hash(status, accuracy, corpusSize);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AiRetrainResponseVTO {\n");
        sb.append("    status: ").append(toIndentedString(status)).append("\n");
        sb.append("    accuracy: ").append(toIndentedString(accuracy)).append("\n");
        sb.append("    corpusSize: ").append(toIndentedString(corpusSize)).append("\n");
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
