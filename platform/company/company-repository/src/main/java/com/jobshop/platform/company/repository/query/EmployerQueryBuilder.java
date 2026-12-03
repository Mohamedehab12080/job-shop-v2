package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.company.model.entity.CompanyAdmin_;
import com.jobshop.platform.company.model.entity.Employer;
import com.jobshop.platform.company.model.entity.Employer_;
import com.jobshop.platform.company.model.filter.EmployerSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployerQueryBuilder extends AbstractQueryBuilderV2<Employer, EmployerSearchFilter> {

    public EmployerQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(EmployerSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addActivationFilters(conditions, filter);
        super.addSoftDeletionFilters(conditions, filter);

        if (filter.getId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("id")
                    .value(filter.getId())
                    .condition(path(Employer_.ID) + " = :PH")
                    .build());
        }
        if (filter.getUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("userId")
                    .value(filter.getUserId())
                    .condition(path(Employer_.USER_ID) + " = :PH")
                    .build());
        }
        if (filter.getCompanyAdminId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyAdminId")
                    .value(filter.getCompanyAdminId())
                    .condition(path(Employer_.COMPANY_ADMIN, CompanyAdmin_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
