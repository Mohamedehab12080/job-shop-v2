package com.jobshop.platform.jobseeker.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobSeekerQueryBuilder extends AbstractQueryBuilderV2<JobSeeker, JobSeekerSearchFilter> {

    public JobSeekerQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobSeekerSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addActivationFilters(conditions, filter);
        addSoftDeletionFilters(conditions, filter);
        addCreationFilters(conditions, filter);

        if (filter.getUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("userId")
                    .value(filter.getUserId())
                    .condition("item.userId = :PH")
                    .build());
        }
        if (filter.getEmploymentState() != null && !filter.getEmploymentState().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("employmentState")
                    .value(filter.getEmploymentState().trim().toLowerCase())
                    .condition("LOWER(item.employmentState) = :PH")
                    .build());
        }
        if (filter.getEducation() != null && !filter.getEducation().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("education")
                    .value("%" + filter.getEducation().trim().toLowerCase() + "%")
                    .condition("LOWER(item.education) LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
