package com.jobshop.platform.jobseeker.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerSkill;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerSkillSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobSeekerSkillQueryBuilder extends AbstractQueryBuilderV2<JobSeekerSkill, JobSeekerSkillSearchFilter> {

    public JobSeekerSkillQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobSeekerSkillSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addSoftDeletionFilters(conditions, filter);
        addCreationFilters(conditions, filter);

        if (filter.getJobSeekerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobSeekerId")
                    .value(filter.getJobSeekerId())
                    .condition("item.jobSeeker.id = :PH")
                    .build());
        }
        if (filter.getSkillId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("skillId")
                    .value(filter.getSkillId())
                    .condition("item.skillId = :PH")
                    .build());
        }
        if (filter.getSkillDegree() != null && !filter.getSkillDegree().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("skillDegree")
                    .value(filter.getSkillDegree().trim().toLowerCase())
                    .condition("LOWER(item.skillDegree) = :PH")
                    .build());
        }
        return conditions;
    }
}
