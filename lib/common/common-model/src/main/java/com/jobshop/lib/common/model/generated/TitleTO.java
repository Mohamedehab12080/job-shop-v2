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
 * TitleTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.27.0")
public class TitleTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private @Nullable String titleEn;

    private @Nullable String titleAr;

    public TitleTO titleEn(@Nullable String titleEn) {
        this.titleEn = titleEn;
        return this;
    }

    /**
     * Get titleEn
     *
     * @return titleEn
     */

    @Schema(name = "titleEn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("titleEn")
    public @Nullable String getTitleEn() {
        return titleEn;
    }

    @JsonProperty("titleEn")
    public void setTitleEn(@Nullable String titleEn) {
        this.titleEn = titleEn;
    }

    public TitleTO titleAr(@Nullable String titleAr) {
        this.titleAr = titleAr;
        return this;
    }

    /**
     * Get titleAr
     *
     * @return titleAr
     */

    @Schema(name = "titleAr", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("titleAr")
    public @Nullable String getTitleAr() {
        return titleAr;
    }

    @JsonProperty("titleAr")
    public void setTitleAr(@Nullable String titleAr) {
        this.titleAr = titleAr;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        TitleTO titleTO = (TitleTO) o;
        return Objects.equals(this.titleEn, titleTO.titleEn) && Objects.equals(this.titleAr, titleTO.titleAr);
    }

    @Override
    public int hashCode() {
        return Objects.hash(titleEn, titleAr);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class TitleTO {\n");
        sb.append("    titleEn: ").append(toIndentedString(titleEn)).append("\n");
        sb.append("    titleAr: ").append(toIndentedString(titleAr)).append("\n");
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
