package com.jobshop.platform.notification.api.repository;

import com.jobshop.platform.notification.model.entity.EmailLog;

public interface EmailLogRepository {
    EmailLog insert(EmailLog emailLog);
}
