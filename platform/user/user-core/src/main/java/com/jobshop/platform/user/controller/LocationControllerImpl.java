package com.jobshop.platform.user.controller;

import com.jobshop.platform.user.api.service.LocationService;
import com.jobshop.platform.user.model.dto.LocationVTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/locations")
@RequiredArgsConstructor
public class LocationControllerImpl {
    private final LocationService locationService;

    @GetMapping
    public ResponseEntity<List<LocationVTO>> findAll() {
        return ResponseEntity.ok(locationService.findAll());
    }

    @GetMapping("/values")
    public ResponseEntity<List<String>> findAllValues() {
        return ResponseEntity.ok(locationService.findAllValues());
    }
}
