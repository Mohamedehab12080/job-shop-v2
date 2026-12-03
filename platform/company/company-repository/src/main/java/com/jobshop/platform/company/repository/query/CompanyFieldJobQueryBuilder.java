package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.JobTemplate_;
import com.jobshop.platform.company.model.entity.CompanyFieldJob;
import com.jobshop.platform.company.model.entity.CompanyFieldJob_;
import com.jobshop.platform.company.model.entity.CompanyField_;
import com.jobshop.platform.company.model.filter.CompanyFieldJobSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CompanyFieldJobQueryBuilder
        extends AbstractQueryBuilderV2<CompanyFieldJob, CompanyFieldJobSearchFilter> {

    public CompanyFieldJobQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(CompanyFieldJobSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getCompanyFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldId")
                    .value(filter.getCompanyFieldId())
                    .condition(path(CompanyFieldJob_.COMPANY_FIELD, CompanyField_.ID) + " = :PH")
                    .build());
        }
        if (filter.getCompanyFieldIds() != null && !filter.getCompanyFieldIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldIds")
                    .value(filter.getCompanyFieldIds())
                    .condition(path(CompanyFieldJob_.COMPANY_FIELD, CompanyField_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getJobTemplateId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("jobTemplateId")
                    .value(filter.getJobTemplateId())
                    .condition(path(CompanyFieldJob_.JOB_TEMPLATE, JobTemplate_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
