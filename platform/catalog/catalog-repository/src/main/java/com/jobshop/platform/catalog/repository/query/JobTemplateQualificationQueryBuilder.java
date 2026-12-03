package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;
import com.jobshop.platform.catalog.model.entity.JobTemplateQualification_;
import com.jobshop.platform.catalog.model.entity.JobTemplate_;
import com.jobshop.platform.catalog.model.entity.Qualification_;
import com.jobshop.platform.catalog.model.filter.JobTemplateQualificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobTemplateQualificationQueryBuilder
        extends AbstractQueryBuilderV2<JobTemplateQualification, JobTemplateQualificationSearchFilter> {

    public JobTemplateQualificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobTemplateQualificationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getJobTemplateId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateId")
                    .value(filter.getJobTemplateId())
                    .condition(path(JobTemplateQualification_.JOB_TEMPLATE, JobTemplate_.ID) + " = :PH")
                    .build());
        }
        if (filter.getJobTemplateIds() != null && !filter.getJobTemplateIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateIds")
                    .value(filter.getJobTemplateIds())
                    .condition(path(JobTemplateQualification_.JOB_TEMPLATE, JobTemplate_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getQualificationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationId")
                    .value(filter.getQualificationId())
                    .condition(path(JobTemplateQualification_.QUALIFICATION, Qualification_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
