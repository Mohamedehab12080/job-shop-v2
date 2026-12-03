package com.jobshop.platform.notification.api.service;

import com.jobshop.platform.notification.model.enums.NotificationType;

public interface EmailDispatchService {
    void sendEmail(Long recipientUserId, String recipientEmail, NotificationType eventType, String subject, String htmlBody);
}
