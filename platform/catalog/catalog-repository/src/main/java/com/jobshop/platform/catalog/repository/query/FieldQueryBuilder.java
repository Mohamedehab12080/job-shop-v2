package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.platform.catalog.model.entity.Field;
import com.jobshop.platform.catalog.model.entity.Field_;
import com.jobshop.platform.catalog.model.filter.FieldSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

@Component
public class FieldQueryBuilder extends AbstractCatalogQueryBuilder<Field, FieldSearchFilter> {

    public FieldQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context, Field.class, FieldSearchFilter.class);
    }

    @Override
    protected String idPath() {
        return path(Field_.ID);
    }
}
