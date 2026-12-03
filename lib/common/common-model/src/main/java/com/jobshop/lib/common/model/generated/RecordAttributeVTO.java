package com.jobshop.lib.common.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;
import org.springframework.lang.Nullable;

/**
 * RecordAttributeVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.27.0")
public class RecordAttributeVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private @Nullable String attributeKey;

    private @Nullable String attributeValue;

    public RecordAttributeVTO attributeKey(@Nullable String attributeKey) {
        this.attributeKey = attributeKey;
        return this;
    }

    /**
     * Get attributeKey
     *
     * @return attributeKey
     */

    @Schema(name = "attributeKey", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("attributeKey")
    public @Nullable String getAttributeKey() {
        return attributeKey;
    }

    @JsonProperty("attributeKey")
    public void setAttributeKey(@Nullable String attributeKey) {
        this.attributeKey = attributeKey;
    }

    public RecordAttributeVTO attributeValue(@Nullable String attributeValue) {
        this.attributeValue = attributeValue;
        return this;
    }

    /**
     * Get attributeValue
     *
     * @return attributeValue
     */

    @Schema(name = "attributeValue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("attributeValue")
    public @Nullable String getAttributeValue() {
        return attributeValue;
    }

    @JsonProperty("attributeValue")
    public void setAttributeValue(@Nullable String attributeValue) {
        this.attributeValue = attributeValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        RecordAttributeVTO recordAttributeVTO = (RecordAttributeVTO) o;
        return Objects.equals(this.attributeKey, recordAttributeVTO.attributeKey)
                && Objects.equals(this.attributeValue, recordAttributeVTO.attributeValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(attributeKey, attributeValue);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class RecordAttributeVTO {\n");
        sb.append("    attributeKey: ").append(toIndentedString(attributeKey)).append("\n");
        sb.append("    attributeValue: ").append(toIndentedString(attributeValue)).append("\n");
        sb.append("}");
        return sb.toString();
    }

    /**
     * Convert the given object to string with each line indented by 4 spaces (except the first line).
     */
    private String toIndentedString(@Nullable Object o) {
        return o == null ? "null" : o.toString().replace("\n", "\n    ");
    }
}
