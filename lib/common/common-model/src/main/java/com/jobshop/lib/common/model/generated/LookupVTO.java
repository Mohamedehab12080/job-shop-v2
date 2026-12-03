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
 * LookupVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.27.0")
public class LookupVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private @Nullable Long id;

    private @Nullable String titleEn;

    private @Nullable String titleAr;

    private @Nullable String profileImageFid;

    public LookupVTO id(@Nullable Long id) {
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
    public @Nullable Long getId() {
        return id;
    }

    @JsonProperty("id")
    public void setId(@Nullable Long id) {
        this.id = id;
    }

    public LookupVTO titleEn(@Nullable String titleEn) {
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

    public LookupVTO titleAr(@Nullable String titleAr) {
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

    public LookupVTO profileImageFid(@Nullable String profileImageFid) {
        this.profileImageFid = profileImageFid;
        return this;
    }

    /**
     * Get profileImageFid
     *
     * @return profileImageFid
     */

    @Schema(name = "profileImageFid", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("profileImageFid")
    public @Nullable String getProfileImageFid() {
        return profileImageFid;
    }

    @JsonProperty("profileImageFid")
    public void setProfileImageFid(@Nullable String profileImageFid) {
        this.profileImageFid = profileImageFid;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LookupVTO lookupVTO = (LookupVTO) o;
        return Objects.equals(this.id, lookupVTO.id) && Objects.equals(this.titleEn, lookupVTO.titleEn)
                && Objects.equals(this.titleAr, lookupVTO.titleAr)
                && Objects.equals(this.profileImageFid, lookupVTO.profileImageFid);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, titleEn, titleAr, profileImageFid);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LookupVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    titleEn: ").append(toIndentedString(titleEn)).append("\n");
        sb.append("    titleAr: ").append(toIndentedString(titleAr)).append("\n");
        sb.append("    profileImageFid: ").append(toIndentedString(profileImageFid)).append("\n");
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
