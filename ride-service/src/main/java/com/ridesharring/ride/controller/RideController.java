package com.ridesharring.ride.controller;

import com.ridesharring.ride.model.Ride;
import com.ridesharring.ride.service.RideService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rides")
public class RideController {
    
    @Autowired
    private RideService rideService;
    
    @PostMapping
    public ResponseEntity<Ride> requestRide(@Valid @RequestBody Ride ride) {
        Ride createdRide = rideService.requestRide(ride);
        return ResponseEntity.ok(createdRide);
    }
    
    @GetMapping
    public ResponseEntity<List<Ride>> getAllRides() {
        List<Ride> rides = rideService.getAllRides();
        return ResponseEntity.ok(rides);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Ride> getRideById(@PathVariable String id) {
        Ride ride = rideService.getRideById(id);
        return ResponseEntity.ok(ride);
    }
    
    @PutMapping("/{id}/accept")
    public ResponseEntity<Ride> acceptRide(@PathVariable String id, @RequestParam Long driverId) {
        Ride ride = rideService.acceptRide(id, driverId);
        return ResponseEntity.ok(ride);
    }
    
    @PutMapping("/{id}/start")
    public ResponseEntity<Ride> startRide(@PathVariable String id) {
        Ride ride = rideService.startRide(id);
        return ResponseEntity.ok(ride);
    }
    
    @PutMapping("/{id}/complete")
    public ResponseEntity<Ride> completeRide(@PathVariable String id) {
        Ride ride = rideService.completeRide(id);
        return ResponseEntity.ok(ride);
    }
    
    @PutMapping("/{id}/cancel")
    public ResponseEntity<Ride> cancelRide(@PathVariable String id) {
        Ride ride = rideService.cancelRide(id);
        return ResponseEntity.ok(ride);
    }
    
    @GetMapping("/driver/{driverId}")
    public ResponseEntity<List<Ride>> getRidesByDriver(@PathVariable Long driverId) {
        List<Ride> rides = rideService.getRidesByDriver(driverId);
        return ResponseEntity.ok(rides);
    }
    
    @GetMapping("/rider/{riderId}")
    public ResponseEntity<List<Ride>> getRidesByRider(@PathVariable Long riderId) {
        List<Ride> rides = rideService.getRidesByRider(riderId);
        return ResponseEntity.ok(rides);
    }
    
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Ride>> getRidesByStatus(@PathVariable Ride.RideStatus status) {
        List<Ride> rides = rideService.getRidesByStatus(status);
        return ResponseEntity.ok(rides);
    }
}
