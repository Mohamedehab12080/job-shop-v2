package com.jobshop.platform.application.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.lib.user.adapter.model.entity.CreationAudit_;
import com.jobshop.platform.application.model.entity.Application;
import com.jobshop.platform.application.model.entity.Application_;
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
        super.addActivationFilters(conditions, filter);
        super.addSoftDeletionFilters(conditions, filter);
        super.addCreationFilters(conditions, filter);

        if (filter.getId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("id")
                    .value(filter.getId())
                    .condition(path(Application_.ID) + " = :PH")
                    .build());
        }
        if (filter.getJobSeekerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobSeekerId")
                    .value(filter.getJobSeekerId())
                    .condition(path(Application_.JOB_SEEKER_ID) + " = :PH")
                    .build());
        }
        if (filter.getPostId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postId")
                    .value(filter.getPostId())
                    .condition(path(Application_.POST_ID) + " = :PH")
                    .build());
        }
        if (filter.getStatus() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("status")
                    .value(filter.getStatus())
                    .condition(path(Application_.STATUS) + " = :PH")
                    .build());
        }
        if (filter.getExcludedStatus() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("excludedStatus")
                    .value(filter.getExcludedStatus())
                    .condition(path(Application_.STATUS) + " <> :PH")
                    .build());
        }
        if (filter.getMinMatchPercentage() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("minMatchPercentage")
                    .value(filter.getMinMatchPercentage())
                    .condition(path(Application_.MATCH_PERCENTAGE) + " >= :PH")
                    .build());
        }
        return conditions;
    }

    @Override
    protected String constructOrderStatement(ApplicationSearchFilter filter) {
        String order = super.constructOrderStatement(filter);
        if (filter != null && filter.getSorting() != null
                && ApplicationSearchFilter.OrderByAttributes.MATCH_PERCENTAGE.name().equals(filter.getSorting().getBy())
                && !order.isEmpty()) {
            return order + ", " + path(Application_.CREATION, CreationAudit_.CREATED_ON) + " DESC";
        }
        return order;
    }
}
