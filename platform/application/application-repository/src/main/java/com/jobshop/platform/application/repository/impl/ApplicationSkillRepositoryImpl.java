package com.jobshop.platform.application.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.lib.sql.db.adapter.model.dto.SortingInfo;
import com.jobshop.lib.sql.db.adapter.model.generated.OrderDirections;
import com.jobshop.platform.application.api.repository.ApplicationSkillRepository;
import com.jobshop.platform.application.model.entity.ApplicationSkill;
import com.jobshop.platform.application.model.filter.ApplicationSkillSearchFilter;
import com.jobshop.platform.application.repository.jpa.ApplicationSkillJPARepository;
import com.jobshop.platform.application.repository.query.ApplicationSkillQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;

@Repository
@LogClass
@RequiredArgsConstructor
public class ApplicationSkillRepositoryImpl implements ApplicationSkillRepository {

    private final ApplicationSkillJPARepository jpaRepository;
    private final ApplicationSkillQueryBuilder queryBuilder;

    @Override
    public List<ApplicationSkill> insertAll(List<ApplicationSkill> skills) {
        return jpaRepository.saveAll(skills);
    }

    @Override
    public List<ApplicationSkill> selectByApplicationId(Long applicationId) {
        if (applicationId == null) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(ApplicationSkillSearchFilter.builder()
                .applicationId(applicationId)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(ApplicationSkillSearchFilter.OrderByAttributes.ID, OrderDirections.ASC))
                .build());
    }

    @Override
    public List<ApplicationSkill> selectByApplicationIds(Collection<Long> applicationIds) {
        if (applicationIds == null || applicationIds.isEmpty()) {
            return List.of();
        }
        return queryBuilder.selectAllByFilters(ApplicationSkillSearchFilter.builder()
                .applicationIds(applicationIds)
                .pagination(PaginationInfo.noPagination())
                .sorting(new SortingInfo<>(ApplicationSkillSearchFilter.OrderByAttributes.ID, OrderDirections.ASC))
                .build());
    }

    @Override
    public List<ApplicationSkill> selectAllByFilters(ApplicationSkillSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new ApplicationSkillSearchFilter());
    }

    @Override
    public Long countAllByFilters(ApplicationSkillSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new ApplicationSkillSearchFilter());
    }
}
