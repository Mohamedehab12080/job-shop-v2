package com.jobshop.platform.user.core.service;

import com.jobshop.lib.logger.annotation.LogClass;
import com.jobshop.platform.user.api.repository.LocationRepository;
import com.jobshop.platform.user.api.service.LocationService;
import com.jobshop.platform.user.core.mapper.UserMapper;
import com.jobshop.platform.user.model.entity.Location;
import com.jobshop.platform.user.model.generated.LocationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@LogClass
@RequiredArgsConstructor
public class LocationServiceImpl implements LocationService {
    private final LocationRepository locationRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional(readOnly = true)
    public List<LocationVTO> findAll() {
        return userMapper.toLocationVTOList(locationRepository.selectAll());
    }

    @Override
    @Transactional(readOnly = true)
    public List<String> findAllValues() {
        return locationRepository.selectAll().stream()
                .map(Location::getLocationValue)
                .toList();
    }

    @Override
    @Transactional
    public void ensureLocationExists(String locationValue) {
        if (locationValue == null || locationValue.isBlank()) {
            return;
        }
        String normalized = locationValue.trim();
        if (locationRepository.selectByValueIgnoreCase(normalized).isEmpty()) {
            locationRepository.insert(Location.builder().locationValue(normalized).build());
        }
    }
}
