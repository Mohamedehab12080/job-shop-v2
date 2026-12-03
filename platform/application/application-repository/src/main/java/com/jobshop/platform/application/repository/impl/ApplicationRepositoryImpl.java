package com.jobshop.platform.application.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.application.api.repository.ApplicationRepository;
import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.enums.ApplicationStatus;
import com.jobshop.platform.application.model.filter.ApplicationSearchFilter;
import com.jobshop.platform.application.repository.jpa.ApplicationJPARepository;
import com.jobshop.platform.application.repository.query.ApplicationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class ApplicationRepositoryImpl implements ApplicationRepository {

    private final ApplicationJPARepository jpaRepository;
    private final ApplicationQueryBuilder queryBuilder;

    @Override
    public Application insert(Application application) {
        return jpaRepository.save(application);
    }

    @Override
    public Application update(Application application) {
        return jpaRepository.save(application);
    }

    @Override
    public Optional<Application> selectById(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(ApplicationSearchFilter.builder()
                        .id(id)
                        .isDeleted(false)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public Optional<Application> selectByJobSeekerIdAndPostId(Long jobSeekerId, Long postId) {
        if (jobSeekerId == null || postId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(ApplicationSearchFilter.builder()
                        .jobSeekerId(jobSeekerId)
                        .postId(postId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public boolean existsActiveByJobSeekerIdAndPostId(Long jobSeekerId, Long postId) {
        if (jobSeekerId == null || postId == null) {
            return false;
        }
        return queryBuilder.countAllByFilters(ApplicationSearchFilter.builder()
                .jobSeekerId(jobSeekerId)
                .postId(postId)
                .isDeleted(false)
                .excludedStatus(ApplicationStatus.WITHDRAWN)
                .build()) > 0;
    }

    @Override
    public List<Application> selectByJobSeekerIdPaged(Long jobSeekerId, int page, int size) {
        if (jobSeekerId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(ApplicationSearchFilter.builder()
                .jobSeekerId(jobSeekerId)
                .isDeleted(false)
                .pagination(PaginationInfo.builder().pageNum(page).pageSize(size).build())
                .sorting(new SortingInfo<>(ApplicationSearchFilter.OrderByAttributes.CREATION_DATE, OrderDirections.DESC))
                .build());
    }

    @Override
    public long countByJobSeekerId(Long jobSeekerId) {
        if (jobSeekerId == null) {
            return 0L;
        }
        return queryBuilder.countAllByFilters(ApplicationSearchFilter.builder()
                .jobSeekerId(jobSeekerId)
                .isDeleted(false)
                .build());
    }

    @Override
    public List<Application> selectByPostIdOrderByMatchDesc(Long postId) {
        if (postId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(ApplicationSearchFilter.builder()
                .postId(postId)
                .isDeleted(false)
                .excludedStatus(ApplicationStatus.WITHDRAWN)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(ApplicationSearchFilter.OrderByAttributes.MATCH_PERCENTAGE, OrderDirections.DESC))
                .build());
    }

    @Override
    public List<Application> selectAllByFilters(ApplicationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new ApplicationSearchFilter());
    }

    @Override
    public Long countAllByFilters(ApplicationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new ApplicationSearchFilter());
    }
}
