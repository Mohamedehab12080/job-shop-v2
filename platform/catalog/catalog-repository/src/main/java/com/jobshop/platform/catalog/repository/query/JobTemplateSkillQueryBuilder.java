package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.JobTemplateSkill;
import com.jobshop.platform.catalog.model.filter.JobTemplateSkillSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobTemplateSkillQueryBuilder extends AbstractQueryBuilderV2<JobTemplateSkill, JobTemplateSkillSearchFilter> {

    public JobTemplateSkillQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobTemplateSkillSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addCreationFilters(conditions, filter);
        if (filter.getJobTemplateId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateId")
                    .value(filter.getJobTemplateId())
                    .condition("item.jobTemplate.id = :PH")
                    .build());
        }
        if (filter.getJobTemplateIds() != null && !filter.getJobTemplateIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateIds")
                    .value(filter.getJobTemplateIds())
                    .condition("item.jobTemplate.id IN :PH")
                    .build());
        }
        if (filter.getSkillId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("skillId")
                    .value(filter.getSkillId())
                    .condition("item.skill.id = :PH")
                    .build());
        }
        return conditions;
    }
}
