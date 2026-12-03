package com.jobshop.platform.notification.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.notification.api.repository.EmailLogRepository;
import com.jobshop.platform.notification.model.entity.EmailLog;
import com.jobshop.platform.notification.model.filter.EmailLogSearchFilter;
import com.jobshop.platform.notification.repository.jpa.EmailLogJPARepository;
import com.jobshop.platform.notification.repository.query.EmailLogQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@LogClass
@RequiredArgsConstructor
public class EmailLogRepositoryImpl implements EmailLogRepository {
    private final EmailLogJPARepository jpaRepository;
    private final EmailLogQueryBuilder queryBuilder;

    @Override
    public EmailLog insert(EmailLog emailLog) {
        return jpaRepository.save(emailLog);
    }

    @Override
    public List<EmailLog> selectAllByFilters(EmailLogSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new EmailLogSearchFilter());
    }

    @Override
    public Long countAllByFilters(EmailLogSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new EmailLogSearchFilter());
    }
}
