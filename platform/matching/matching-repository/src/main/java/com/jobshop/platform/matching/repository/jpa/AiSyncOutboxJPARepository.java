package com.jobshop.platform.matching.repository.jpa;

import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AiSyncOutboxJPARepository extends JpaRepository<AiSyncOutbox, Long> {
}
