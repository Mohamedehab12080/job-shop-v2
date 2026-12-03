package com.jobshop.platform.application.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.application.model.entity.ApplicationCv;
import com.jobshop.platform.application.model.entity.ApplicationCv_;
import com.jobshop.platform.application.model.entity.Application_;
import com.jobshop.platform.application.model.filter.ApplicationCvSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ApplicationCvQueryBuilder extends AbstractQueryBuilderV2<ApplicationCv, ApplicationCvSearchFilter> {

    public ApplicationCvQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(ApplicationCvSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getApplicationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("applicationId")
                    .value(filter.getApplicationId())
                    .condition(path(ApplicationCv_.APPLICATION, Application_.ID) + " = :PH")
                    .build());
        }
        if (filter.getApplicationIds() != null && !filter.getApplicationIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("applicationIds")
                    .value(filter.getApplicationIds())
                    .condition(path(ApplicationCv_.APPLICATION, Application_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getSourceCvId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("sourceCvId")
                    .value(filter.getSourceCvId())
                    .condition(path(ApplicationCv_.SOURCE_CV_ID) + " = :PH")
                    .build());
        }
        if (filter.getFileName() != null && !filter.getFileName().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fileName")
                    .value("%" + filter.getFileName().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(ApplicationCv_.FILE_NAME) + ") LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
