package com.jobshop.platform.user.api.repository;

import com.jobshop.platform.user.model.entity.Location;
import com.jobshop.platform.user.model.filter.LocationSearchFilter;

import java.util.List;
import java.util.Optional;

public interface LocationRepository {
    Location insert(Location location);

    Optional<Location> selectByValueIgnoreCase(String value);

    List<Location> selectAll();

    List<Location> selectAllByFilters(LocationSearchFilter filter);

    Long countAllByFilters(LocationSearchFilter filter);
}
