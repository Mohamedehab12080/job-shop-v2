package com.jobshop.platform.post.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.post.model.entity.PostField;
import com.jobshop.platform.post.model.filter.PostFieldSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PostFieldQueryBuilder extends AbstractQueryBuilderV2<PostField, PostFieldSearchFilter> {

    public PostFieldQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(PostFieldSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getPostId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postId")
                    .value(filter.getPostId())
                    .condition("item.post.id = :PH")
                    .build());
        }
        if (filter.getPostIds() != null && !filter.getPostIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postIds")
                    .value(filter.getPostIds())
                    .condition("item.post.id IN :PH")
                    .build());
        }
        if (filter.getCompanyFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldId")
                    .value(filter.getCompanyFieldId())
                    .condition("item.companyFieldId = :PH")
                    .build());
        }
        if (filter.getFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fieldId")
                    .value(filter.getFieldId())
                    .condition("item.fieldId = :PH")
                    .build());
        }
        if (filter.getJobTemplateId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateId")
                    .value(filter.getJobTemplateId())
                    .condition("item.jobTemplateId = :PH")
                    .build());
        }
        return conditions;
    }
}
