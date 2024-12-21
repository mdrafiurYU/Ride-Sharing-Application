package com.ridesharring.location.controller;

import com.ridesharring.location.model.DriverLocation;
import com.ridesharring.location.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/locations")
public class LocationController {
    
    @Autowired
    private LocationService locationService;
    
    @PostMapping("/drivers")
    public ResponseEntity<DriverLocation> updateDriverLocation(@Valid @RequestBody DriverLocation location) {
        DriverLocation updatedLocation = locationService.updateDriverLocation(location);
        return ResponseEntity.ok(updatedLocation);
    }
    
    @GetMapping("/drivers/{driverId}")
    public ResponseEntity<DriverLocation> getDriverLocation(@PathVariable Long driverId) {
        DriverLocation location = locationService.getDriverLocation(driverId);
        return ResponseEntity.ok(location);
    }
    
    @GetMapping("/drivers/nearby")
    public ResponseEntity<List<DriverLocation>> getNearbyDrivers(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            @RequestParam(defaultValue = "5.0") Double radiusKm) {
        
        List<DriverLocation> drivers = locationService.findNearbyDrivers(latitude, longitude, radiusKm);
        return ResponseEntity.ok(drivers);
    }
    
    @PutMapping("/drivers/{driverId}/availability")
    public ResponseEntity<DriverLocation> updateDriverAvailability(
            @PathVariable Long driverId,
            @RequestParam Boolean available) {
        
        DriverLocation location = locationService.updateDriverAvailability(driverId, available);
        return ResponseEntity.ok(location);
    }
    
    @GetMapping("/drivers/available")
    public ResponseEntity<List<DriverLocation>> getAvailableDrivers() {
        List<DriverLocation> drivers = locationService.getAvailableDrivers();
        return ResponseEntity.ok(drivers);
    }
}
