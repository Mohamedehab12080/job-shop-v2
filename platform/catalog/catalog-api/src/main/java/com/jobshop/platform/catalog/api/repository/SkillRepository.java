package com.jobshop.platform.catalog.api.repository;

import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.filter.SkillSearchFilter;

public interface SkillRepository extends CatalogItemRepository<Skill, SkillSearchFilter> {
}
