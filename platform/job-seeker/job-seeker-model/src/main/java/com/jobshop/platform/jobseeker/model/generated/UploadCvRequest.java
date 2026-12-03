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
 * UploadCvRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class UploadCvRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fileName;

    private String contentType;

    private String contentBase64;

    public UploadCvRequest fileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    /**
     * Get fileName
     *
     * @return fileName
     */
    @NotNull
    @Size(max = 255)
    @Schema(name = "fileName", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("fileName")
    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public UploadCvRequest contentType(String contentType) {
        this.contentType = contentType;
        return this;
    }

    /**
     * Get contentType
     *
     * @return contentType
     */
    @NotNull
    @Size(max = 120)
    @Schema(name = "contentType", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("contentType")
    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public UploadCvRequest contentBase64(String contentBase64) {
        this.contentBase64 = contentBase64;
        return this;
    }

    /**
     * Get contentBase64
     *
     * @return contentBase64
     */
    @NotNull
    @Schema(name = "contentBase64", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("contentBase64")
    public String getContentBase64() {
        return contentBase64;
    }

    public void setContentBase64(String contentBase64) {
        this.contentBase64 = contentBase64;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UploadCvRequest uploadCvRequest = (UploadCvRequest) o;
        return Objects.equals(this.fileName, uploadCvRequest.fileName)
                && Objects.equals(this.contentType, uploadCvRequest.contentType)
                && Objects.equals(this.contentBase64, uploadCvRequest.contentBase64);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fileName, contentType, contentBase64);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UploadCvRequest {\n");
        sb.append("    fileName: ").append(toIndentedString(fileName)).append("\n");
        sb.append("    contentType: ").append(toIndentedString(contentType)).append("\n");
        sb.append("    contentBase64: ").append(toIndentedString(contentBase64)).append("\n");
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
