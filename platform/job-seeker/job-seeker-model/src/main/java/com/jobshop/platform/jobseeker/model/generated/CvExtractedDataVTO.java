package com.jobshop.platform.jobseeker.model.generated;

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
 * CvExtractedDataVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CvExtractedDataVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private String fullName;

    private String email;

    private String phone;

    @Valid
    private List<String> links = new ArrayList<>();

    @Valid
    private List<String> detectedSections = new ArrayList<>();

    @Valid
    private List<String> extractedSkills = new ArrayList<>();

    private Double yearsOfExperience;

    private String educationSummary;

    private String experienceSummary;

    private Integer wordCount;

    public CvExtractedDataVTO fullName(String fullName) {
        this.fullName = fullName;
        return this;
    }

    /**
     * Get fullName
     *
     * @return fullName
     */

    @Schema(name = "fullName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fullName")
    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public CvExtractedDataVTO email(String email) {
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

    public CvExtractedDataVTO phone(String phone) {
        this.phone = phone;
        return this;
    }

    /**
     * Get phone
     *
     * @return phone
     */

    @Schema(name = "phone", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("phone")
    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public CvExtractedDataVTO links(List<String> links) {
        this.links = links;
        return this;
    }

    public CvExtractedDataVTO addLinksItem(String linksItem) {
        if (this.links == null) {
            this.links = new ArrayList<>();
        }
        this.links.add(linksItem);
        return this;
    }

    /**
     * Get links
     *
     * @return links
     */

    @Schema(name = "links", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("links")
    public List<String> getLinks() {
        return links;
    }

    public void setLinks(List<String> links) {
        this.links = links;
    }

    public CvExtractedDataVTO detectedSections(List<String> detectedSections) {
        this.detectedSections = detectedSections;
        return this;
    }

    public CvExtractedDataVTO addDetectedSectionsItem(String detectedSectionsItem) {
        if (this.detectedSections == null) {
            this.detectedSections = new ArrayList<>();
        }
        this.detectedSections.add(detectedSectionsItem);
        return this;
    }

    /**
     * Get detectedSections
     *
     * @return detectedSections
     */

    @Schema(name = "detectedSections", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("detectedSections")
    public List<String> getDetectedSections() {
        return detectedSections;
    }

    public void setDetectedSections(List<String> detectedSections) {
        this.detectedSections = detectedSections;
    }

    public CvExtractedDataVTO extractedSkills(List<String> extractedSkills) {
        this.extractedSkills = extractedSkills;
        return this;
    }

    public CvExtractedDataVTO addExtractedSkillsItem(String extractedSkillsItem) {
        if (this.extractedSkills == null) {
            this.extractedSkills = new ArrayList<>();
        }
        this.extractedSkills.add(extractedSkillsItem);
        return this;
    }

    /**
     * Get extractedSkills
     *
     * @return extractedSkills
     */

    @Schema(name = "extractedSkills", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("extractedSkills")
    public List<String> getExtractedSkills() {
        return extractedSkills;
    }

    public void setExtractedSkills(List<String> extractedSkills) {
        this.extractedSkills = extractedSkills;
    }

    public CvExtractedDataVTO yearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
        return this;
    }

    /**
     * Get yearsOfExperience
     *
     * @return yearsOfExperience
     */

    @Schema(name = "yearsOfExperience", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("yearsOfExperience")
    public Double getYearsOfExperience() {
        return yearsOfExperience;
    }

    public void setYearsOfExperience(Double yearsOfExperience) {
        this.yearsOfExperience = yearsOfExperience;
    }

    public CvExtractedDataVTO educationSummary(String educationSummary) {
        this.educationSummary = educationSummary;
        return this;
    }

    /**
     * Get educationSummary
     *
     * @return educationSummary
     */

    @Schema(name = "educationSummary", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("educationSummary")
    public String getEducationSummary() {
        return educationSummary;
    }

    public void setEducationSummary(String educationSummary) {
        this.educationSummary = educationSummary;
    }

    public CvExtractedDataVTO experienceSummary(String experienceSummary) {
        this.experienceSummary = experienceSummary;
        return this;
    }

    /**
     * Get experienceSummary
     *
     * @return experienceSummary
     */

    @Schema(name = "experienceSummary", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("experienceSummary")
    public String getExperienceSummary() {
        return experienceSummary;
    }

    public void setExperienceSummary(String experienceSummary) {
        this.experienceSummary = experienceSummary;
    }

    public CvExtractedDataVTO wordCount(Integer wordCount) {
        this.wordCount = wordCount;
        return this;
    }

    /**
     * Get wordCount
     *
     * @return wordCount
     */

    @Schema(name = "wordCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("wordCount")
    public Integer getWordCount() {
        return wordCount;
    }

    public void setWordCount(Integer wordCount) {
        this.wordCount = wordCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CvExtractedDataVTO cvExtractedDataVTO = (CvExtractedDataVTO) o;
        return Objects.equals(this.fullName, cvExtractedDataVTO.fullName)
                && Objects.equals(this.email, cvExtractedDataVTO.email)
                && Objects.equals(this.phone, cvExtractedDataVTO.phone)
                && Objects.equals(this.links, cvExtractedDataVTO.links)
                && Objects.equals(this.detectedSections, cvExtractedDataVTO.detectedSections)
                && Objects.equals(this.extractedSkills, cvExtractedDataVTO.extractedSkills)
                && Objects.equals(this.yearsOfExperience, cvExtractedDataVTO.yearsOfExperience)
                && Objects.equals(this.educationSummary, cvExtractedDataVTO.educationSummary)
                && Objects.equals(this.experienceSummary, cvExtractedDataVTO.experienceSummary)
                && Objects.equals(this.wordCount, cvExtractedDataVTO.wordCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fullName, email, phone, links, detectedSections, extractedSkills, yearsOfExperience,
                educationSummary, experienceSummary, wordCount);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CvExtractedDataVTO {\n");
        sb.append("    fullName: ").append(toIndentedString(fullName)).append("\n");
        sb.append("    email: ").append(toIndentedString(email)).append("\n");
        sb.append("    phone: ").append(toIndentedString(phone)).append("\n");
        sb.append("    links: ").append(toIndentedString(links)).append("\n");
        sb.append("    detectedSections: ").append(toIndentedString(detectedSections)).append("\n");
        sb.append("    extractedSkills: ").append(toIndentedString(extractedSkills)).append("\n");
        sb.append("    yearsOfExperience: ").append(toIndentedString(yearsOfExperience)).append("\n");
        sb.append("    educationSummary: ").append(toIndentedString(educationSummary)).append("\n");
        sb.append("    experienceSummary: ").append(toIndentedString(experienceSummary)).append("\n");
        sb.append("    wordCount: ").append(toIndentedString(wordCount)).append("\n");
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
