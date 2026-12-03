package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.company.model.entity.CompanyAdmin;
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
        addActivationFilters(conditions, filter);
        addSoftDeletionFilters(conditions, filter);
        addCreationFilters(conditions, filter);

        if (filter.getUserId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("userId")
                    .value(filter.getUserId())
                    .condition("item.userId = :PH")
                    .build());
        }
        if (filter.getCompanyName() != null && !filter.getCompanyName().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyNameLike")
                    .value("%" + filter.getCompanyName().trim().toLowerCase() + "%")
                    .condition("LOWER(item.companyName) LIKE :PH")
                    .build());
        }
        if (filter.getCompanyNameExact() != null && !filter.getCompanyNameExact().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyNameExact")
                    .value(filter.getCompanyNameExact().trim().toLowerCase())
                    .condition("LOWER(item.companyName) = :PH")
                    .build());
        }
        if (filter.getExcludeId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("excludeId")
                    .value(filter.getExcludeId())
                    .condition("item.id <> :PH")
                    .build());
        }
        return conditions;
    }
}
