package com.jobshop.platform.application.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.application.api.repository.ApplicationCvRepository;
import com.jobshop.platform.application.model.entity.ApplicationCv;
import com.jobshop.platform.application.model.filter.ApplicationCvSearchFilter;
import com.jobshop.platform.application.repository.jpa.ApplicationCvJPARepository;
import com.jobshop.platform.application.repository.query.ApplicationCvQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class ApplicationCvRepositoryImpl implements ApplicationCvRepository {

    private final ApplicationCvJPARepository jpaRepository;
    private final ApplicationCvQueryBuilder queryBuilder;

    @Override
    public ApplicationCv insert(ApplicationCv cv) {
        return jpaRepository.save(cv);
    }

    @Override
    public Optional<ApplicationCv> selectByApplicationId(Long applicationId) {
        if (applicationId == null) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(ApplicationCvSearchFilter.builder()
                        .applicationId(applicationId)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<ApplicationCv> selectByApplicationIds(Collection<Long> applicationIds) {
        if (applicationIds == null || applicationIds.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(ApplicationCvSearchFilter.builder()
                .applicationIds(applicationIds)
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<ApplicationCv> selectAllByFilters(ApplicationCvSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new ApplicationCvSearchFilter());
    }

    @Override
    public Long countAllByFilters(ApplicationCvSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new ApplicationCvSearchFilter());
    }
}
