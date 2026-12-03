package com.jobshop.platform.application.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.filter.ApplicationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class ApplicationQueryBuilder extends AbstractQueryBuilderV2<Application, ApplicationSearchFilter> {

    public ApplicationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(ApplicationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addActivationFilters(conditions, filter);
        addSoftDeletionFilters(conditions, filter);
        addCreationFilters(conditions, filter);

        if (filter.getJobSeekerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobSeekerId")
                    .value(filter.getJobSeekerId())
                    .condition("item.jobSeekerId = :PH")
                    .build());
        }
        if (filter.getPostId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postId")
                    .value(filter.getPostId())
                    .condition("item.postId = :PH")
                    .build());
        }
        if (filter.getStatus() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("status")
                    .value(filter.getStatus())
                    .condition("item.status = :PH")
                    .build());
        }
        if (filter.getExcludedStatus() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("excludedStatus")
                    .value(filter.getExcludedStatus())
                    .condition("item.status <> :PH")
                    .build());
        }
        if (filter.getMinMatchPercentage() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("minMatchPercentage")
                    .value(filter.getMinMatchPercentage())
                    .condition("item.matchPercentage >= :PH")
                    .build());
        }
        return conditions;
    }
}
