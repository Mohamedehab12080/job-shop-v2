package com.jobshop.platform.user.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.validator.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * UserProfileVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class UserProfileVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String firstName;

    private String lastName;

    private String userName;

    private String email;

    private String role;

    private String address;

    private String picture;

    private String coverImage;

    private String gender;

    private Boolean isEnabled;

    @Valid
    private List<String> contacts = new ArrayList<>();

    private Boolean reqUser;

    private Boolean followed;

    private Long followersCount;

    private Long followingsCount;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdOn;

    public UserProfileVTO id(Long id) {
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

    public UserProfileVTO firstName(String firstName) {
        this.firstName = firstName;
        return this;
    }

    /**
     * Get firstName
     *
     * @return firstName
     */

    @Schema(name = "firstName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("firstName")
    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public UserProfileVTO lastName(String lastName) {
        this.lastName = lastName;
        return this;
    }

    /**
     * Get lastName
     *
     * @return lastName
     */

    @Schema(name = "lastName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("lastName")
    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public UserProfileVTO userName(String userName) {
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

    public UserProfileVTO email(String email) {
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

    public UserProfileVTO role(String role) {
        this.role = role;
        return this;
    }

    /**
     * Get role
     *
     * @return role
     */

    @Schema(name = "role", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("role")
    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public UserProfileVTO address(String address) {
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

    public UserProfileVTO picture(String picture) {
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

    public UserProfileVTO coverImage(String coverImage) {
        this.coverImage = coverImage;
        return this;
    }

    /**
     * Get coverImage
     *
     * @return coverImage
     */

    @Schema(name = "coverImage", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("coverImage")
    public String getCoverImage() {
        return coverImage;
    }

    public void setCoverImage(String coverImage) {
        this.coverImage = coverImage;
    }

    public UserProfileVTO gender(String gender) {
        this.gender = gender;
        return this;
    }

    /**
     * Get gender
     *
     * @return gender
     */

    @Schema(name = "gender", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("gender")
    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public UserProfileVTO isEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
        return this;
    }

    /**
     * Get isEnabled
     *
     * @return isEnabled
     */

    @Schema(name = "isEnabled", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("isEnabled")
    public Boolean getIsEnabled() {
        return isEnabled;
    }

    public void setIsEnabled(Boolean isEnabled) {
        this.isEnabled = isEnabled;
    }

    public UserProfileVTO contacts(List<String> contacts) {
        this.contacts = contacts;
        return this;
    }

    public UserProfileVTO addContactsItem(String contactsItem) {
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

    public UserProfileVTO reqUser(Boolean reqUser) {
        this.reqUser = reqUser;
        return this;
    }

    /**
     * Get reqUser
     *
     * @return reqUser
     */

    @Schema(name = "reqUser", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("reqUser")
    public Boolean getReqUser() {
        return reqUser;
    }

    public void setReqUser(Boolean reqUser) {
        this.reqUser = reqUser;
    }

    public UserProfileVTO followed(Boolean followed) {
        this.followed = followed;
        return this;
    }

    /**
     * Get followed
     *
     * @return followed
     */

    @Schema(name = "followed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("followed")
    public Boolean getFollowed() {
        return followed;
    }

    public void setFollowed(Boolean followed) {
        this.followed = followed;
    }

    public UserProfileVTO followersCount(Long followersCount) {
        this.followersCount = followersCount;
        return this;
    }

    /**
     * Get followersCount
     *
     * @return followersCount
     */

    @Schema(name = "followersCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("followersCount")
    public Long getFollowersCount() {
        return followersCount;
    }

    public void setFollowersCount(Long followersCount) {
        this.followersCount = followersCount;
    }

    public UserProfileVTO followingsCount(Long followingsCount) {
        this.followingsCount = followingsCount;
        return this;
    }

    /**
     * Get followingsCount
     *
     * @return followingsCount
     */

    @Schema(name = "followingsCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("followingsCount")
    public Long getFollowingsCount() {
        return followingsCount;
    }

    public void setFollowingsCount(Long followingsCount) {
        this.followingsCount = followingsCount;
    }

    public UserProfileVTO createdOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    /**
     * Get createdOn
     *
     * @return createdOn
     */
    @Valid
    @Schema(name = "createdOn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("createdOn")
    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UserProfileVTO userProfileVTO = (UserProfileVTO) o;
        return Objects.equals(this.id, userProfileVTO.id) && Objects.equals(this.firstName, userProfileVTO.firstName)
                && Objects.equals(this.lastName, userProfileVTO.lastName)
                && Objects.equals(this.userName, userProfileVTO.userName)
                && Objects.equals(this.email, userProfileVTO.email) && Objects.equals(this.role, userProfileVTO.role)
                && Objects.equals(this.address, userProfileVTO.address)
                && Objects.equals(this.picture, userProfileVTO.picture)
                && Objects.equals(this.coverImage, userProfileVTO.coverImage)
                && Objects.equals(this.gender, userProfileVTO.gender)
                && Objects.equals(this.isEnabled, userProfileVTO.isEnabled)
                && Objects.equals(this.contacts, userProfileVTO.contacts)
                && Objects.equals(this.reqUser, userProfileVTO.reqUser)
                && Objects.equals(this.followed, userProfileVTO.followed)
                && Objects.equals(this.followersCount, userProfileVTO.followersCount)
                && Objects.equals(this.followingsCount, userProfileVTO.followingsCount)
                && Objects.equals(this.createdOn, userProfileVTO.createdOn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, firstName, lastName, userName, email, role, address, picture, coverImage, gender,
                isEnabled, contacts, reqUser, followed, followersCount, followingsCount, createdOn);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UserProfileVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    firstName: ").append(toIndentedString(firstName)).append("\n");
        sb.append("    lastName: ").append(toIndentedString(lastName)).append("\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    email: ").append(toIndentedString(email)).append("\n");
        sb.append("    role: ").append(toIndentedString(role)).append("\n");
        sb.append("    address: ").append(toIndentedString(address)).append("\n");
        sb.append("    picture: ").append(toIndentedString(picture)).append("\n");
        sb.append("    coverImage: ").append(toIndentedString(coverImage)).append("\n");
        sb.append("    gender: ").append(toIndentedString(gender)).append("\n");
        sb.append("    isEnabled: ").append(toIndentedString(isEnabled)).append("\n");
        sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
        sb.append("    reqUser: ").append(toIndentedString(reqUser)).append("\n");
        sb.append("    followed: ").append(toIndentedString(followed)).append("\n");
        sb.append("    followersCount: ").append(toIndentedString(followersCount)).append("\n");
        sb.append("    followingsCount: ").append(toIndentedString(followingsCount)).append("\n");
        sb.append("    createdOn: ").append(toIndentedString(createdOn)).append("\n");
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
