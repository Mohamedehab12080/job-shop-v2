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
 * UpdatePictureRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class UpdatePictureRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String picture;

    public UpdatePictureRequest picture(String picture) {
        this.picture = picture;
        return this;
    }

    /**
     * Get picture
     *
     * @return picture
     */
    @NotNull
    @Size(max = 500)
    @Schema(name = "picture", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("picture")
    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UpdatePictureRequest updatePictureRequest = (UpdatePictureRequest) o;
        return Objects.equals(this.picture, updatePictureRequest.picture);
    }

    @Override
    public int hashCode() {
        return Objects.hash(picture);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdatePictureRequest {\n");
        sb.append("    picture: ").append(toIndentedString(picture)).append("\n");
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
