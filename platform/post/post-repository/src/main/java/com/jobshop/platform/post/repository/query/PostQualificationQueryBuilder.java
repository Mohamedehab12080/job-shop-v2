package com.jobshop.platform.post.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.post.model.entity.PostQualification;
import com.jobshop.platform.post.model.entity.PostQualification_;
import com.jobshop.platform.post.model.entity.Post_;
import com.jobshop.platform.post.model.filter.PostQualificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PostQualificationQueryBuilder
        extends AbstractQueryBuilderV2<PostQualification, PostQualificationSearchFilter> {

    public PostQualificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(PostQualificationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getPostId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postId")
                    .value(filter.getPostId())
                    .condition(path(PostQualification_.POST, Post_.ID) + " = :PH")
                    .build());
        }
        if (filter.getPostIds() != null && !filter.getPostIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postIds")
                    .value(filter.getPostIds())
                    .condition(path(PostQualification_.POST, Post_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getQualificationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationId")
                    .value(filter.getQualificationId())
                    .condition(path(PostQualification_.QUALIFICATION_ID) + " = :PH")
                    .build());
        }
        if (filter.getQualificationName() != null && !filter.getQualificationName().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationName")
                    .value("%" + filter.getQualificationName().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(PostQualification_.QUALIFICATION_NAME) + ") LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
