package com.jobshop.platform.notification.api.service;

import com.jobshop.platform.notification.model.enums.NotificationType;
import com.jobshop.platform.notification.model.generated.NotificationPageVTO;
import com.jobshop.platform.notification.model.generated.NotificationVTO;

public interface NotificationService {
    NotificationPageVTO getOwnNotifications(Boolean unreadOnly, int page, int size);

    NotificationVTO markAsRead(Long notificationId);

    int markAllAsRead();

    NotificationVTO createNotificationIdempotent(
            Long recipientUserId,
            NotificationType eventType,
            String title,
            String message,
            String targetUrl,
            String sourceEventKey
    );
}
