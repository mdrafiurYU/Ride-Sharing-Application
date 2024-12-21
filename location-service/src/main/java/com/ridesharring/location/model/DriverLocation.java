package com.ridesharring.location.model;

import org.springframework.data.neo4j.core.schema.*;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

@Node("DriverLocation")
public class DriverLocation {
    @Id
    @GeneratedValue
    private Long id;
    
    @NotNull
    private Long driverId;
    
    @NotNull
    private Double latitude;
    
    @NotNull
    private Double longitude;
    
    private Boolean isAvailable;
    
    @NotNull
    private LocalDateTime lastUpdated;
    
    // Constructors
    public DriverLocation() {
        this.lastUpdated = LocalDateTime.now();
        this.isAvailable = true;
    }
    
    public DriverLocation(Long driverId, Double latitude, Double longitude) {
        this();
        this.driverId = driverId;
        this.latitude = latitude;
        this.longitude = longitude;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getDriverId() { return driverId; }
    public void setDriverId(Long driverId) { this.driverId = driverId; }
    
    public Double getLatitude() { return latitude; }
    public void setLatitude(Double latitude) { this.latitude = latitude; }
    
    public Double getLongitude() { return longitude; }
    public void setLongitude(Double longitude) { this.longitude = longitude; }
    
    public Boolean getIsAvailable() { return isAvailable; }
    public void setIsAvailable(Boolean available) { isAvailable = available; }
    
    public LocalDateTime getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(LocalDateTime lastUpdated) { this.lastUpdated = lastUpdated; }
}
