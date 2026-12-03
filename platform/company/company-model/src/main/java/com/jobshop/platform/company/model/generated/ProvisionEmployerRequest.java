package com.jobshop.platform.company.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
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
 * ProvisionEmployerRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class ProvisionEmployerRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String userName;

    private String email;

    private String password;

    private String address;

    private String title;

    private String department;

    @Valid
    private List<String> contacts = new ArrayList<>();

    @Valid
    private List<Long> companyFieldIds = new ArrayList<>();

    public ProvisionEmployerRequest userName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * Get userName
     *
     * @return userName
     */
    @NotNull
    @Size(min = 1, max = 150)
    @Schema(name = "userName", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("userName")
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public ProvisionEmployerRequest email(String email) {
        this.email = email;
        return this;
    }

    /**
     * Get email
     *
     * @return email
     */
    @NotNull
    @Size(min = 1)
    @jakarta.validation.constraints.Email
    @Schema(name = "email", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("email")
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ProvisionEmployerRequest password(String password) {
        this.password = password;
        return this;
    }

    /**
     * Get password
     *
     * @return password
     */
    @NotNull
    @Size(min = 6, max = 128)
    @Schema(name = "password", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("password")
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public ProvisionEmployerRequest address(String address) {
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

    public ProvisionEmployerRequest title(String title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */
    @Size(max = 150)
    @Schema(name = "title", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public ProvisionEmployerRequest department(String department) {
        this.department = department;
        return this;
    }

    /**
     * Get department
     *
     * @return department
     */
    @Size(max = 150)
    @Schema(name = "department", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("department")
    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public ProvisionEmployerRequest contacts(List<String> contacts) {
        this.contacts = contacts;
        return this;
    }

    public ProvisionEmployerRequest addContactsItem(String contactsItem) {
        if (this.contacts == null) {
            this.contacts = new ArrayList<>();
        }
        this.contacts.add(contactsItem);
        return this;
    }

    /**
     * Get contacts
     *
     * @return contacts
     */

    @Schema(name = "contacts", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("contacts")
    public List<String> getContacts() {
        return contacts;
    }

    public void setContacts(List<String> contacts) {
        this.contacts = contacts;
    }

    public ProvisionEmployerRequest companyFieldIds(List<Long> companyFieldIds) {
        this.companyFieldIds = companyFieldIds;
        return this;
    }

    public ProvisionEmployerRequest addCompanyFieldIdsItem(Long companyFieldIdsItem) {
        if (this.companyFieldIds == null) {
            this.companyFieldIds = new ArrayList<>();
        }
        this.companyFieldIds.add(companyFieldIdsItem);
        return this;
    }

    /**
     * Get companyFieldIds
     *
     * @return companyFieldIds
     */

    @Schema(name = "companyFieldIds", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyFieldIds")
    public List<Long> getCompanyFieldIds() {
        return companyFieldIds;
    }

    public void setCompanyFieldIds(List<Long> companyFieldIds) {
        this.companyFieldIds = companyFieldIds;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        ProvisionEmployerRequest provisionEmployerRequest = (ProvisionEmployerRequest) o;
        return Objects.equals(this.userName, provisionEmployerRequest.userName)
                && Objects.equals(this.email, provisionEmployerRequest.email)
                && Objects.equals(this.password, provisionEmployerRequest.password)
                && Objects.equals(this.address, provisionEmployerRequest.address)
                && Objects.equals(this.title, provisionEmployerRequest.title)
                && Objects.equals(this.department, provisionEmployerRequest.department)
                && Objects.equals(this.contacts, provisionEmployerRequest.contacts)
                && Objects.equals(this.companyFieldIds, provisionEmployerRequest.companyFieldIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, email, password, address, title, department, contacts, companyFieldIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class ProvisionEmployerRequest {\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    email: ").append(toIndentedString(email)).append("\n");
        sb.append("    password: ").append(toIndentedString(password)).append("\n");
        sb.append("    address: ").append(toIndentedString(address)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    department: ").append(toIndentedString(department)).append("\n");
        sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
        sb.append("    companyFieldIds: ").append(toIndentedString(companyFieldIds)).append("\n");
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
