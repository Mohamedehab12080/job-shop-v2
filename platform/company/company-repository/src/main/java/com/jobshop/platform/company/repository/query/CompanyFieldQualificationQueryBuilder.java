package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.Qualification_;
import com.jobshop.platform.company.model.entity.CompanyFieldQualification;
import com.jobshop.platform.company.model.entity.CompanyFieldQualification_;
import com.jobshop.platform.company.model.entity.CompanyField_;
import com.jobshop.platform.company.model.filter.CompanyFieldQualificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CompanyFieldQualificationQueryBuilder
        extends AbstractQueryBuilderV2<CompanyFieldQualification, CompanyFieldQualificationSearchFilter> {

    public CompanyFieldQualificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(CompanyFieldQualificationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getCompanyFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldId")
                    .value(filter.getCompanyFieldId())
                    .condition(path(CompanyFieldQualification_.COMPANY_FIELD, CompanyField_.ID) + " = :PH")
                    .build());
        }
        if (filter.getCompanyFieldIds() != null && !filter.getCompanyFieldIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldIds")
                    .value(filter.getCompanyFieldIds())
                    .condition(path(CompanyFieldQualification_.COMPANY_FIELD, CompanyField_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getQualificationId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("qualificationId")
                    .value(filter.getQualificationId())
                    .condition(path(CompanyFieldQualification_.QUALIFICATION, Qualification_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
