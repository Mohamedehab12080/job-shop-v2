package com.jobshop.platform.application.repository.impl;

import com.jobshop.platform.application.api.repository.ApplicationCvRepository;
import com.jobshop.platform.application.model.entity.ApplicationCv;
import com.jobshop.platform.application.model.filter.ApplicationCvSearchFilter;
import com.jobshop.platform.application.repository.jpa.ApplicationCvJPARepository;
import com.jobshop.platform.application.repository.query.ApplicationCvQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

@Repository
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
        return jpaRepository.findByApplicationId(applicationId);
    }

    @Override
    public List<ApplicationCv> selectByApplicationIds(Collection<Long> applicationIds) {
        if (applicationIds == null || applicationIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByApplicationIdIn(applicationIds);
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
