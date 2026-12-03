package com.jobshop.platform.post.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * PostSearchRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class PostSearchRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String title;

    private String location;

    private String employmentType;

    private Long companyId;

    private Long employerId;

    private Long fieldId;

    private String createdDate;

    private Integer page = 0;

    private Integer size = 20;

    private String orderBy = "CREATED_ON";

    private OrderDirections orderDir;

    public PostSearchRequest title(String title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */

    @Schema(name = "title", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public PostSearchRequest location(String location) {
        this.location = location;
        return this;
    }

    /**
     * Get location
     *
     * @return location
     */

    @Schema(name = "location", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("location")
    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public PostSearchRequest employmentType(String employmentType) {
        this.employmentType = employmentType;
        return this;
    }

    /**
     * Get employmentType
     *
     * @return employmentType
     */

    @Schema(name = "employmentType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employmentType")
    public String getEmploymentType() {
        return employmentType;
    }

    public void setEmploymentType(String employmentType) {
        this.employmentType = employmentType;
    }

    public PostSearchRequest companyId(Long companyId) {
        this.companyId = companyId;
        return this;
    }

    /**
     * Get companyId
     *
     * @return companyId
     */

    @Schema(name = "companyId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyId")
    public Long getCompanyId() {
        return companyId;
    }

    public void setCompanyId(Long companyId) {
        this.companyId = companyId;
    }

    public PostSearchRequest employerId(Long employerId) {
        this.employerId = employerId;
        return this;
    }

    /**
     * Get employerId
     *
     * @return employerId
     */

    @Schema(name = "employerId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employerId")
    public Long getEmployerId() {
        return employerId;
    }

    public void setEmployerId(Long employerId) {
        this.employerId = employerId;
    }

    public PostSearchRequest fieldId(Long fieldId) {
        this.fieldId = fieldId;
        return this;
    }

    /**
     * Get fieldId
     *
     * @return fieldId
     */

    @Schema(name = "fieldId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fieldId")
    public Long getFieldId() {
        return fieldId;
    }

    public void setFieldId(Long fieldId) {
        this.fieldId = fieldId;
    }

    public PostSearchRequest createdDate(String createdDate) {
        this.createdDate = createdDate;
        return this;
    }

    /**
     * ISO date filter yyyy-MM-dd
     *
     * @return createdDate
     */

    @Schema(name = "createdDate", description = "ISO date filter yyyy-MM-dd", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("createdDate")
    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }

    public PostSearchRequest page(Integer page) {
        this.page = page;
        return this;
    }

    /**
     * Get page
     *
     * @return page
     */

    @Schema(name = "page", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("page")
    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public PostSearchRequest size(Integer size) {
        this.size = size;
        return this;
    }

    /**
     * Get size
     *
     * @return size
     */

    @Schema(name = "size", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("size")
    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public PostSearchRequest orderBy(String orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    /**
     * Get orderBy
     *
     * @return orderBy
     */

    @Schema(name = "orderBy", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("orderBy")
    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public PostSearchRequest orderDir(OrderDirections orderDir) {
        this.orderDir = orderDir;
        return this;
    }

    /**
     * Get orderDir
     *
     * @return orderDir
     */
    @Valid
    @Schema(name = "orderDir", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("orderDir")
    public OrderDirections getOrderDir() {
        return orderDir;
    }

    public void setOrderDir(OrderDirections orderDir) {
        this.orderDir = orderDir;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PostSearchRequest postSearchRequest = (PostSearchRequest) o;
        return Objects.equals(this.title, postSearchRequest.title)
                && Objects.equals(this.location, postSearchRequest.location)
                && Objects.equals(this.employmentType, postSearchRequest.employmentType)
                && Objects.equals(this.companyId, postSearchRequest.companyId)
                && Objects.equals(this.employerId, postSearchRequest.employerId)
                && Objects.equals(this.fieldId, postSearchRequest.fieldId)
                && Objects.equals(this.createdDate, postSearchRequest.createdDate)
                && Objects.equals(this.page, postSearchRequest.page)
                && Objects.equals(this.size, postSearchRequest.size)
                && Objects.equals(this.orderBy, postSearchRequest.orderBy)
                && Objects.equals(this.orderDir, postSearchRequest.orderDir);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, location, employmentType, companyId, employerId, fieldId, createdDate, page, size,
                orderBy, orderDir);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PostSearchRequest {\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    location: ").append(toIndentedString(location)).append("\n");
        sb.append("    employmentType: ").append(toIndentedString(employmentType)).append("\n");
        sb.append("    companyId: ").append(toIndentedString(companyId)).append("\n");
        sb.append("    employerId: ").append(toIndentedString(employerId)).append("\n");
        sb.append("    fieldId: ").append(toIndentedString(fieldId)).append("\n");
        sb.append("    createdDate: ").append(toIndentedString(createdDate)).append("\n");
        sb.append("    page: ").append(toIndentedString(page)).append("\n");
        sb.append("    size: ").append(toIndentedString(size)).append("\n");
        sb.append("    orderBy: ").append(toIndentedString(orderBy)).append("\n");
        sb.append("    orderDir: ").append(toIndentedString(orderDir)).append("\n");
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
