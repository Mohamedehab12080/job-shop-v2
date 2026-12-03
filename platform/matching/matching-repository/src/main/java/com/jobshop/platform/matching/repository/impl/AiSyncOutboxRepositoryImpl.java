package com.jobshop.platform.matching.repository.impl;

import com.jobshop.platform.matching.api.repository.AiSyncOutboxRepository;
import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import com.jobshop.platform.matching.repository.jpa.AiSyncOutboxJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class AiSyncOutboxRepositoryImpl implements AiSyncOutboxRepository {
    private final AiSyncOutboxJPARepository jpaRepository;

    @Override
    public AiSyncOutbox save(AiSyncOutbox outbox) {
        return jpaRepository.save(outbox);
    }

    @Override
    public List<AiSyncOutbox> selectByPostId(Long postId) {
        return jpaRepository.findByPostIdOrderByCreatedOnDesc(postId);
    }

    @Override
    public List<AiSyncOutbox> selectBySyncStatus(String syncStatus) {
        return jpaRepository.findBySyncStatusOrderByCreatedOnAsc(syncStatus);
    }
}
