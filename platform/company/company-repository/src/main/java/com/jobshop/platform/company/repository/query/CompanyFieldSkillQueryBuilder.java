package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.entity.Skill_;
import com.jobshop.platform.company.model.entity.CompanyFieldSkill;
import com.jobshop.platform.company.model.entity.CompanyFieldSkill_;
import com.jobshop.platform.company.model.entity.CompanyField_;
import com.jobshop.platform.company.model.filter.CompanyFieldSkillSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class CompanyFieldSkillQueryBuilder
        extends AbstractQueryBuilderV2<CompanyFieldSkill, CompanyFieldSkillSearchFilter> {

    public CompanyFieldSkillQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(CompanyFieldSkillSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getCompanyFieldId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldId")
                    .value(filter.getCompanyFieldId())
                    .condition(path(CompanyFieldSkill_.COMPANY_FIELD, CompanyField_.ID) + " = :PH")
                    .build());
        }
        if (filter.getCompanyFieldIds() != null && !filter.getCompanyFieldIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("companyFieldIds")
                    .value(filter.getCompanyFieldIds())
                    .condition(path(CompanyFieldSkill_.COMPANY_FIELD, CompanyField_.ID) + " IN :PH")
                    .build());
        }
        if (filter.getSkillId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("skillId")
                    .value(filter.getSkillId())
                    .condition(path(CompanyFieldSkill_.SKILL, Skill_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
