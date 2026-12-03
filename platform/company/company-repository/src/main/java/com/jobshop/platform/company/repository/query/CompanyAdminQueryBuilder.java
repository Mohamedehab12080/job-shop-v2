package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
import com.jobshop.platform.company.model.entity.CompanyAdmin_;
import com.jobshop.platform.company.model.filter.CompanyAdminSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CompanyAdminQueryBuilder extends AbstractQueryBuilderV2<CompanyAdmin, CompanyAdminSearchFilter> {

    public CompanyAdminQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(CompanyAdminSearchFilter filter) {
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
                    .condition(path(CompanyAdmin_.ID) + " = :PH")
                    .build());
        }
        if (filter.getUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("userId")
                    .value(filter.getUserId())
                    .condition(path(CompanyAdmin_.USER_ID) + " = :PH")
                    .build());
        }
        if (filter.getCompanyName() != null && !filter.getCompanyName().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyName")
                    .value("%" + filter.getCompanyName().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(CompanyAdmin_.COMPANY_NAME) + ") LIKE :PH")
                    .build());
        }
        if (filter.getCompanyNameExact() != null && !filter.getCompanyNameExact().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyNameExact")
                    .value(filter.getCompanyNameExact().trim().toLowerCase())
                    .condition("LOWER(" + path(CompanyAdmin_.COMPANY_NAME) + ") = :PH")
                    .build());
        }
        if (filter.getExcludeId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("excludeId")
                    .value(filter.getExcludeId())
                    .condition(path(CompanyAdmin_.ID) + " <> :PH")
                    .build());
        }
        return conditions;
    }
}
