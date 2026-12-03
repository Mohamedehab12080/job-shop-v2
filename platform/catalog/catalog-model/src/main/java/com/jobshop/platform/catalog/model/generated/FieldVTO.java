package com.jobshop.platform.catalog.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.common.model.generated.DescriptionTO;
import com.jobshop.lib.common.model.generated.TitleTO;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import com.jobshop.lib.user.adapter.model.generated.ModificationVTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;

/**
 * FieldVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class FieldVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private TitleTO title;

    private DescriptionTO description;

    private Boolean isActive;

    private CreationVTO creation;

    private ModificationVTO lastModification;

    public FieldVTO id(Long id) {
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

    public FieldVTO title(TitleTO title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */
    @Valid
    @Schema(name = "title", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("title")
    public TitleTO getTitle() {
        return title;
    }

    public void setTitle(TitleTO title) {
        this.title = title;
    }

    public FieldVTO description(DescriptionTO description) {
        this.description = description;
        return this;
    }

    /**
     * Get description
     *
     * @return description
     */
    @Valid
    @Schema(name = "description", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("description")
    public DescriptionTO getDescription() {
        return description;
    }

    public void setDescription(DescriptionTO description) {
        this.description = description;
    }

    public FieldVTO isActive(Boolean isActive) {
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

    public FieldVTO creation(CreationVTO creation) {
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

    public FieldVTO lastModification(ModificationVTO lastModification) {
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
        FieldVTO fieldVTO = (FieldVTO) o;
        return Objects.equals(this.id, fieldVTO.id) && Objects.equals(this.title, fieldVTO.title)
                && Objects.equals(this.description, fieldVTO.description)
                && Objects.equals(this.isActive, fieldVTO.isActive) && Objects.equals(this.creation, fieldVTO.creation)
                && Objects.equals(this.lastModification, fieldVTO.lastModification);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, title, description, isActive, creation, lastModification);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class FieldVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    description: ").append(toIndentedString(description)).append("\n");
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
