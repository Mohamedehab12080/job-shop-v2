package com.jobshop.platform.user.controller;

import com.jobshop.platform.user.api.service.LocationService;
import com.jobshop.platform.user.controller.generated.LocationController;
import com.jobshop.platform.user.model.generated.LocationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class LocationControllerImpl implements LocationController {
    private final LocationService locationService;

    @Override
    public ResponseEntity<List<LocationVTO>> _findAll() {
        return ResponseEntity.ok(locationService.findAll());
    }

    @Override
    public ResponseEntity<List<String>> _findAllValues() {
        return ResponseEntity.ok(locationService.findAllValues());
    }
}
