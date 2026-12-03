package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.company.model.entity.CompanyProfile;
import com.jobshop.platform.company.model.filter.CompanyProfileSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CompanyProfileQueryBuilder extends AbstractQueryBuilderV2<CompanyProfile, CompanyProfileSearchFilter> {

    public CompanyProfileQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(CompanyProfileSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addCreationFilters(conditions, filter);

        if (filter.getCompanyAdminId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyAdminId")
                    .value(filter.getCompanyAdminId())
                    .condition("item.companyAdmin.id = :PH")
                    .build());
        }
        if (filter.getIndustry() != null && !filter.getIndustry().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("industry")
                    .value("%" + filter.getIndustry().trim().toLowerCase() + "%")
                    .condition("LOWER(item.industry) LIKE :PH")
                    .build());
        }
        if (filter.getHeadquarters() != null && !filter.getHeadquarters().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("headquarters")
                    .value("%" + filter.getHeadquarters().trim().toLowerCase() + "%")
                    .condition("LOWER(item.headquarters) LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
