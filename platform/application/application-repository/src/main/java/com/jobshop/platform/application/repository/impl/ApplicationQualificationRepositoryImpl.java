package com.jobshop.platform.application.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.application.api.repository.ApplicationQualificationRepository;
import com.jobshop.platform.application.model.entity.ApplicationQualification;
import com.jobshop.platform.application.model.filter.ApplicationQualificationSearchFilter;
import com.jobshop.platform.application.repository.jpa.ApplicationQualificationJPARepository;
import com.jobshop.platform.application.repository.query.ApplicationQualificationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
@LogClass
@RequiredArgsConstructor
public class ApplicationQualificationRepositoryImpl implements ApplicationQualificationRepository {

    private final ApplicationQualificationJPARepository jpaRepository;
    private final ApplicationQualificationQueryBuilder queryBuilder;

    @Override
    public List<ApplicationQualification> insertAll(List<ApplicationQualification> qualifications) {
        return jpaRepository.saveAll(qualifications);
    }

    @Override
    public List<ApplicationQualification> selectByApplicationId(Long applicationId) {
        if (applicationId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(ApplicationQualificationSearchFilter.builder()
                .applicationId(applicationId)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(ApplicationQualificationSearchFilter.OrderByAttributes.ID, OrderDirections.ASC))
                .build());
    }

    @Override
    public List<ApplicationQualification> selectByApplicationIds(Collection<Long> applicationIds) {
        if (applicationIds == null || applicationIds.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(ApplicationQualificationSearchFilter.builder()
                .applicationIds(applicationIds)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(ApplicationQualificationSearchFilter.OrderByAttributes.ID, OrderDirections.ASC))
                .build());
    }

    @Override
    public List<ApplicationQualification> selectAllByFilters(ApplicationQualificationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new ApplicationQualificationSearchFilter());
    }

    @Override
    public Long countAllByFilters(ApplicationQualificationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new ApplicationQualificationSearchFilter());
    }
}
