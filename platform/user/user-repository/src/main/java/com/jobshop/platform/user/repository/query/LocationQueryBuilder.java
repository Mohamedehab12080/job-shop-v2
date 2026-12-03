package com.jobshop.platform.user.repository.query;

import com.jobshop.lib.session.api.service.RequestContext;
import com.jobshop.lib.sql.db.adapter.api.service.AbstractQueryBuilderV2;
import com.jobshop.lib.sql.db.adapter.model.dto.QBCondition;
import com.jobshop.platform.user.model.entity.Location;
import com.jobshop.platform.user.model.entity.Location_;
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
        super.addCreationFilters(conditions, filter);

        if (filter.getLocationValueLike() != null && !filter.getLocationValueLike().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("locationValueLike")
                    .value("%" + filter.getLocationValueLike().trim().toLowerCase() + "%")
                    .condition("LOWER(" + path(Location_.LOCATION_VALUE) + ") LIKE :PH")
                    .build());
        }
        if (filter.getExactLocationValue() != null && !filter.getExactLocationValue().isBlank()) {
            conditions.add(QBCondition.builder()
                    .placeHolder("exactLocationValue")
                    .value(filter.getExactLocationValue().trim().toLowerCase())
                    .condition("LOWER(" + path(Location_.LOCATION_VALUE) + ") = :PH")
                    .build());
        }
        return conditions;
    }
}
