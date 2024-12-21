package com.ridesharring.location.repository;

import com.ridesharring.location.model.DriverLocation;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DriverLocationRepository extends Neo4jRepository<DriverLocation, Long> {
    
    DriverLocation findByDriverId(Long driverId);
    
    List<DriverLocation> findByIsAvailableTrue();
    
    @Query("MATCH (dl:DriverLocation) WHERE dl.isAvailable = true AND point({latitude: dl.latitude, longitude: dl.longitude}) <-> point({latitude: $lat, longitude: $lon}) < $distance RETURN dl ORDER BY point({latitude: dl.latitude, longitude: dl.longitude}) <-> point({latitude: $lat, longitude: $lon})")
    List<DriverLocation> findNearbyAvailableDrivers(Double lat, Double lon, Double distance);
    
    @Query("MATCH (dl:DriverLocation {driverId: $driverId}) SET dl.latitude = $lat, dl.longitude = $lon, dl.lastUpdated = datetime() RETURN dl")
    DriverLocation updateDriverLocation(Long driverId, Double lat, Double lon);
}
