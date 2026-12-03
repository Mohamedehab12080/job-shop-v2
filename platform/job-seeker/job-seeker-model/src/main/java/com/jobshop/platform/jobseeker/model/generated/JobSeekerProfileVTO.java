package com.jobshop.platform.jobseeker.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.validator.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * JobSeekerProfileVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class JobSeekerProfileVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long userId;

    private String userName;

    private String email;

    private String address;

    private String picture;

    @Valid
    private List<String> contacts = new ArrayList<>();

    private String education;

    private String employmentState;

    private String experience;

    private String description;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate birthDate;

    private String headline;

    private String summary;

    private String linkedinUrl;

    private String githubUrl;

    private String portfolioUrl;

    private Boolean isActive;

    private CreationVTO creation;

    private ModificationVTO lastModification;

    public JobSeekerProfileVTO id(Long id) {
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

    public JobSeekerProfileVTO userId(Long userId) {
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

    public JobSeekerProfileVTO userName(String userName) {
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

    public JobSeekerProfileVTO email(String email) {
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

    public JobSeekerProfileVTO address(String address) {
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

    public JobSeekerProfileVTO picture(String picture) {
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

    public JobSeekerProfileVTO contacts(List<String> contacts) {
        this.contacts = contacts;
        return this;
    }

    public JobSeekerProfileVTO addContactsItem(String contactsItem) {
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

    public JobSeekerProfileVTO education(String education) {
        this.education = education;
        return this;
    }

    /**
     * Get education
     *
     * @return education
     */

    @Schema(name = "education", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("education")
    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public JobSeekerProfileVTO employmentState(String employmentState) {
        this.employmentState = employmentState;
        return this;
    }

    /**
     * Get employmentState
     *
     * @return employmentState
     */

    @Schema(name = "employmentState", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employmentState")
    public String getEmploymentState() {
        return employmentState;
    }

    public void setEmploymentState(String employmentState) {
        this.employmentState = employmentState;
    }

    public JobSeekerProfileVTO experience(String experience) {
        this.experience = experience;
        return this;
    }

    /**
     * Get experience
     *
     * @return experience
     */

    @Schema(name = "experience", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("experience")
    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public JobSeekerProfileVTO description(String description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     *
     * @return description
     */

    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public JobSeekerProfileVTO birthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
        return this;
    }

    /**
     * Get birthDate
     *
     * @return birthDate
     */
    @Valid
    @Schema(name = "birthDate", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("birthDate")
    public LocalDate getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(LocalDate birthDate) {
        this.birthDate = birthDate;
    }

    public JobSeekerProfileVTO headline(String headline) {
        this.headline = headline;
        return this;
    }

    /**
     * Get headline
     *
     * @return headline
     */

    @Schema(name = "headline", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("headline")
    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public JobSeekerProfileVTO summary(String summary) {
        this.summary = summary;
        return this;
    }

    /**
     * Get summary
     *
     * @return summary
     */

    @Schema(name = "summary", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("summary")
    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public JobSeekerProfileVTO linkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
        return this;
    }

    /**
     * Get linkedinUrl
     *
     * @return linkedinUrl
     */

    @Schema(name = "linkedinUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("linkedinUrl")
    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }

    public JobSeekerProfileVTO githubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
        return this;
    }

    /**
     * Get githubUrl
     *
     * @return githubUrl
     */

    @Schema(name = "githubUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("githubUrl")
    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public JobSeekerProfileVTO portfolioUrl(String portfolioUrl) {
        this.portfolioUrl = portfolioUrl;
        return this;
    }

    /**
     * Get portfolioUrl
     *
     * @return portfolioUrl
     */

    @Schema(name = "portfolioUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("portfolioUrl")
    public String getPortfolioUrl() {
        return portfolioUrl;
    }

    public void setPortfolioUrl(String portfolioUrl) {
        this.portfolioUrl = portfolioUrl;
    }

    public JobSeekerProfileVTO isActive(Boolean isActive) {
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

    public JobSeekerProfileVTO creation(CreationVTO creation) {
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

    public JobSeekerProfileVTO lastModification(ModificationVTO lastModification) {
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
        JobSeekerProfileVTO jobSeekerProfileVTO = (JobSeekerProfileVTO) o;
        return Objects.equals(this.id, jobSeekerProfileVTO.id)
                && Objects.equals(this.userId, jobSeekerProfileVTO.userId)
                && Objects.equals(this.userName, jobSeekerProfileVTO.userName)
                && Objects.equals(this.email, jobSeekerProfileVTO.email)
                && Objects.equals(this.address, jobSeekerProfileVTO.address)
                && Objects.equals(this.picture, jobSeekerProfileVTO.picture)
                && Objects.equals(this.contacts, jobSeekerProfileVTO.contacts)
                && Objects.equals(this.education, jobSeekerProfileVTO.education)
                && Objects.equals(this.employmentState, jobSeekerProfileVTO.employmentState)
                && Objects.equals(this.experience, jobSeekerProfileVTO.experience)
                && Objects.equals(this.description, jobSeekerProfileVTO.description)
                && Objects.equals(this.birthDate, jobSeekerProfileVTO.birthDate)
                && Objects.equals(this.headline, jobSeekerProfileVTO.headline)
                && Objects.equals(this.summary, jobSeekerProfileVTO.summary)
                && Objects.equals(this.linkedinUrl, jobSeekerProfileVTO.linkedinUrl)
                && Objects.equals(this.githubUrl, jobSeekerProfileVTO.githubUrl)
                && Objects.equals(this.portfolioUrl, jobSeekerProfileVTO.portfolioUrl)
                && Objects.equals(this.isActive, jobSeekerProfileVTO.isActive)
                && Objects.equals(this.creation, jobSeekerProfileVTO.creation)
                && Objects.equals(this.lastModification, jobSeekerProfileVTO.lastModification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, userId, userName, email, address, picture, contacts, education, employmentState,
                experience, description, birthDate, headline, summary, linkedinUrl, githubUrl, portfolioUrl, isActive,
                creation, lastModification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class JobSeekerProfileVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    userId: ").append(toIndentedString(userId)).append("\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    email: ").append(toIndentedString(email)).append("\n");
        sb.append("    address: ").append(toIndentedString(address)).append("\n");
        sb.append("    picture: ").append(toIndentedString(picture)).append("\n");
        sb.append("    contacts: ").append(toIndentedString(contacts)).append("\n");
        sb.append("    education: ").append(toIndentedString(education)).append("\n");
        sb.append("    employmentState: ").append(toIndentedString(employmentState)).append("\n");
        sb.append("    experience: ").append(toIndentedString(experience)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    birthDate: ").append(toIndentedString(birthDate)).append("\n");
        sb.append("    headline: ").append(toIndentedString(headline)).append("\n");
        sb.append("    summary: ").append(toIndentedString(summary)).append("\n");
        sb.append("    linkedinUrl: ").append(toIndentedString(linkedinUrl)).append("\n");
        sb.append("    githubUrl: ").append(toIndentedString(githubUrl)).append("\n");
        sb.append("    portfolioUrl: ").append(toIndentedString(portfolioUrl)).append("\n");
        sb.append("    isActive: ").append(toIndentedString(isActive)).append("\n");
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
