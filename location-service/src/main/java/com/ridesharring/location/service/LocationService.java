package com.ridesharring.location.service;

import com.ridesharring.location.model.DriverLocation;
import com.ridesharring.location.repository.DriverLocationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LocationService {
    
    @Autowired
    private DriverLocationRepository driverLocationRepository;
    
    public DriverLocation updateDriverLocation(DriverLocation location) {
        DriverLocation existing = driverLocationRepository.findByDriverId(location.getDriverId());
        
        if (existing != null) {
            existing.setLatitude(location.getLatitude());
            existing.setLongitude(location.getLongitude());
            existing.setLastUpdated(LocalDateTime.now());
            return driverLocationRepository.save(existing);
        } else {
            return driverLocationRepository.save(location);
        }
    }
    
    public DriverLocation getDriverLocation(Long driverId) {
        DriverLocation location = driverLocationRepository.findByDriverId(driverId);
        if (location == null) {
            throw new RuntimeException("Driver location not found for driver id: " + driverId);
        }
        return location;
    }
    
    public List<DriverLocation> findNearbyDrivers(Double latitude, Double longitude, Double radiusKm) {
        // Convert km to degrees (approximate: 1km ≈ 0.009 degrees)
        Double distanceInDegrees = radiusKm * 0.009;
        return driverLocationRepository.findNearbyAvailableDrivers(latitude, longitude, distanceInDegrees);
    }
    
    public DriverLocation updateDriverAvailability(Long driverId, Boolean available) {
        DriverLocation location = getDriverLocation(driverId);
        location.setIsAvailable(available);
        location.setLastUpdated(LocalDateTime.now());
        return driverLocationRepository.save(location);
    }
    
    public List<DriverLocation> getAvailableDrivers() {
        return driverLocationRepository.findByIsAvailableTrue();
    }
}
