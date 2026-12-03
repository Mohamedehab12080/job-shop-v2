package com.jobshop.lib.service.context.repository.query;

import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Repository;
import com.jobshop.lib.service.context.model.entity.SCEvent;
import com.jobshop.lib.service.context.model.filter.EventSearchFilter;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EventQueryBuilder extends AbstractQueryBuilderV2<SCEvent, EventSearchFilter> {

    public EventQueryBuilder(EntityManager em) {
        super(em);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(EventSearchFilter filters) {
        List<QBCondition> conditions = new ArrayList<>();

        return conditions;
    }
}