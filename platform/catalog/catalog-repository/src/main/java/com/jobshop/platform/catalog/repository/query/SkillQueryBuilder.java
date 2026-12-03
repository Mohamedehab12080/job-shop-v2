package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.platform.catalog.model.entity.Skill;
import com.jobshop.platform.catalog.model.entity.Skill_;
import com.jobshop.platform.catalog.model.filter.SkillSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

@Component
public class SkillQueryBuilder extends AbstractCatalogQueryBuilder<Skill, SkillSearchFilter> {

    public SkillQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context, Skill.class, SkillSearchFilter.class);
    }

    @Override
    protected String idPath() {
        return path(Skill_.ID);
    }
}
