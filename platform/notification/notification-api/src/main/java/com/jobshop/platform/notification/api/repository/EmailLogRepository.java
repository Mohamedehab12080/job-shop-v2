package com.jobshop.platform.notification.api.repository;

import com.jobshop.platform.notification.model.entity.EmailLog;
import com.jobshop.platform.notification.model.filter.EmailLogSearchFilter;

import java.util.List;

public interface EmailLogRepository {
    EmailLog insert(EmailLog emailLog);

    List<EmailLog> selectAllByFilters(EmailLogSearchFilter filter);

    Long countAllByFilters(EmailLogSearchFilter filter);
}
