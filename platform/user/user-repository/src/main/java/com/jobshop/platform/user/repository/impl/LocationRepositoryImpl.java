package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.lib.sql.db.adapter.model.dto.PaginationInfo;
import com.jobshop.platform.user.api.repository.LocationRepository;
import com.jobshop.platform.user.model.entity.Location;
import com.jobshop.platform.user.model.filter.LocationSearchFilter;
import com.jobshop.platform.user.repository.jpa.LocationJPARepository;
import com.jobshop.platform.user.repository.query.LocationQueryBuilder;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class LocationRepositoryImpl implements LocationRepository {

    private final LocationJPARepository jpaRepository;
    private final LocationQueryBuilder queryBuilder;

    @Override
    public Location insert(Location location) {
        return jpaRepository.save(location);
    }

    @Override
    public Optional<Location> selectByValueIgnoreCase(String value) {
        if (value == null || value.isBlank()) {
            return Optional.empty();
        }
        return queryBuilder.selectAllByFilters(LocationSearchFilter.builder()
                        .exactLocationValue(value)
                        .pagination(PaginationInfo.builder().pageSize(1).build())
                        .build())
                .stream()
                .findFirst();
    }

    @Override
    public List<Location> selectAll() {
        return queryBuilder.selectAllByFilters(LocationSearchFilter.builder()
                .pagination(PaginationInfo.noPagination())
                .build());
    }

    @Override
    public List<Location> selectAllByFilters(LocationSearchFilter filter) {
        return queryBuilder.selectAllByFilters(filter != null ? filter : new LocationSearchFilter());
    }

    @Override
    public Long countAllByFilters(LocationSearchFilter filter) {
        return queryBuilder.countAllByFilters(filter != null ? filter : new LocationSearchFilter());
    }
}
