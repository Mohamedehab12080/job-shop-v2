package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.User;
import com.jobshop.platform.user.model.filter.UserSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class UserQueryBuilder extends AbstractQueryBuilderV2<User, UserSearchFilter> {

    public UserQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(UserSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getQuery() != null && !filter.getQuery().isBlank()) {
            String like = "%" + filter.getQuery().trim().toLowerCase() + "%";
            conditions.add(QBCondition.builder()
                    .placeHolder("queryText")
                    .value(like)
                    .condition("(LOWER(item.userName) LIKE :PH OR LOWER(item.email) LIKE :PH)")
                    .build());
        }
        if (filter.getRole() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("role")
                    .value(filter.getRole())
                    .condition("item.role = :PH")
                    .build());
        }
        if (filter.getIsEnabled() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("isEnabled")
                    .value(filter.getIsEnabled())
                    .condition("item.isEnabled = :PH")
                    .build());
        }
        if (filter.getIsDeleted() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("isDeleted")
                    .value(filter.getIsDeleted())
                    .condition("item.softDeletion.isDeleted = :PH")
                    .build());
        }
        return conditions;
    }
}
