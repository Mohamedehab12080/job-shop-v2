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
 * DescriptionTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.27.0")
public class DescriptionTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private @Nullable String descriptionEn;

    private @Nullable String descriptionAr;

    public DescriptionTO descriptionEn(@Nullable String descriptionEn) {
        this.descriptionEn = descriptionEn;
        return this;
    }

    /**
     * Get descriptionEn
     *
     * @return descriptionEn
     */

    @Schema(name = "descriptionEn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("descriptionEn")
    public @Nullable String getDescriptionEn() {
        return descriptionEn;
    }

    @JsonProperty("descriptionEn")
    public void setDescriptionEn(@Nullable String descriptionEn) {
        this.descriptionEn = descriptionEn;
    }

    public DescriptionTO descriptionAr(@Nullable String descriptionAr) {
        this.descriptionAr = descriptionAr;
        return this;
    }

    /**
     * Get descriptionAr
     *
     * @return descriptionAr
     */

    @Schema(name = "descriptionAr", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("descriptionAr")
    public @Nullable String getDescriptionAr() {
        return descriptionAr;
    }

    @JsonProperty("descriptionAr")
    public void setDescriptionAr(@Nullable String descriptionAr) {
        this.descriptionAr = descriptionAr;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        DescriptionTO descriptionTO = (DescriptionTO) o;
        return Objects.equals(this.descriptionEn, descriptionTO.descriptionEn)
                && Objects.equals(this.descriptionAr, descriptionTO.descriptionAr);
    }

    @Override
    public int hashCode() {
        return Objects.hash(descriptionEn, descriptionAr);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class DescriptionTO {\n");
        sb.append("    descriptionEn: ").append(toIndentedString(descriptionEn)).append("\n");
        sb.append("    descriptionAr: ").append(toIndentedString(descriptionAr)).append("\n");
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
