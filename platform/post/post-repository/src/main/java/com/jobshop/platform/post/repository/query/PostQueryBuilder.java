package com.jobshop.platform.post.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.post.model.entity.Post;
import com.jobshop.platform.post.model.entity.Post_;
import com.jobshop.platform.post.model.entity.PostField;
import com.jobshop.platform.post.model.entity.PostField_;
import com.jobshop.platform.post.model.filter.PostSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PostQueryBuilder extends AbstractQueryBuilderV2<Post, PostSearchFilter> {

    public PostQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context, Post.class, PostSearchFilter.class);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(PostSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addActivationFilters(conditions, filter);
        addSoftDeletionFilters(conditions, filter);
        addCreationFilters(conditions, filter);

        if (filter.getId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("id")
                    .value(filter.getId())
                    .condition(path(Post_.ID) + " = :PH")
                    .build());
        }
        if (filter.getIds() != null && !filter.getIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("ids")
                    .value(filter.getIds())
                    .condition(path(Post_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getTitle() != null && !filter.getTitle().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postTitle")
                    .value("%" + filter.getTitle().trim() + "%")
                    .condition("LOWER(" + path(Post_.TITLE) + ") LIKE LOWER(:PH)")
                    .build());
        }
        if (filter.getLocation() != null && !filter.getLocation().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postLocation")
                    .value("%" + filter.getLocation().trim() + "%")
                    .condition("LOWER(" + path(Post_.LOCATION) + ") LIKE LOWER(:PH)")
                    .build());
        }
        if (filter.getEmploymentType() != null && !filter.getEmploymentType().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("employmentType")
                    .value("%" + filter.getEmploymentType().trim() + "%")
                    .condition("LOWER(" + path(Post_.EMPLOYMENT_TYPE) + ") LIKE LOWER(:PH)")
                    .build());
        }
        if (filter.getCompanyId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyId")
                    .value(filter.getCompanyId())
                    .condition(path(Post_.COMPANY_ADMIN_ID) + " = :PH")
                    .build());
        }
        if (filter.getEmployerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("employerId")
                    .value(filter.getEmployerId())
                    .condition(path(Post_.EMPLOYER_ID) + " = :PH")
                    .build());
        }
        if (filter.getFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fieldId")
                    .value(filter.getFieldId())
                    .condition(path(Post_.ID) + " IN (SELECT pf." + PostField_.POST + "." + Post_.ID
                            + " FROM " + PostField.class.getSimpleName() + " pf WHERE pf." + PostField_.FIELD_ID + " = :PH)")
                    .build());
        }
        return conditions;
    }
}
