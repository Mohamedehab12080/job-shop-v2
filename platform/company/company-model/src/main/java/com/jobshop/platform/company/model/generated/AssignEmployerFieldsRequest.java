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
 * AssignEmployerFieldsRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class AssignEmployerFieldsRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    @Valid
    private List<Long> companyFieldIds = new ArrayList<>();

    public AssignEmployerFieldsRequest companyFieldIds(List<Long> companyFieldIds) {
        this.companyFieldIds = companyFieldIds;
        return this;
    }

    public AssignEmployerFieldsRequest addCompanyFieldIdsItem(Long companyFieldIdsItem) {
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
    @NotNull
    @Size(min = 1)
    @Schema(name = "companyFieldIds", requiredMode = Schema.RequiredMode.REQUIRED)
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
        AssignEmployerFieldsRequest assignEmployerFieldsRequest = (AssignEmployerFieldsRequest) o;
        return Objects.equals(this.companyFieldIds, assignEmployerFieldsRequest.companyFieldIds);
    }

    @Override
    public int hashCode() {
        return Objects.hash(companyFieldIds);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class AssignEmployerFieldsRequest {\n");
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
