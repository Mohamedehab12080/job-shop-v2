package com.jobshop.platform.catalog.api.service;

import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.generated.SkillDTO;
import com.jobshop.platform.catalog.model.generated.SkillVTO;

import java.util.Collection;
import java.util.List;

public interface SkillService {
    SkillVTO createSkill(SkillDTO request);

    List<SkillVTO> getSkills(String query, int page, int size);

    SkillVTO getSkillById(Long id);

    Skill getSkillValidated(Long id);

    List<Skill> getSkillsValidated(Collection<Long> ids);
}
