package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.PasswordResetToken;
import com.jobshop.platform.user.model.entity.PasswordResetToken_;
import com.jobshop.platform.user.model.entity.User_;
import com.jobshop.platform.user.model.filter.PasswordResetTokenSearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PasswordResetTokenQueryBuilder
        extends AbstractQueryBuilderV2<PasswordResetToken, PasswordResetTokenSearchFilter> {

    public PasswordResetTokenQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(PasswordResetTokenSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getToken() != null && !filter.getToken().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("token")
                    .value(filter.getToken().trim())
                    .condition(path(PasswordResetToken_.TOKEN) + " = :PH")
                    .build());
        }
        if (filter.getUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("userId")
                    .value(filter.getUserId())
                    .condition(path(PasswordResetToken_.USER, User_.ID) + " = :PH")
                    .build());
        }
        if (Boolean.TRUE.equals(filter.getOnlyUnused())) {
            conditions.add(QBCondition.builder()
                    .condition(path(PasswordResetToken_.USED_ON) + " IS NULL")
                    .build());
        }
        if (filter.getExpiresAfter() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("expiresAfter")
                    .value(filter.getExpiresAfter())
                    .condition(path(PasswordResetToken_.EXPIRES_ON) + " >= :PH")
                    .build());
        }
        return conditions;
    }

    @Override
    public void setParameters(TypedQuery<?> query, List<QBCondition> conditions) {
        super.setParameters(query, conditions.stream()
                .filter(condition -> condition.getPlaceHolder() != null)
                .toList());
    }
}
