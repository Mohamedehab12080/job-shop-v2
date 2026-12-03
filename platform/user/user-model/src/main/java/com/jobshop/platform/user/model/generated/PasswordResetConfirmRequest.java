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
 * PasswordResetConfirmRequest
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class PasswordResetConfirmRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    private String token;

    private String newPassword;

    public PasswordResetConfirmRequest token(String token) {
        this.token = token;
        return this;
    }

    /**
     * Get token
     *
     * @return token
     */
    @NotNull
    @Size(min = 1)
    @Schema(name = "token", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("token")
    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public PasswordResetConfirmRequest newPassword(String newPassword) {
        this.newPassword = newPassword;
        return this;
    }

    /**
     * Get newPassword
     *
     * @return newPassword
     */
    @NotNull
    @Size(min = 6, max = 128)
    @Schema(name = "newPassword", requiredMode = Schema.RequiredMode.REQUIRED)
    @JsonProperty("newPassword")
    public String getNewPassword() {
        return newPassword;
    }

    public void setNewPassword(String newPassword) {
        this.newPassword = newPassword;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        PasswordResetConfirmRequest passwordResetConfirmRequest = (PasswordResetConfirmRequest) o;
        return Objects.equals(this.token, passwordResetConfirmRequest.token)
                && Objects.equals(this.newPassword, passwordResetConfirmRequest.newPassword);
    }

    @Override
    public int hashCode() {
        return Objects.hash(token, newPassword);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class PasswordResetConfirmRequest {\n");
        sb.append("    token: ").append(toIndentedString(token)).append("\n");
        sb.append("    newPassword: ").append(toIndentedString(newPassword)).append("\n");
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
