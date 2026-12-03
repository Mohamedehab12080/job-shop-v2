package com.jobshop.platform.notification.model.dto;

import com.jobshop.platform.notification.model.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class NotificationVTO {
    private Long id;
    private Long recipientUserId;
    private NotificationType eventType;
    private String title;
    private String message;
    private String targetUrl;
    private Boolean isRead;
    private LocalDateTime readOn;
    private LocalDateTime createdOn;
}
