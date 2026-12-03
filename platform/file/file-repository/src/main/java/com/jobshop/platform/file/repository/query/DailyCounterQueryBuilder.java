package com.jobshop.platform.file.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.file.model.entity.FlDailyCounter;
import com.jobshop.platform.file.model.entity.FlDailyCounter_;
import com.jobshop.platform.file.model.filter.DailyCounterSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DailyCounterQueryBuilder extends AbstractQueryBuilderV2<FlDailyCounter, DailyCounterSearchFilter> {

    public DailyCounterQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(DailyCounterSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        if (filter.getId() != null) {
            conditions.add(QBCondition.builder()
                    .placeHolder("id")
                    .value(filter.getId())
                    .condition(path(FlDailyCounter_.ID) + " = :PH")
                    .build());
        }
        return conditions;
    }
}
