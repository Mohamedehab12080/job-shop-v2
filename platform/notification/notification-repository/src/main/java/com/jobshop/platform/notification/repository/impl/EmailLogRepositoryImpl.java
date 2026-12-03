package com.jobshop.platform.notification.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.notification.api.repository.EmailLogRepository;
import com.jobshop.platform.notification.model.entity.EmailLog;
import com.jobshop.platform.notification.repository.jpa.EmailLogJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

@Repository
@LogClass
@RequiredArgsConstructor
public class EmailLogRepositoryImpl implements EmailLogRepository {
    private final EmailLogJPARepository jpaRepository;

    @Override
    public EmailLog insert(EmailLog emailLog) {
        return jpaRepository.save(emailLog);
    }
}
