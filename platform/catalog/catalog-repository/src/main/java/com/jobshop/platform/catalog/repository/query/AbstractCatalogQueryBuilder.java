package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.catalog.model.enums.CatalogOrderAttribute;
import com.jobshop.platform.catalog.model.filter.AbstractCatalogSearchFilter;
import jakarta.persistence.EntityManager;

import java.util.ArrayList;
import java.util.List;

public abstract class AbstractCatalogQueryBuilder<E, F extends AbstractCatalogSearchFilter<CatalogOrderAttribute>>
        extends AbstractQueryBuilderV2<E, F> {

    protected AbstractCatalogQueryBuilder(EntityManager em, RequestContext context, Class<E> entityClass, Class<F> filterClass) {
        super(em, context, entityClass, filterClass);
    }

    protected abstract String idPath();

    @Override
    public List<QBCondition> evaluateWhereConditions(F filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addTitleFilters(conditions, filter);
        addActivationFilters(conditions, filter);
        addSoftDeletionFilters(conditions, filter);

        if (filter.getIds() != null && !filter.getIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("catalogIds")
                    .value(filter.getIds())
                    .condition(idPath() + " IN :PH")
                    .build());
        }
        if (filter.getExcludeIds() != null && !filter.getExcludeIds().isEmpty()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("excludeIds")
                    .value(filter.getExcludeIds())
                    .condition(idPath() + " NOT IN :PH")
                    .build());
        }
        return conditions;
    }
}
