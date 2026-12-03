package com.jobshop.platform.jobseeker.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker_;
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
        super.addActivationFilters(conditions, filter);
        super.addSoftDeletionFilters(conditions, filter);
        super.addCreationFilters(conditions, filter);

        if (filter.getId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("id")
                    .value(filter.getId())
                    .condition(path(JobSeeker_.ID) + " = :PH")
                    .build());
        }
        if (filter.getUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("userId")
                    .value(filter.getUserId())
                    .condition(path(JobSeeker_.USER_ID) + " = :PH")
                    .build());
        }
        if (filter.getEmploymentState() != null && !filter.getEmploymentState().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("employmentState")
                    .value(filter.getEmploymentState().trim())
                    .condition(path(JobSeeker_.EMPLOYMENT_STATE) + " = :PH")
                    .build());
        }
        if (filter.getEducation() != null && !filter.getEducation().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("education")
                    .value("%" + filter.getEducation().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(JobSeeker_.EDUCATION) + ") LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
