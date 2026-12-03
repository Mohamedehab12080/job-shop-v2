package com.jobshop.platform.post.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.post.model.entity.PostSkill;
import com.jobshop.platform.post.model.entity.PostSkill_;
import com.jobshop.platform.post.model.entity.Post_;
import com.jobshop.platform.post.model.filter.PostSkillSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class PostSkillQueryBuilder extends AbstractQueryBuilderV2<PostSkill, PostSkillSearchFilter> {

    public PostSkillQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(PostSkillSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getPostId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postId")
                    .value(filter.getPostId())
                    .condition(path(PostSkill_.POST, Post_.ID) + " = :PH")
                    .build());
        }
        if (filter.getPostIds() != null && !filter.getPostIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("postIds")
                    .value(filter.getPostIds())
                    .condition(path(PostSkill_.POST, Post_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getSkillId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("skillId")
                    .value(filter.getSkillId())
                    .condition(path(PostSkill_.SKILL_ID) + " = :PH")
                    .build());
        }
        if (filter.getSkillName() != null && !filter.getSkillName().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("skillName")
                    .value("%" + filter.getSkillName().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(PostSkill_.SKILL_NAME) + ") LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
