package com.jobshop.platform.notification.model.generated;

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
 * NotificationPageVTO
 */
@lombok.Builder
@lombok.AllArgsConstructor
@lombok.NoArgsConstructor

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", comments = "Generator version: 7.6.0")
public class NotificationPageVTO implements Serializable {

    private static final long serialVersionUID = 1L;

    @Valid
    private List<@Valid NotificationVTO> notifications = new ArrayList<>();

    private Long unreadCount;

    private Long totalCount;

    public NotificationPageVTO notifications(List<@Valid NotificationVTO> notifications) {
        this.notifications = notifications;
        return this;
    }

    public NotificationPageVTO addNotificationsItem(NotificationVTO notificationsItem) {
        if (this.notifications == null) {
            this.notifications = new ArrayList<>();
        }
        this.notifications.add(notificationsItem);
        return this;
    }

    /**
     * Get notifications
     *
     * @return notifications
     */
    @Valid
    @Schema(name = "notifications", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("notifications")
    public List<@Valid NotificationVTO> getNotifications() {
        return notifications;
    }

    public void setNotifications(List<@Valid NotificationVTO> notifications) {
        this.notifications = notifications;
    }

    public NotificationPageVTO unreadCount(Long unreadCount) {
        this.unreadCount = unreadCount;
        return this;
    }

    /**
     * Get unreadCount
     *
     * @return unreadCount
     */

    @Schema(name = "unreadCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("unreadCount")
    public Long getUnreadCount() {
        return unreadCount;
    }

    public void setUnreadCount(Long unreadCount) {
        this.unreadCount = unreadCount;
    }

    public NotificationPageVTO totalCount(Long totalCount) {
        this.totalCount = totalCount;
        return this;
    }

    /**
     * Get totalCount
     *
     * @return totalCount
     */

    @Schema(name = "totalCount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
    @JsonProperty("totalCount")
    public Long getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        NotificationPageVTO notificationPageVTO = (NotificationPageVTO) o;
        return Objects.equals(this.notifications, notificationPageVTO.notifications)
                && Objects.equals(this.unreadCount, notificationPageVTO.unreadCount)
                && Objects.equals(this.totalCount, notificationPageVTO.totalCount);
    }

    @Override
    public int hashCode() {
        return Objects.hash(notifications, unreadCount, totalCount);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("class NotificationPageVTO {\n");
        sb.append("    notifications: ").append(toIndentedString(notifications)).append("\n");
        sb.append("    unreadCount: ").append(toIndentedString(unreadCount)).append("\n");
        sb.append("    totalCount: ").append(toIndentedString(totalCount)).append("\n");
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
