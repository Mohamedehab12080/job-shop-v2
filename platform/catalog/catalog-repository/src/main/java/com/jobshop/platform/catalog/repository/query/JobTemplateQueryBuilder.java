package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.Field_;
import com.jobshop.platform.catalog.model.entity.JobTemplate;
import com.jobshop.platform.catalog.model.entity.JobTemplate_;
import com.jobshop.platform.catalog.model.filter.JobTemplateSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class JobTemplateQueryBuilder extends AbstractCatalogQueryBuilder<JobTemplate, JobTemplateSearchFilter> {

    public JobTemplateQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context, JobTemplate.class, JobTemplateSearchFilter.class);
    }

    @Override
    protected String idPath() {
        return path(JobTemplate_.ID);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(JobTemplateSearchFilter filter) {
        List<QBCondition> conditions = super.evaluateWhereConditions(filter);
        if (filter != null && filter.getFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fieldId")
                    .value(filter.getFieldId())
                    .condition(path(JobTemplate_.FIELD, Field_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
