package com.jobshop.platform.user.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * LocationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class LocationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private String locationValue;

    public LocationVTO id(Long id) {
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

    public LocationVTO locationValue(String locationValue) {
        this.locationValue = locationValue;
        return this;
    }

    /**
     * Get locationValue
     *
     * @return locationValue
     */

    @Schema(name = "locationValue", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("locationValue")
    public String getLocationValue() {
        return locationValue;
    }

    public void setLocationValue(String locationValue) {
        this.locationValue = locationValue;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        LocationVTO locationVTO = (LocationVTO) o;
        return Objects.equals(this.id, locationVTO.id) && Objects.equals(this.locationValue, locationVTO.locationValue);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, locationValue);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class LocationVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    locationValue: ").append(toIndentedString(locationValue)).append("\n");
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
