package com.jobshop.platform.company.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.company.model.entity.EmployerProfile;
import com.jobshop.platform.company.model.entity.EmployerProfile_;
import com.jobshop.platform.company.model.entity.Employer_;
import com.jobshop.platform.company.model.filter.EmployerProfileSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class EmployerProfileQueryBuilder extends AbstractQueryBuilderV2<EmployerProfile, EmployerProfileSearchFilter> {

    public EmployerProfileQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(EmployerProfileSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        super.addCreationFilters(conditions, filter);

        if (filter.getEmployerId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("employerId")
                    .value(filter.getEmployerId())
                    .condition(path(EmployerProfile_.EMPLOYER, Employer_.ID) + " = :PH")
                    .build());
        }
        if (filter.getTitle() != null && !filter.getTitle().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("title")
                    .value("%" + filter.getTitle().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(EmployerProfile_.TITLE) + ") LIKE :PH")
                    .build());
        }
        if (filter.getDepartment() != null && !filter.getDepartment().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("department")
                    .value("%" + filter.getDepartment().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(EmployerProfile_.DEPARTMENT) + ") LIKE :PH")
                    .build());
        }
        return conditions;
    }
}
