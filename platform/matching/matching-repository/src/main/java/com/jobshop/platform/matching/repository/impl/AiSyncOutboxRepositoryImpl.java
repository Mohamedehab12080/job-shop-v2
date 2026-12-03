package com.jobshop.platform.matching.repository.impl;

import com.jobshop.platform.matching.api.repository.AiSyncOutboxRepository;
import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import com.jobshop.platform.matching.model.filter.AiSyncOutboxSearchFilter;
import com.jobshop.platform.matching.repository.jpa.AiSyncOutboxJPARepository;
import com.jobshop.platform.matching.repository.query.AiSyncOutboxQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class AiSyncOutboxRepositoryImpl implements AiSyncOutboxRepository {
    private final AiSyncOutboxJPARepository jpaRepository;
    private final AiSyncOutboxQueryBuilder queryBuilder;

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

    @Override
    public List<AiSyncOutbox> selectAllByFilters(AiSyncOutboxSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new AiSyncOutboxSearchFilter());
    }

    @Override
    public Long countAllByFilters(AiSyncOutboxSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new AiSyncOutboxSearchFilter());
    }
}
