package com.jobshop.platform.user.repository.impl;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.LocationRepository;
import com.jobshop.platform.user.model.entity.Location;
import com.jobshop.platform.user.repository.jpa.LocationJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
@LogClass
@RequiredArgsConstructor
public class LocationRepositoryImpl implements LocationRepository {
    private final LocationJPARepository jpaRepository;

    @Override
    public Location insert(Location location) {
        return jpaRepository.save(location);
    }

    @Override
    public Optional<Location> selectByValueIgnoreCase(String value) {
        return jpaRepository.findByLocationValueIgnoreCase(value);
    }

    @Override
    public List<Location> selectAll() {
        return jpaRepository.findAll();
    }
}
