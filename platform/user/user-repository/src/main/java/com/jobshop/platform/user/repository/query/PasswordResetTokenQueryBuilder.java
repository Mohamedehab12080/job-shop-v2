package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.PasswordResetToken;
import com.jobshop.platform.user.model.filter.PasswordResetTokenSearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PasswordResetTokenQueryBuilder extends AbstractQueryBuilderV2<PasswordResetToken, PasswordResetTokenSearchFilter> {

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
                    .placeHolder("tokenValue")
                    .value(filter.getToken().trim())
                    .condition("item.token = :PH")
                    .build());
        }
        if (filter.getUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("userId")
                    .value(filter.getUserId())
                    .condition("item.user.id = :PH")
                    .build());
        }
        if (Boolean.TRUE.equals(filter.getOnlyUnused())) {
            conditions.add(QBCondition.builder()
                    .condition("item.usedOn IS NULL")
                    .build());
        }
        if (filter.getExpiresAfter() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("expiresAfter")
                    .value(filter.getExpiresAfter())
                    .condition("item.expiresOn > :PH")
                    .build());
        }
        return conditions;
    }

    @Override
    public void setParameters(TypedQuery<?> query, List<QBCondition> conditions) {
        super.setParameters(query, conditions.stream().filter(c -> c.getPlaceHolder() != null).toList());
    }
}
