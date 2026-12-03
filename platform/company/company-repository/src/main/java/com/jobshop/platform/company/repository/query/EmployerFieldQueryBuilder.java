package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.company.model.entity.CompanyField_;
import com.jobshop.platform.company.model.entity.EmployerField;
import com.jobshop.platform.company.model.entity.EmployerField_;
import com.jobshop.platform.company.model.entity.Employer_;
import com.jobshop.platform.company.model.filter.EmployerFieldSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployerFieldQueryBuilder extends AbstractQueryBuilderV2<EmployerField, EmployerFieldSearchFilter> {

    public EmployerFieldQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(EmployerFieldSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getEmployerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("employerId")
                    .value(filter.getEmployerId())
                    .condition(path(EmployerField_.EMPLOYER, Employer_.ID) + " = :PH")
                    .build());
        }
        if (filter.getEmployerIds() != null && !filter.getEmployerIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("employerIds")
                    .value(filter.getEmployerIds())
                    .condition(path(EmployerField_.EMPLOYER, Employer_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getCompanyFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldId")
                    .value(filter.getCompanyFieldId())
                    .condition(path(EmployerField_.COMPANY_FIELD, CompanyField_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
