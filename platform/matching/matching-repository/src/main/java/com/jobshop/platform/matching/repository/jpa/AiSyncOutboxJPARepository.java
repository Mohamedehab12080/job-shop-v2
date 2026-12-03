package com.jobshop.platform.matching.repository.jpa;

import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AiSyncOutboxJPARepository extends JpaRepository<AiSyncOutbox, Long> {
    List<AiSyncOutbox> findByPostIdOrderByCreatedOnDesc(Long postId);

    List<AiSyncOutbox> findBySyncStatusOrderByCreatedOnAsc(String syncStatus);
}
