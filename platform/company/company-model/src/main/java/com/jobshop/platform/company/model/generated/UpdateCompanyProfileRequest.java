package com.jobshop.platform.company.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * UpdateCompanyProfileRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class UpdateCompanyProfileRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String companyName;

    private String description;

    private String website;

    private String industry;

    private String headquarters;

    private String address;

    public UpdateCompanyProfileRequest companyName(String companyName) {
        this.companyName = companyName;
        return this;
    }

    /**
     * Get companyName
     *
     * @return companyName
     */
    @Size(min = 1, max = 150)
    @Schema(name = "companyName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("companyName")
    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public UpdateCompanyProfileRequest description(String description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     *
     * @return description
     */
    @Size(max = 500)
    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public UpdateCompanyProfileRequest website(String website) {
        this.website = website;
        return this;
    }

    /**
     * Get website
     *
     * @return website
     */
    @Size(max = 255)
    @Schema(name = "website", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("website")
    public String getWebsite() {
        return website;
    }

    public void setWebsite(String website) {
        this.website = website;
    }

    public UpdateCompanyProfileRequest industry(String industry) {
        this.industry = industry;
        return this;
    }

    /**
     * Get industry
     *
     * @return industry
     */
    @Size(max = 150)
    @Schema(name = "industry", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("industry")
    public String getIndustry() {
        return industry;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public UpdateCompanyProfileRequest headquarters(String headquarters) {
        this.headquarters = headquarters;
        return this;
    }

    /**
     * Get headquarters
     *
     * @return headquarters
     */
    @Size(max = 255)
    @Schema(name = "headquarters", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("headquarters")
    public String getHeadquarters() {
        return headquarters;
    }

    public void setHeadquarters(String headquarters) {
        this.headquarters = headquarters;
    }

    public UpdateCompanyProfileRequest address(String address) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        UpdateCompanyProfileRequest updateCompanyProfileRequest = (UpdateCompanyProfileRequest) o;
        return Objects.equals(this.companyName, updateCompanyProfileRequest.companyName)
                && Objects.equals(this.description, updateCompanyProfileRequest.description)
                && Objects.equals(this.website, updateCompanyProfileRequest.website)
                && Objects.equals(this.industry, updateCompanyProfileRequest.industry)
                && Objects.equals(this.headquarters, updateCompanyProfileRequest.headquarters)
                && Objects.equals(this.address, updateCompanyProfileRequest.address);
    }

    @Override
    public int hashCode() {
        return Objects.hash(companyName, description, website, industry, headquarters, address);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class UpdateCompanyProfileRequest {\n");
        sb.append("    companyName: ").append(toIndentedString(companyName)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
        sb.append("    website: ").append(toIndentedString(website)).append("\n");
        sb.append("    industry: ").append(toIndentedString(industry)).append("\n");
        sb.append("    headquarters: ").append(toIndentedString(headquarters)).append("\n");
        sb.append("    address: ").append(toIndentedString(address)).append("\n");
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
