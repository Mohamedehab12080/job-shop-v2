package com.jobshop.platform.jobseeker.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv;
import com.jobshop.platform.jobseeker.model.entity.JobSeekerCv_;
import com.jobshop.platform.jobseeker.model.entity.JobSeeker_;
import com.jobshop.platform.jobseeker.model.filter.JobSeekerCvSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobSeekerCvQueryBuilder extends AbstractQueryBuilderV2<JobSeekerCv, JobSeekerCvSearchFilter> {

    public JobSeekerCvQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobSeekerCvSearchFilter filter) {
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
                    .condition(path(JobSeekerCv_.ID) + " = :PH")
                    .build());
        }
        if (filter.getJobSeekerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobSeekerId")
                    .value(filter.getJobSeekerId())
                    .condition(path(JobSeekerCv_.JOB_SEEKER, JobSeeker_.ID) + " = :PH")
                    .build());
        }
        if (filter.getFileName() != null && !filter.getFileName().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fileName")
                    .value("%" + filter.getFileName().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(JobSeekerCv_.FILE_NAME) + ") LIKE :PH")
                    .build());
        }
        if (filter.getContentType() != null && !filter.getContentType().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("contentType")
                    .value(filter.getContentType().trim())
                    .condition(path(JobSeekerCv_.CONTENT_TYPE) + " = :PH")
                    .build());
        }
        if (filter.getFileFid() != null && !filter.getFileFid().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fileFid")
                    .value(filter.getFileFid().trim())
                    .condition(path(JobSeekerCv_.FILE_FID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
