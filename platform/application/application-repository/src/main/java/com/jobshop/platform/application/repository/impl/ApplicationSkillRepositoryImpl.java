package com.jobshop.platform.application.repository.impl;

import com.jobshop.platform.application.api.repository.ApplicationSkillRepository;
import com.jobshop.platform.application.model.entity.ApplicationSkill;
import com.jobshop.platform.application.model.filter.ApplicationSkillSearchFilter;
import com.jobshop.platform.application.repository.jpa.ApplicationSkillJPARepository;
import com.jobshop.platform.application.repository.query.ApplicationSkillQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

@Repository
@RequiredArgsConstructor
public class ApplicationSkillRepositoryImpl implements ApplicationSkillRepository {
    private final ApplicationSkillJPARepository jpaRepository;
    private final ApplicationSkillQueryBuilder queryBuilder;

    @Override
    public List<ApplicationSkill> insertAll(List<ApplicationSkill> skills) {
        if (skills == null || skills.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.saveAll(skills);
    }

    @Override
    public List<ApplicationSkill> selectByApplicationId(Long applicationId) {
        return jpaRepository.findByApplicationIdOrderByIdAsc(applicationId);
    }

    @Override
    public List<ApplicationSkill> selectByApplicationIds(Collection<Long> applicationIds) {
        if (applicationIds == null || applicationIds.isEmpty()) {
            return Collections.emptyList();
        }
        return jpaRepository.findByApplicationIdInOrderByIdAsc(applicationIds);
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
