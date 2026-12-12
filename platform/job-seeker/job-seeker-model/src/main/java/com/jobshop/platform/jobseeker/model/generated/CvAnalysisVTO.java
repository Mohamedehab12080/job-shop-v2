package com.jobshop.platform.jobseeker.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import org.hibernate.validator.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * CvAnalysisVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class CvAnalysisVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long cvId;

    private Integer atsScore;

    private String atsGrade;

    private String source;

    private CvExtractedDataVTO extractedData;

    private CvAtsBreakdownVTO breakdown;

    @Valid
    private List<String> warnings = new ArrayList<>();

    @Valid
    private List<String> suggestions = new ArrayList<>();

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime analyzedOn;

    public CvAnalysisVTO cvId(Long cvId) {
        this.cvId = cvId;
        return this;
    }

    /**
     * Get cvId
     *
     * @return cvId
     */

    @Schema(name = "cvId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("cvId")
    public Long getCvId() {
        return cvId;
    }

    public void setCvId(Long cvId) {
        this.cvId = cvId;
    }

    public CvAnalysisVTO atsScore(Integer atsScore) {
        this.atsScore = atsScore;
        return this;
    }

    /**
     * Get atsScore minimum: 0 maximum: 100
     *
     * @return atsScore
     */
    @Min(0)
    @Max(100)
    @Schema(name = "atsScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("atsScore")
    public Integer getAtsScore() {
        return atsScore;
    }

    public void setAtsScore(Integer atsScore) {
        this.atsScore = atsScore;
    }

    public CvAnalysisVTO atsGrade(String atsGrade) {
        this.atsGrade = atsGrade;
        return this;
    }

    /**
     * Get atsGrade
     *
     * @return atsGrade
     */

    @Schema(name = "atsGrade", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("atsGrade")
    public String getAtsGrade() {
        return atsGrade;
    }

    public void setAtsGrade(String atsGrade) {
        this.atsGrade = atsGrade;
    }

    public CvAnalysisVTO source(String source) {
        this.source = source;
        return this;
    }

    /**
     * Get source
     *
     * @return source
     */

    @Schema(name = "source", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("source")
    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public CvAnalysisVTO extractedData(CvExtractedDataVTO extractedData) {
        this.extractedData = extractedData;
        return this;
    }

    /**
     * Get extractedData
     *
     * @return extractedData
     */
    @Valid
    @Schema(name = "extractedData", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("extractedData")
    public CvExtractedDataVTO getExtractedData() {
        return extractedData;
    }

    public void setExtractedData(CvExtractedDataVTO extractedData) {
        this.extractedData = extractedData;
    }

    public CvAnalysisVTO breakdown(CvAtsBreakdownVTO breakdown) {
        this.breakdown = breakdown;
        return this;
    }

    /**
     * Get breakdown
     *
     * @return breakdown
     */
    @Valid
    @Schema(name = "breakdown", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("breakdown")
    public CvAtsBreakdownVTO getBreakdown() {
        return breakdown;
    }

    public void setBreakdown(CvAtsBreakdownVTO breakdown) {
        this.breakdown = breakdown;
    }

    public CvAnalysisVTO warnings(List<String> warnings) {
        this.warnings = warnings;
        return this;
    }

    public CvAnalysisVTO addWarningsItem(String warningsItem) {
        if (this.warnings == null) {
            this.warnings = new ArrayList<>();
        }
        this.warnings.add(warningsItem);
        return this;
    }

    /**
     * Get warnings
     *
     * @return warnings
     */

    @Schema(name = "warnings", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("warnings")
    public List<String> getWarnings() {
        return warnings;
    }

    public void setWarnings(List<String> warnings) {
        this.warnings = warnings;
    }

    public CvAnalysisVTO suggestions(List<String> suggestions) {
        this.suggestions = suggestions;
        return this;
    }

    public CvAnalysisVTO addSuggestionsItem(String suggestionsItem) {
        if (this.suggestions == null) {
            this.suggestions = new ArrayList<>();
        }
        this.suggestions.add(suggestionsItem);
        return this;
    }

    /**
     * Get suggestions
     *
     * @return suggestions
     */

    @Schema(name = "suggestions", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("suggestions")
    public List<String> getSuggestions() {
        return suggestions;
    }

    public void setSuggestions(List<String> suggestions) {
        this.suggestions = suggestions;
    }

    public CvAnalysisVTO analyzedOn(LocalDateTime analyzedOn) {
        this.analyzedOn = analyzedOn;
        return this;
    }

    /**
     * Get analyzedOn
     *
     * @return analyzedOn
     */
    @Valid
    @Schema(name = "analyzedOn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("analyzedOn")
    public LocalDateTime getAnalyzedOn() {
        return analyzedOn;
    }

    public void setAnalyzedOn(LocalDateTime analyzedOn) {
        this.analyzedOn = analyzedOn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        CvAnalysisVTO cvAnalysisVTO = (CvAnalysisVTO) o;
        return Objects.equals(this.cvId, cvAnalysisVTO.cvId) && Objects.equals(this.atsScore, cvAnalysisVTO.atsScore)
                && Objects.equals(this.atsGrade, cvAnalysisVTO.atsGrade)
                && Objects.equals(this.source, cvAnalysisVTO.source)
                && Objects.equals(this.extractedData, cvAnalysisVTO.extractedData)
                && Objects.equals(this.breakdown, cvAnalysisVTO.breakdown)
                && Objects.equals(this.warnings, cvAnalysisVTO.warnings)
                && Objects.equals(this.suggestions, cvAnalysisVTO.suggestions)
                && Objects.equals(this.analyzedOn, cvAnalysisVTO.analyzedOn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cvId, atsScore, atsGrade, source, extractedData, breakdown, warnings, suggestions,
                analyzedOn);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class CvAnalysisVTO {\n");
        sb.append("    cvId: ").append(toIndentedString(cvId)).append("\n");
        sb.append("    atsScore: ").append(toIndentedString(atsScore)).append("\n");
        sb.append("    atsGrade: ").append(toIndentedString(atsGrade)).append("\n");
        sb.append("    source: ").append(toIndentedString(source)).append("\n");
        sb.append("    extractedData: ").append(toIndentedString(extractedData)).append("\n");
        sb.append("    breakdown: ").append(toIndentedString(breakdown)).append("\n");
        sb.append("    warnings: ").append(toIndentedString(warnings)).append("\n");
        sb.append("    suggestions: ").append(toIndentedString(suggestions)).append("\n");
        sb.append("    analyzedOn: ").append(toIndentedString(analyzedOn)).append("\n");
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
