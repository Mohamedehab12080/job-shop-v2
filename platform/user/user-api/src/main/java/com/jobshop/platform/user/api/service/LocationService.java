package com.jobshop.platform.user.api.service;

import com.jobshop.platform.user.model.generated.LocationVTO;

import java.util.List;

public interface LocationService {
    List<LocationVTO> findAll();

    List<String> findAllValues();

    void ensureLocationExists(String locationValue);
}
