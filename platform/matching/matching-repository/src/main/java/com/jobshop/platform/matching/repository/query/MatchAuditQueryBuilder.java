package com.jobshop.platform.matching.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.matching.model.entity.MatchAudit;
import com.jobshop.platform.matching.model.entity.MatchAudit_;
import com.jobshop.platform.matching.model.filter.MatchAuditSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MatchAuditQueryBuilder extends AbstractQueryBuilderV2<MatchAudit, MatchAuditSearchFilter> {

    public MatchAuditQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(MatchAuditSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getJobSeekerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobSeekerId")
                    .value(filter.getJobSeekerId())
                    .condition(path(MatchAudit_.JOB_SEEKER_ID) + " = :PH")
                    .build());
        }
        if (filter.getPostId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postId")
                    .value(filter.getPostId())
                    .condition(path(MatchAudit_.POST_ID) + " = :PH")
                    .build());
        }
        if (filter.getEligible() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("eligible")
                    .value(filter.getEligible())
                    .condition(path(MatchAudit_.ELIGIBLE) + " = :PH")
                    .build());
        }
        if (filter.getMinPercentage() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("minPercentage")
                    .value(filter.getMinPercentage())
                    .condition(path(MatchAudit_.MATCH_PERCENTAGE) + " >= :PH")
                    .build());
        }
        return conditions;
    }
}
