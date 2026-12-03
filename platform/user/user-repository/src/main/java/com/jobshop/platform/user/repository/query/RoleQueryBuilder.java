package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.UsrRole;
import com.jobshop.platform.user.model.entity.UsrRole_;
import com.jobshop.platform.user.model.filter.RoleSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class RoleQueryBuilder extends AbstractQueryBuilderV2<UsrRole, RoleSearchFilter> {

    public RoleQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(RoleSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("id")
                    .value(filter.getId())
                    .condition(path(UsrRole_.ID) + " = :PH")
                    .build());
        }
        if (filter.getRoleName() != null && !filter.getRoleName().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("roleName")
                    .value(filter.getRoleName().trim().toLowerCase())
                    .condition("LOWER(" + path(UsrRole_.ROLE_NAME) + ") = :PH")
                    .build());
        }
        return conditions;
    }
}
