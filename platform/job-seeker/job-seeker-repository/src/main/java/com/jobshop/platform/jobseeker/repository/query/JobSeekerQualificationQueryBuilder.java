package com.jobshop.platform.jobseeker.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerQualification_;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker_;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerQualificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobSeekerQualificationQueryBuilder
        extends AbstractQueryBuilderV2<JobSeekerQualification, JobSeekerQualificationSearchFilter> {

    public JobSeekerQualificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobSeekerQualificationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addSoftDeletionFilters(conditions, filter);
        super.addCreationFilters(conditions, filter);

        if (filter.getId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("id")
                    .value(filter.getId())
                    .condition(path(JobSeekerQualification_.ID) + " = :PH")
                    .build());
        }
        if (filter.getJobSeekerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobSeekerId")
                    .value(filter.getJobSeekerId())
                    .condition(path(JobSeekerQualification_.JOB_SEEKER, JobSeeker_.ID) + " = :PH")
                    .build());
        }
        if (filter.getQualificationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationId")
                    .value(filter.getQualificationId())
                    .condition(path(JobSeekerQualification_.QUALIFICATION_ID) + " = :PH")
                    .build());
        }
        if (filter.getQualificationDegree() != null && !filter.getQualificationDegree().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationDegree")
                    .value(filter.getQualificationDegree().trim())
                    .condition(path(JobSeekerQualification_.QUALIFICATION_DEGREE) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
