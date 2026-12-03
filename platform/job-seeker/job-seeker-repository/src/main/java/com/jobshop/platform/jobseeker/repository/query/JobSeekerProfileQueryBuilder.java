package com.jobshop.platform.jobseeker.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerProfile;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerProfile_;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker_;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerProfileSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobSeekerProfileQueryBuilder extends AbstractQueryBuilderV2<JobSeekerProfile, JobSeekerProfileSearchFilter> {

    public JobSeekerProfileQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobSeekerProfileSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getJobSeekerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobSeekerId")
                    .value(filter.getJobSeekerId())
                    .condition(path(JobSeekerProfile_.JOB_SEEKER, JobSeeker_.ID) + " = :PH")
                    .build());
        }
        if (filter.getHeadline() != null && !filter.getHeadline().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("headline")
                    .value("%" + filter.getHeadline().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(JobSeekerProfile_.HEADLINE) + ") LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
