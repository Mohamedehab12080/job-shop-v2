package com.jobshop.platform.catalog.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.platform.catalog.model.entity.Qualification;
import com.jobshop.platform.catalog.model.entity.Qualification_;
import com.jobshop.platform.catalog.model.filter.QualificationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

@Component
public class QualificationQueryBuilder extends AbstractCatalogQueryBuilder<Qualification, QualificationSearchFilter> {

    public QualificationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context, Qualification.class, QualificationSearchFilter.class);
    }

    @Override
    protected String idPath() {
        return path(Qualification_.ID);
    }
}
