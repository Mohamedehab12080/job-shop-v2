package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.JobTemplateQualification;
import com.jobshop.platform.catalog.model.filter.JobTemplateQualificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class JobTemplateQualificationQueryBuilder extends AbstractQueryBuilderV2<JobTemplateQualification, JobTemplateQualificationSearchFilter> {

    public JobTemplateQualificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobTemplateQualificationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addCreationFilters(conditions, filter);
        if (filter.getJobTemplateId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateId")
                    .value(filter.getJobTemplateId())
                    .condition("item.jobTemplate.id = :PH")
                    .build());
        }
        if (filter.getJobTemplateIds() != null && !filter.getJobTemplateIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateIds")
                    .value(filter.getJobTemplateIds())
                    .condition("item.jobTemplate.id IN :PH")
                    .build());
        }
        if (filter.getQualificationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationId")
                    .value(filter.getQualificationId())
                    .condition("item.qualification.id = :PH")
                    .build());
        }
        return conditions;
    }
}
