package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.Location;
import com.jobshop.platform.user.model.filter.LocationSearchFilter;
import jakarta.persistence.EntityManager;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class LocationQueryBuilder extends AbstractQueryBuilderV2<Location, LocationSearchFilter> {

    public LocationQueryBuilder(EntityManager em, RequestContext context) {
        super(em, context);
    }

    @Override
    public List<QBCondition> evaluateWhereConditions(LocationSearchFilter filter) {
        List<QBCondition> conditions = new ArrayList<>();
        if (filter == null) {
            return conditions;
        }
        addCreationFilters(conditions, filter);
        if (filter.getLocationValueLike() != null && !filter.getLocationValueLike().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("locationLike")
                    .value("%" + filter.getLocationValueLike().trim().toLowerCase() + "%")
                    .condition("LOWER(item.locationValue) LIKE :PH")
                    .build());
        }
        if (filter.getExactLocationValue() != null && !filter.getExactLocationValue().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("exactLocation")
                    .value(filter.getExactLocationValue().trim().toLowerCase())
                    .condition("LOWER(item.locationValue) = :PH")
                    .build());
        }
        return conditions;
    }
}
