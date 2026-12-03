package com.jobshop.platform.application.api.repository;

import com.jobshop.platform.application.model.entity.ApplicationSkill;
import com.jobshop.platform.application.model.filter.ApplicationSkillSearchFilter;

import java.util.Collection;
import java.util.List;

public interface ApplicationSkillRepository {
    List<ApplicationSkill> insertAll(List<ApplicationSkill> skills);

    List<ApplicationSkill> selectByApplicationId(Long applicationId);

    List<ApplicationSkill> selectByApplicationIds(Collection<Long> applicationIds);

    List<ApplicationSkill> selectAllByFilters(ApplicationSkillSearchFilter filter);

    Long countAllByFilters(ApplicationSkillSearchFilter filter);
}
