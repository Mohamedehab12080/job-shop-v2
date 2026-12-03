package com.jobshop.platform.application.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.application.model.entity.ApplicationSkill;
import com.jobshop.platform.application.model.filter.ApplicationSkillSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ApplicationSkillQueryBuilder extends AbstractQueryBuilderV2<ApplicationSkill, ApplicationSkillSearchFilter> {

    public ApplicationSkillQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(ApplicationSkillSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getApplicationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("applicationId")
                    .value(filter.getApplicationId())
                    .condition("item.application.id = :PH")
                    .build());
        }
        if (filter.getApplicationIds() != null && !filter.getApplicationIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("applicationIds")
                    .value(filter.getApplicationIds())
                    .condition("item.application.id IN :PH")
                    .build());
        }
        if (filter.getSkillId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("skillId")
                    .value(filter.getSkillId())
                    .condition("item.skillId = :PH")
                    .build());
        }
        if (filter.getMatched() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("matched")
                    .value(filter.getMatched())
                    .condition("item.matched = :PH")
                    .build());
        }
        return conditions;
    }
}
