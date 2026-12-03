package com.jobshop.platform.company.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * EmployerVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class EmployerVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long userId;

    private Long companyAdminId;

    private String companyName;

    private String userName;

    private String email;

    private String address;

    private String picture;

    private String title;

    private String department;

    private Boolean isActive;

    @Valid
    private List<@Valid EmployerFieldVTO> assignedFields = new ArrayList<>();

    private CreationVTO creation;

    private ModificationVTO lastModification;

    public EmployerVTO id(Long id) {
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

    public EmployerVTO userId(Long userId) {
        this.userId = userId;
        return this;
    }

    /**
     * Get userId
     *
     * @return userId
     */

    @Schema(name = "userId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("userId")
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public EmployerVTO companyAdminId(Long companyAdminId) {
        this.companyAdminId = companyAdminId;
        return this;
    }

    /**
     * Get companyAdminId
     *
     * @return companyAdminId
     */

    @Schema(name = "companyAdminId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyAdminId")
    public Long getCompanyAdminId() {
        return companyAdminId;
    }

    public void setCompanyAdminId(Long companyAdminId) {
        this.companyAdminId = companyAdminId;
    }

    public EmployerVTO companyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    /**
     * Get companyName
     *
     * @return companyName
     */

    @Schema(name = "companyName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyName")
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public EmployerVTO userName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * Get userName
     *
     * @return userName
     */

    @Schema(name = "userName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("userName")
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public EmployerVTO email(String email) {
        this.email = email;
        return this;
    }

    /**
     * Get email
     *
     * @return email
     */

    @Schema(name = "email", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("email")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public EmployerVTO address(String address) {
        this.address = address;
        return this;
    }

    /**
     * Get address
     *
     * @return address
     */

    @Schema(name = "address", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("address")
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public EmployerVTO picture(String picture) {
        this.picture = picture;
        return this;
    }

    /**
     * Get picture
     *
     * @return picture
     */

    @Schema(name = "picture", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("picture")
    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public EmployerVTO title(String title) {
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

    public EmployerVTO department(String department) {
        this.department = department;
        return this;
    }

    /**
     * Get department
     *
     * @return department
     */

    @Schema(name = "department", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("department")
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public EmployerVTO isActive(Boolean isActive) {
        this.isActive = isActive;
        return this;
    }

    /**
     * Get isActive
     *
     * @return isActive
     */

    @Schema(name = "isActive", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("isActive")
    public Boolean getIsActive() {
        return isActive;
    }

    public void setIsActive(Boolean isActive) {
        this.isActive = isActive;
    }

    public EmployerVTO assignedFields(List<@Valid EmployerFieldVTO> assignedFields) {
        this.assignedFields = assignedFields;
        return this;
    }

    public EmployerVTO addAssignedFieldsItem(EmployerFieldVTO assignedFieldsItem) {
        if (this.assignedFields == null) {
            this.assignedFields = new ArrayList<>();
        }
        this.assignedFields.add(assignedFieldsItem);
        return this;
    }

    /**
     * Get assignedFields
     *
     * @return assignedFields
     */
    @Valid
    @Schema(name = "assignedFields", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("assignedFields")
    public List<@Valid EmployerFieldVTO> getAssignedFields() {
        return assignedFields;
    }

    public void setAssignedFields(List<@Valid EmployerFieldVTO> assignedFields) {
        this.assignedFields = assignedFields;
    }

    public EmployerVTO creation(CreationVTO creation) {
        this.creation = creation;
        return this;
    }

    /**
     * Get creation
     *
     * @return creation
     */
    @Valid
    @Schema(name = "creation", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("creation")
    public CreationVTO getCreation() {
        return creation;
    }

    public void setCreation(CreationVTO creation) {
        this.creation = creation;
    }

    public EmployerVTO lastModification(ModificationVTO lastModification) {
        this.lastModification = lastModification;
        return this;
    }

    /**
     * Get lastModification
     *
     * @return lastModification
     */
    @Valid
    @Schema(name = "lastModification", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("lastModification")
    public ModificationVTO getLastModification() {
        return lastModification;
    }

    public void setLastModification(ModificationVTO lastModification) {
        this.lastModification = lastModification;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        EmployerVTO employerVTO = (EmployerVTO) o;
        return Objects.equals(this.id, employerVTO.id) && Objects.equals(this.userId, employerVTO.userId)
                && Objects.equals(this.companyAdminId, employerVTO.companyAdminId)
                && Objects.equals(this.companyName, employerVTO.companyName)
                && Objects.equals(this.userName, employerVTO.userName) && Objects.equals(this.email, employerVTO.email)
                && Objects.equals(this.address, employerVTO.address)
                && Objects.equals(this.picture, employerVTO.picture) && Objects.equals(this.title, employerVTO.title)
                && Objects.equals(this.department, employerVTO.department)
                && Objects.equals(this.isActive, employerVTO.isActive)
                && Objects.equals(this.assignedFields, employerVTO.assignedFields)
                && Objects.equals(this.creation, employerVTO.creation)
                && Objects.equals(this.lastModification, employerVTO.lastModification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, companyAdminId, companyName, userName, email, address, picture, title,
                department, isActive, assignedFields, creation, lastModification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class EmployerVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
        sb.append("    companyAdminId: ").append(toIndentedString(companyAdminId)).append("\n");
        sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    email: ").append(toIndentedString(email)).append("\n");
        sb.append("    address: ").append(toIndentedString(address)).append("\n");
        sb.append("    picture: ").append(toIndentedString(picture)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    department: ").append(toIndentedString(department)).append("\n");
        sb.append("    isActive: ").append(toIndentedString(isActive)).append("\n");
        sb.append("    assignedFields: ").append(toIndentedString(assignedFields)).append("\n");
        sb.append("    creation: ").append(toIndentedString(creation)).append("\n");
        sb.append("    lastModification: ").append(toIndentedString(lastModification)).append("\n");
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
