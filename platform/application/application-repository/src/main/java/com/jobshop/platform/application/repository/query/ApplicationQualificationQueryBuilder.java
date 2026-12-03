package com.jobshop.platform.application.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.application.model.entity.ApplicationQualification;
import com.jobshop.platform.application.model.entity.ApplicationQualification_;
import com.jobshop.platform.application.model.entity.Application_;
import com.jobshop.platform.application.model.filter.ApplicationQualificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ApplicationQualificationQueryBuilder
        extends AbstractQueryBuilderV2<ApplicationQualification, ApplicationQualificationSearchFilter> {

    public ApplicationQualificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(ApplicationQualificationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getApplicationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("applicationId")
                    .value(filter.getApplicationId())
                    .condition(path(ApplicationQualification_.APPLICATION, Application_.ID) + " = :PH")
                    .build());
        }
        if (filter.getApplicationIds() != null && !filter.getApplicationIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("applicationIds")
                    .value(filter.getApplicationIds())
                    .condition(path(ApplicationQualification_.APPLICATION, Application_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getQualificationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationId")
                    .value(filter.getQualificationId())
                    .condition(path(ApplicationQualification_.QUALIFICATION_ID) + " = :PH")
                    .build());
        }
        if (filter.getMatched() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("matched")
                    .value(filter.getMatched())
                    .condition(path(ApplicationQualification_.MATCHED) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
