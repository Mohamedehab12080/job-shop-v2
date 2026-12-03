package com.jobshop.platform.matching.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.matching.api.repository.AiSyncOutboxRepository;
import com.jobshop.platform.matching.model.entity.AiSyncOutbox;
import com.jobshop.platform.matching.model.filter.AiSyncOutboxSearchFilter;
import com.jobshop.platform.matching.repository.jpa.AiSyncOutboxJPARepository;
import com.jobshop.platform.matching.repository.query.AiSyncOutboxQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@LogClass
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
        if (postId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(AiSyncOutboxSearchFilter.builder()
                .postId(postId)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(AiSyncOutboxSearchFilter.OrderByAttributes.CREATED_ON, OrderDirections.DESC))
                .build());
    }

    @Override
    public List<AiSyncOutbox> selectBySyncStatus(String syncStatus) {
        if (syncStatus == null || syncStatus.isBlank()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(AiSyncOutboxSearchFilter.builder()
                .syncStatus(syncStatus)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(AiSyncOutboxSearchFilter.OrderByAttributes.CREATED_ON, OrderDirections.ASC))
                .build());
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
