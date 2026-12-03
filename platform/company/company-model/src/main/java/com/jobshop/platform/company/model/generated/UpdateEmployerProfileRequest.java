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
 * UpdateEmployerProfileRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class UpdateEmployerProfileRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String userName;

    private String address;

    private String picture;

    private String title;

    private String department;

    @Valid
    private List<String> contacts = new ArrayList<>();

    public UpdateEmployerProfileRequest userName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * Get userName
     *
     * @return userName
     */
    @Size(min = 1, max = 150)
    @Schema(name = "userName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("userName")
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public UpdateEmployerProfileRequest address(String address) {
        this.address = address;
        return this;
    }

    /**
     * Get address
     *
     * @return address
     */
    @Size(max = 255)
    @Schema(name = "address", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("address")
    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public UpdateEmployerProfileRequest picture(String picture) {
        this.picture = picture;
        return this;
    }

    /**
     * Get picture
     *
     * @return picture
     */
    @Size(max = 500)
    @Schema(name = "picture", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("picture")
    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public UpdateEmployerProfileRequest title(String title) {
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

    public UpdateEmployerProfileRequest department(String department) {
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

    public UpdateEmployerProfileRequest contacts(List<String> contacts) {
        this.contacts = contacts;
        return this;
    }

    public UpdateEmployerProfileRequest addContactsItem(String contactsItem) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UpdateEmployerProfileRequest updateEmployerProfileRequest = (UpdateEmployerProfileRequest) o;
        return Objects.equals(this.userName, updateEmployerProfileRequest.userName)
                && Objects.equals(this.address, updateEmployerProfileRequest.address)
                && Objects.equals(this.picture, updateEmployerProfileRequest.picture)
                && Objects.equals(this.title, updateEmployerProfileRequest.title)
                && Objects.equals(this.department, updateEmployerProfileRequest.department)
                && Objects.equals(this.contacts, updateEmployerProfileRequest.contacts);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, address, picture, title, department, contacts);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateEmployerProfileRequest {\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    address: ").append(toIndentedString(address)).append("\n");
        sb.append("    picture: ").append(toIndentedString(picture)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    department: ").append(toIndentedString(department)).append("\n");
        sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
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
