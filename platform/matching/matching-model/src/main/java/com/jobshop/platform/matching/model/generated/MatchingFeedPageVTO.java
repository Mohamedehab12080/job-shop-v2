package com.jobshop.platform.matching.model.generated;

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
 * MatchingFeedPageVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class MatchingFeedPageVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Valid
    private List<@Valid MatchedPostVTO> content = new ArrayList<>();

    private Long totalElements;

    private Integer page;

    private Integer size;

    public MatchingFeedPageVTO content(List<@Valid MatchedPostVTO> content) {
        this.content = content;
        return this;
    }

    public MatchingFeedPageVTO addContentItem(MatchedPostVTO contentItem) {
        if (this.content == null) {
            this.content = new ArrayList<>();
        }
        this.content.add(contentItem);
        return this;
    }

    /**
     * Get content
     *
     * @return content
     */
    @Valid
    @Schema(name = "content", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("content")
    public List<@Valid MatchedPostVTO> getContent() {
        return content;
    }

    public void setContent(List<@Valid MatchedPostVTO> content) {
        this.content = content;
    }

    public MatchingFeedPageVTO totalElements(Long totalElements) {
        this.totalElements = totalElements;
        return this;
    }

    /**
     * Get totalElements
     *
     * @return totalElements
     */

    @Schema(name = "totalElements", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("totalElements")
    public Long getTotalElements() {
        return totalElements;
    }

    public void setTotalElements(Long totalElements) {
        this.totalElements = totalElements;
    }

    public MatchingFeedPageVTO page(Integer page) {
        this.page = page;
        return this;
    }

    /**
     * Get page
     *
     * @return page
     */

    @Schema(name = "page", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("page")
    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public MatchingFeedPageVTO size(Integer size) {
        this.size = size;
        return this;
    }

    /**
     * Get size
     *
     * @return size
     */

    @Schema(name = "size", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("size")
    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MatchingFeedPageVTO matchingFeedPageVTO = (MatchingFeedPageVTO) o;
        return Objects.equals(this.content, matchingFeedPageVTO.content)
                && Objects.equals(this.totalElements, matchingFeedPageVTO.totalElements)
                && Objects.equals(this.page, matchingFeedPageVTO.page)
                && Objects.equals(this.size, matchingFeedPageVTO.size);
    }

    @Override
    public int hashCode() {
        return Objects.hash(content, totalElements, page, size);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MatchingFeedPageVTO {\n");
        sb.append("    content: ").append(toIndentedString(content)).append("\n");
        sb.append("    totalElements: ").append(toIndentedString(totalElements)).append("\n");
        sb.append("    page: ").append(toIndentedString(page)).append("\n");
        sb.append("    size: ").append(toIndentedString(size)).append("\n");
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
