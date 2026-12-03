package com.jobshop.platform.notification.model.generated;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.jobshop.platform.notification.model.enums.NotificationType;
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
 * NotificationVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class NotificationVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    private Long recipientUserId;

    private NotificationType eventType;

    private String title;

    private String message;

    private String targetUrl;

    private Boolean isRead;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime readOn;

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdOn;

    public NotificationVTO id(Long id) {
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

    public NotificationVTO recipientUserId(Long recipientUserId) {
        this.recipientUserId = recipientUserId;
        return this;
    }

    /**
     * Get recipientUserId
     *
     * @return recipientUserId
     */

    @Schema(name = "recipientUserId", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("recipientUserId")
    public Long getRecipientUserId() {
        return recipientUserId;
    }

    public void setRecipientUserId(Long recipientUserId) {
        this.recipientUserId = recipientUserId;
    }

    public NotificationVTO eventType(NotificationType eventType) {
        this.eventType = eventType;
        return this;
    }

    /**
     * Get eventType
     *
     * @return eventType
     */
    @Valid
    @Schema(name = "eventType", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("eventType")
    public NotificationType getEventType() {
        return eventType;
    }

    public void setEventType(NotificationType eventType) {
        this.eventType = eventType;
    }

    public NotificationVTO title(String title) {
        this.title = title;
        return this;
    }

    /**
     * Get title
     *
     * @return title
     */

    @Schema(name = "title", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("title")
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public NotificationVTO message(String message) {
        this.message = message;
        return this;
    }

    /**
     * Get message
     *
     * @return message
     */

    @Schema(name = "message", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("message")
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public NotificationVTO targetUrl(String targetUrl) {
        this.targetUrl = targetUrl;
        return this;
    }

    /**
     * Get targetUrl
     *
     * @return targetUrl
     */

    @Schema(name = "targetUrl", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("targetUrl")
    public String getTargetUrl() {
        return targetUrl;
    }

    public void setTargetUrl(String targetUrl) {
        this.targetUrl = targetUrl;
    }

    public NotificationVTO isRead(Boolean isRead) {
        this.isRead = isRead;
        return this;
    }

    /**
     * Get isRead
     *
     * @return isRead
     */

    @Schema(name = "isRead", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("isRead")
    public Boolean getIsRead() {
        return isRead;
    }

    public void setIsRead(Boolean isRead) {
        this.isRead = isRead;
    }

    public NotificationVTO readOn(LocalDateTime readOn) {
        this.readOn = readOn;
        return this;
    }

    /**
     * Get readOn
     *
     * @return readOn
     */
    @Valid
    @Schema(name = "readOn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("readOn")
    public LocalDateTime getReadOn() {
        return readOn;
    }

    public void setReadOn(LocalDateTime readOn) {
        this.readOn = readOn;
    }

    public NotificationVTO createdOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
        return this;
    }

    /**
     * Get createdOn
     *
     * @return createdOn
     */
    @Valid
    @Schema(name = "createdOn", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("createdOn")
    public LocalDateTime getCreatedOn() {
        return createdOn;
    }

    public void setCreatedOn(LocalDateTime createdOn) {
        this.createdOn = createdOn;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NotificationVTO notificationVTO = (NotificationVTO) o;
        return Objects.equals(this.id, notificationVTO.id)
                && Objects.equals(this.recipientUserId, notificationVTO.recipientUserId)
                && Objects.equals(this.eventType, notificationVTO.eventType)
                && Objects.equals(this.title, notificationVTO.title)
                && Objects.equals(this.message, notificationVTO.message)
                && Objects.equals(this.targetUrl, notificationVTO.targetUrl)
                && Objects.equals(this.isRead, notificationVTO.isRead)
                && Objects.equals(this.readOn, notificationVTO.readOn)
                && Objects.equals(this.createdOn, notificationVTO.createdOn);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, recipientUserId, eventType, title, message, targetUrl, isRead, readOn, createdOn);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NotificationVTO {\n");
        sb.append("    id: ").append(toIndentedString(id)).append("\n");
        sb.append("    recipientUserId: ").append(toIndentedString(recipientUserId)).append("\n");
        sb.append("    eventType: ").append(toIndentedString(eventType)).append("\n");
        sb.append("    title: ").append(toIndentedString(title)).append("\n");
        sb.append("    message: ").append(toIndentedString(message)).append("\n");
        sb.append("    targetUrl: ").append(toIndentedString(targetUrl)).append("\n");
        sb.append("    isRead: ").append(toIndentedString(isRead)).append("\n");
        sb.append("    readOn: ").append(toIndentedString(readOn)).append("\n");
        sb.append("    createdOn: ").append(toIndentedString(createdOn)).append("\n");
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
