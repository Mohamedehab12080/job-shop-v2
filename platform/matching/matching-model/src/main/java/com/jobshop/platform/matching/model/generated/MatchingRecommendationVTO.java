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
 * MatchingRecommendationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class MatchingRecommendationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Boolean fallbackUsed;

    @Valid
    private List<@Valid MatchedPostVTO> recommendedPosts = new ArrayList<>();

    @Valid
    private List<@Valid CareerRecommendationVTO> recommendedCareers = new ArrayList<>();

    @Valid
    private List<String> rfPredictedTitles = new ArrayList<>();

    public MatchingRecommendationVTO fallbackUsed(Boolean fallbackUsed) {
        this.fallbackUsed = fallbackUsed;
        return this;
    }

    /**
     * Get fallbackUsed
     *
     * @return fallbackUsed
     */

    @Schema(name = "fallbackUsed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fallbackUsed")
    public Boolean getFallbackUsed() {
        return fallbackUsed;
    }

    public void setFallbackUsed(Boolean fallbackUsed) {
        this.fallbackUsed = fallbackUsed;
    }

    public MatchingRecommendationVTO recommendedPosts(List<@Valid MatchedPostVTO> recommendedPosts) {
        this.recommendedPosts = recommendedPosts;
        return this;
    }

    public MatchingRecommendationVTO addRecommendedPostsItem(MatchedPostVTO recommendedPostsItem) {
        if (this.recommendedPosts == null) {
            this.recommendedPosts = new ArrayList<>();
        }
        this.recommendedPosts.add(recommendedPostsItem);
        return this;
    }

    /**
     * Get recommendedPosts
     *
     * @return recommendedPosts
     */
    @Valid
    @Schema(name = "recommendedPosts", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("recommendedPosts")
    public List<@Valid MatchedPostVTO> getRecommendedPosts() {
        return recommendedPosts;
    }

    public void setRecommendedPosts(List<@Valid MatchedPostVTO> recommendedPosts) {
        this.recommendedPosts = recommendedPosts;
    }

    public MatchingRecommendationVTO recommendedCareers(List<@Valid CareerRecommendationVTO> recommendedCareers) {
        this.recommendedCareers = recommendedCareers;
        return this;
    }

    public MatchingRecommendationVTO addRecommendedCareersItem(CareerRecommendationVTO recommendedCareersItem) {
        if (this.recommendedCareers == null) {
            this.recommendedCareers = new ArrayList<>();
        }
        this.recommendedCareers.add(recommendedCareersItem);
        return this;
    }

    /**
     * Get recommendedCareers
     *
     * @return recommendedCareers
     */
    @Valid
    @Schema(name = "recommendedCareers", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("recommendedCareers")
    public List<@Valid CareerRecommendationVTO> getRecommendedCareers() {
        return recommendedCareers;
    }

    public void setRecommendedCareers(List<@Valid CareerRecommendationVTO> recommendedCareers) {
        this.recommendedCareers = recommendedCareers;
    }

    public MatchingRecommendationVTO rfPredictedTitles(List<String> rfPredictedTitles) {
        this.rfPredictedTitles = rfPredictedTitles;
        return this;
    }

    public MatchingRecommendationVTO addRfPredictedTitlesItem(String rfPredictedTitlesItem) {
        if (this.rfPredictedTitles == null) {
            this.rfPredictedTitles = new ArrayList<>();
        }
        this.rfPredictedTitles.add(rfPredictedTitlesItem);
        return this;
    }

    /**
     * Get rfPredictedTitles
     *
     * @return rfPredictedTitles
     */

    @Schema(name = "rfPredictedTitles", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("rfPredictedTitles")
    public List<String> getRfPredictedTitles() {
        return rfPredictedTitles;
    }

    public void setRfPredictedTitles(List<String> rfPredictedTitles) {
        this.rfPredictedTitles = rfPredictedTitles;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        MatchingRecommendationVTO matchingRecommendationVTO = (MatchingRecommendationVTO) o;
        return Objects.equals(this.fallbackUsed, matchingRecommendationVTO.fallbackUsed)
                && Objects.equals(this.recommendedPosts, matchingRecommendationVTO.recommendedPosts)
                && Objects.equals(this.recommendedCareers, matchingRecommendationVTO.recommendedCareers)
                && Objects.equals(this.rfPredictedTitles, matchingRecommendationVTO.rfPredictedTitles);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fallbackUsed, recommendedPosts, recommendedCareers, rfPredictedTitles);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class MatchingRecommendationVTO {\n");
        sb.append("    fallbackUsed: ").append(toIndentedString(fallbackUsed)).append("\n");
        sb.append("    recommendedPosts: ").append(toIndentedString(recommendedPosts)).append("\n");
        sb.append("    recommendedCareers: ").append(toIndentedString(recommendedCareers)).append("\n");
        sb.append("    rfPredictedTitles: ").append(toIndentedString(rfPredictedTitles)).append("\n");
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
