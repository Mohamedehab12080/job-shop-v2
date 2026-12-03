package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.Field_;
import com.jobshop.platform.company.model.entity.CompanyAdmin_;
import com.jobshop.platform.company.model.entity.CompanyField;
import com.jobshop.platform.company.model.entity.CompanyField_;
import com.jobshop.platform.company.model.filter.CompanyFieldSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CompanyFieldQueryBuilder extends AbstractQueryBuilderV2<CompanyField, CompanyFieldSearchFilter> {

    public CompanyFieldQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(CompanyFieldSearchFilter filter) {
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
                    .condition(path(CompanyField_.ID) + " = :PH")
                    .build());
        }
        if (filter.getIds() != null && !filter.getIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("ids")
                    .value(filter.getIds())
                    .condition(path(CompanyField_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getCompanyAdminId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyAdminId")
                    .value(filter.getCompanyAdminId())
                    .condition(path(CompanyField_.COMPANY_ADMIN, CompanyAdmin_.ID) + " = :PH")
                    .build());
        }
        if (filter.getFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("fieldId")
                    .value(filter.getFieldId())
                    .condition(path(CompanyField_.FIELD, Field_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
