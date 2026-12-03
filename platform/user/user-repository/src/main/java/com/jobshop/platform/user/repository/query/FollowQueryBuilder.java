package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.Follow;
import com.jobshop.platform.user.model.filter.FollowSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FollowQueryBuilder extends AbstractQueryBuilderV2<Follow, FollowSearchFilter> {

    public FollowQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(FollowSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addCreationFilters(conditions, filter);
        if (filter.getFollowerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("followerId")
                    .value(filter.getFollowerId())
                    .condition("item.follower.id = :PH")
                    .build());
        }
        if (filter.getFollowingId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("followingId")
                    .value(filter.getFollowingId())
                    .condition("item.following.id = :PH")
                    .build());
        }
        return conditions;
    }
}
