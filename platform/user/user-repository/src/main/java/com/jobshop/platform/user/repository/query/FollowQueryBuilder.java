package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.Follow;
import com.jobshop.platform.user.model.entity.Follow_;
import com.jobshop.platform.user.model.entity.User_;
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
    public String joinQuery(FollowSearchFilter filter) {
        if (filter == null) {
            return "";
        }
        StringBuilder joins = new StringBuilder();
        if (Boolean.TRUE.equals(filter.getFetchFollower())) {
            joins.append("JOIN FETCH ").append(path(Follow_.FOLLOWER)).append(' ');
        }
        if (Boolean.TRUE.equals(filter.getFetchFollowing())) {
            joins.append("JOIN FETCH ").append(path(Follow_.FOLLOWING)).append(' ');
        }
        return joins.toString();
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(FollowSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getFollowerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("followerId")
                    .value(filter.getFollowerId())
                    .condition(path(Follow_.FOLLOWER, User_.ID) + " = :PH")
                    .build());
        }
        if (filter.getFollowingId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("followingId")
                    .value(filter.getFollowingId())
                    .condition(path(Follow_.FOLLOWING, User_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
