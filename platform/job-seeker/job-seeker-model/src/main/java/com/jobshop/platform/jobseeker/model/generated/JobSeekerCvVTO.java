package com.jobshop.platform.jobseeker.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.lib.user.adapter.model.generated.CreationVTO;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.annotation.Generated;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.*;
import java.util.Objects;
import org.hibernate.validator.constraints.*;
import org.springframework.format.annotation.DateTimeFormat;

/**
 * JobSeekerCvVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class JobSeekerCvVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long jobSeekerId;

    private String fileName;

    private String fileFid;

    private String contentType;

    private Long fileSize;

    private Boolean isActive;

    private Integer atsScore;

    private String atsGrade;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime analyzedOn;

    private CvAnalysisVTO analysis;

    private CreationVTO creation;

    public JobSeekerCvVTO id(Long id) {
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

    public JobSeekerCvVTO jobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
        return this;
    }

    /**
     * Get jobSeekerId
     *
     * @return jobSeekerId
     */

    @Schema(name = "jobSeekerId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("jobSeekerId")
    public Long getJobSeekerId() {
        return jobSeekerId;
    }

    public void setJobSeekerId(Long jobSeekerId) {
        this.jobSeekerId = jobSeekerId;
    }

    public JobSeekerCvVTO fileName(String fileName) {
        this.fileName = fileName;
        return this;
    }

    /**
     * Get fileName
     *
     * @return fileName
     */

    @Schema(name = "fileName", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fileName")
    public String getFileName() {
        return fileName;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public JobSeekerCvVTO fileFid(String fileFid) {
        this.fileFid = fileFid;
        return this;
    }

    /**
     * Get fileFid
     *
     * @return fileFid
     */

    @Schema(name = "fileFid", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fileFid")
    public String getFileFid() {
        return fileFid;
    }

    public void setFileFid(String fileFid) {
        this.fileFid = fileFid;
    }

    public JobSeekerCvVTO contentType(String contentType) {
        this.contentType = contentType;
        return this;
    }

    /**
     * Get contentType
     *
     * @return contentType
     */

    @Schema(name = "contentType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("contentType")
    public String getContentType() {
        return contentType;
    }

    public void setContentType(String contentType) {
        this.contentType = contentType;
    }

    public JobSeekerCvVTO fileSize(Long fileSize) {
        this.fileSize = fileSize;
        return this;
    }

    /**
     * Get fileSize
     *
     * @return fileSize
     */

    @Schema(name = "fileSize", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("fileSize")
    public Long getFileSize() {
        return fileSize;
    }

    public void setFileSize(Long fileSize) {
        this.fileSize = fileSize;
    }

    public JobSeekerCvVTO isActive(Boolean isActive) {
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

    public JobSeekerCvVTO atsScore(Integer atsScore) {
        this.atsScore = atsScore;
        return this;
    }

    /**
     * Get atsScore
     *
     * @return atsScore
     */

    @Schema(name = "atsScore", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("atsScore")
    public Integer getAtsScore() {
        return atsScore;
    }

    public void setAtsScore(Integer atsScore) {
        this.atsScore = atsScore;
    }

    public JobSeekerCvVTO atsGrade(String atsGrade) {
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

    public JobSeekerCvVTO analyzedOn(LocalDateTime analyzedOn) {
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

    public JobSeekerCvVTO analysis(CvAnalysisVTO analysis) {
        this.analysis = analysis;
        return this;
    }

    /**
     * Get analysis
     *
     * @return analysis
     */
    @Valid
    @Schema(name = "analysis", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("analysis")
    public CvAnalysisVTO getAnalysis() {
        return analysis;
    }

    public void setAnalysis(CvAnalysisVTO analysis) {
        this.analysis = analysis;
    }

    public JobSeekerCvVTO creation(CreationVTO creation) {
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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        JobSeekerCvVTO jobSeekerCvVTO = (JobSeekerCvVTO) o;
        return Objects.equals(this.id, jobSeekerCvVTO.id)
                && Objects.equals(this.jobSeekerId, jobSeekerCvVTO.jobSeekerId)
                && Objects.equals(this.fileName, jobSeekerCvVTO.fileName)
                && Objects.equals(this.fileFid, jobSeekerCvVTO.fileFid)
                && Objects.equals(this.contentType, jobSeekerCvVTO.contentType)
                && Objects.equals(this.fileSize, jobSeekerCvVTO.fileSize)
                && Objects.equals(this.isActive, jobSeekerCvVTO.isActive)
                && Objects.equals(this.atsScore, jobSeekerCvVTO.atsScore)
                && Objects.equals(this.atsGrade, jobSeekerCvVTO.atsGrade)
                && Objects.equals(this.analyzedOn, jobSeekerCvVTO.analyzedOn)
                && Objects.equals(this.analysis, jobSeekerCvVTO.analysis)
                && Objects.equals(this.creation, jobSeekerCvVTO.creation);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, jobSeekerId, fileName, fileFid, contentType, fileSize, isActive, atsScore, atsGrade,
                analyzedOn, analysis, creation);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class JobSeekerCvVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    jobSeekerId: ").append(toIndentedString(jobSeekerId)).append("\n");
        sb.append("    fileName: ").append(toIndentedString(fileName)).append("\n");
        sb.append("    fileFid: ").append(toIndentedString(fileFid)).append("\n");
        sb.append("    contentType: ").append(toIndentedString(contentType)).append("\n");
        sb.append("    fileSize: ").append(toIndentedString(fileSize)).append("\n");
        sb.append("    isActive: ").append(toIndentedString(isActive)).append("\n");
        sb.append("    atsScore: ").append(toIndentedString(atsScore)).append("\n");
        sb.append("    atsGrade: ").append(toIndentedString(atsGrade)).append("\n");
        sb.append("    analyzedOn: ").append(toIndentedString(analyzedOn)).append("\n");
        sb.append("    analysis: ").append(toIndentedString(analysis)).append("\n");
        sb.append("    creation: ").append(toIndentedString(creation)).append("\n");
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
