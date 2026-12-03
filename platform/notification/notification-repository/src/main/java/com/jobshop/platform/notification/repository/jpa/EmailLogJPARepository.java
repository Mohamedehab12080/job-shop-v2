package com.jobshop.platform.notification.repository.jpa;

import com.jobshop.platform.notification.model.entity.EmailLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EmailLogJPARepository extends JpaRepository<EmailLog, Long> {
}
