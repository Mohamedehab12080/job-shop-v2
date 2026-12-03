package com.jobshop.platform.catalog.repository.impl;

import com.jobshop.platform.catalog.api.repository.SkillRepository;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.filter.SkillSearchFilter;
import com.jobshop.platform.catalog.repository.jpa.SkillJPARepository;
import com.jobshop.platform.catalog.repository.query.SkillQueryBuilder;
import org.springframework.stereotype.Repository;

@Repository
public class SkillRepositoryImpl extends AbstractCatalogRepositoryImpl<Skill, SkillSearchFilter, SkillJPARepository>
        implements SkillRepository {

    public SkillRepositoryImpl(SkillJPARepository jpaRepository, SkillQueryBuilder queryBuilder) {
        super(jpaRepository, queryBuilder);
    }

    @Override
    protected SkillSearchFilter newFilter() {
        return new SkillSearchFilter();
    }
}
