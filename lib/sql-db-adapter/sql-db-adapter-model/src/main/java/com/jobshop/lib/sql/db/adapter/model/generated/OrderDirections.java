package com.jobshop.lib.sql.db.adapter.model.generated;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import jakarta.annotation.Generated;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import org.hibernate.validator.constraints.*;

/**
 * Gets or Sets OrderDirections
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.27.0")
public enum OrderDirections implements Serializable {

    ASC("ASC"),

    DESC("DESC");

    private final String value;

    OrderDirections(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }

    @JsonCreator
    public static OrderDirections fromValue(String value) {
        for (OrderDirections b : OrderDirections.values()) {
            if (b.value.equals(value)) {
                return b;
            }
        }
        throw new IllegalArgumentException("Unexpected value '" + value + "'");
    }
}
