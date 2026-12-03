package com.jobshop.platform.application.api.repository;

import com.jobshop.platform.application.model.entity.ApplicationSkill;

import java.util.Collection;
import java.util.List;

public interface ApplicationSkillRepository {
    List<ApplicationSkill> insertAll(List<ApplicationSkill> skills);

    List<ApplicationSkill> selectByApplicationId(Long applicationId);

    List<ApplicationSkill> selectByApplicationIds(Collection<Long> applicationIds);
}
