package com.jobshop.platform.jobseeker.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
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
 * UpdateJobSeekerProfileRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class UpdateJobSeekerProfileRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String userName;

    private String address;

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

    public UpdateJobSeekerProfileRequest userName(String userName) {
        this.userName = userName;
        return this;
    }

    /**
     * Get userName
     *
     * @return userName
     */
    @Size(max = 150)
    @Schema(name = "userName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("userName")
    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public UpdateJobSeekerProfileRequest address(String address) {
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

    public UpdateJobSeekerProfileRequest contacts(List<String> contacts) {
        this.contacts = contacts;
        return this;
    }

    public UpdateJobSeekerProfileRequest addContactsItem(String contactsItem) {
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

    public UpdateJobSeekerProfileRequest education(String education) {
        this.education = education;
        return this;
    }

    /**
     * Get education
     *
     * @return education
     */
    @Size(max = 255)
    @Schema(name = "education", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("education")
    public String getEducation() {
        return education;
    }

    public void setEducation(String education) {
        this.education = education;
    }

    public UpdateJobSeekerProfileRequest employmentState(String employmentState) {
        this.employmentState = employmentState;
        return this;
    }

    /**
     * Get employmentState
     *
     * @return employmentState
     */
    @Size(max = 100)
    @Schema(name = "employmentState", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("employmentState")
    public String getEmploymentState() {
        return employmentState;
    }

    public void setEmploymentState(String employmentState) {
        this.employmentState = employmentState;
    }

    public UpdateJobSeekerProfileRequest experience(String experience) {
        this.experience = experience;
        return this;
    }

    /**
     * Get experience
     *
     * @return experience
     */
    @Size(max = 255)
    @Schema(name = "experience", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("experience")
    public String getExperience() {
        return experience;
    }

    public void setExperience(String experience) {
        this.experience = experience;
    }

    public UpdateJobSeekerProfileRequest description(String description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     *
     * @return description
     */
    @Size(max = 1000)
    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public UpdateJobSeekerProfileRequest birthDate(LocalDate birthDate) {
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

    public UpdateJobSeekerProfileRequest headline(String headline) {
        this.headline = headline;
        return this;
    }

    /**
     * Get headline
     *
     * @return headline
     */
    @Size(max = 255)
    @Schema(name = "headline", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("headline")
    public String getHeadline() {
        return headline;
    }

    public void setHeadline(String headline) {
        this.headline = headline;
    }

    public UpdateJobSeekerProfileRequest summary(String summary) {
        this.summary = summary;
        return this;
    }

    /**
     * Get summary
     *
     * @return summary
     */
    @Size(max = 1000)
    @Schema(name = "summary", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("summary")
    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public UpdateJobSeekerProfileRequest linkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
        return this;
    }

    /**
     * Get linkedinUrl
     *
     * @return linkedinUrl
     */
    @Size(max = 500)
    @Schema(name = "linkedinUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("linkedinUrl")
    public String getLinkedinUrl() {
        return linkedinUrl;
    }

    public void setLinkedinUrl(String linkedinUrl) {
        this.linkedinUrl = linkedinUrl;
    }

    public UpdateJobSeekerProfileRequest githubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
        return this;
    }

    /**
     * Get githubUrl
     *
     * @return githubUrl
     */
    @Size(max = 500)
    @Schema(name = "githubUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("githubUrl")
    public String getGithubUrl() {
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl) {
        this.githubUrl = githubUrl;
    }

    public UpdateJobSeekerProfileRequest portfolioUrl(String portfolioUrl) {
        this.portfolioUrl = portfolioUrl;
        return this;
    }

    /**
     * Get portfolioUrl
     *
     * @return portfolioUrl
     */
    @Size(max = 500)
    @Schema(name = "portfolioUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("portfolioUrl")
    public String getPortfolioUrl() {
        return portfolioUrl;
    }

    public void setPortfolioUrl(String portfolioUrl) {
        this.portfolioUrl = portfolioUrl;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UpdateJobSeekerProfileRequest updateJobSeekerProfileRequest = (UpdateJobSeekerProfileRequest) o;
        return Objects.equals(this.userName, updateJobSeekerProfileRequest.userName)
                && Objects.equals(this.address, updateJobSeekerProfileRequest.address)
                && Objects.equals(this.contacts, updateJobSeekerProfileRequest.contacts)
                && Objects.equals(this.education, updateJobSeekerProfileRequest.education)
                && Objects.equals(this.employmentState, updateJobSeekerProfileRequest.employmentState)
                && Objects.equals(this.experience, updateJobSeekerProfileRequest.experience)
                && Objects.equals(this.description, updateJobSeekerProfileRequest.description)
                && Objects.equals(this.birthDate, updateJobSeekerProfileRequest.birthDate)
                && Objects.equals(this.headline, updateJobSeekerProfileRequest.headline)
                && Objects.equals(this.summary, updateJobSeekerProfileRequest.summary)
                && Objects.equals(this.linkedinUrl, updateJobSeekerProfileRequest.linkedinUrl)
                && Objects.equals(this.githubUrl, updateJobSeekerProfileRequest.githubUrl)
                && Objects.equals(this.portfolioUrl, updateJobSeekerProfileRequest.portfolioUrl);
    }

    @Override
    public int hashCode() {
        return Objects.hash(userName, address, contacts, education, employmentState, experience, description, birthDate,
                headline, summary, linkedinUrl, githubUrl, portfolioUrl);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateJobSeekerProfileRequest {\n");
        sb.append("    userName: ").append(toIndentedString(userName)).append("\n");
        sb.append("    address: ").append(toIndentedString(address)).append("\n");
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
