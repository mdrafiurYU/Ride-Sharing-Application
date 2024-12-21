package com.ridesharring.ride.service;

import com.ridesharring.ride.model.Ride;
import com.ridesharring.ride.repository.RideRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class RideService {
    
    @Autowired
    private RideRepository rideRepository;
    
    public Ride requestRide(Ride ride) {
        ride.setStatus(Ride.RideStatus.REQUESTED);
        ride.setRequestedAt(LocalDateTime.now());
        return rideRepository.save(ride);
    }
    
    public List<Ride> getAllRides() {
        return rideRepository.findAll();
    }
    
    public Ride getRideById(String id) {
        return rideRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Ride not found with id: " + id));
    }
    
    public Ride acceptRide(String id, Long driverId) {
        Ride ride = getRideById(id);
        if (ride.getStatus() != Ride.RideStatus.REQUESTED) {
            throw new RuntimeException("Ride cannot be accepted in current status: " + ride.getStatus());
        }
        ride.setDriverId(driverId);
        ride.setStatus(Ride.RideStatus.ACCEPTED);
        ride.setAcceptedAt(LocalDateTime.now());
        return rideRepository.save(ride);
    }
    
    public Ride startRide(String id) {
        Ride ride = getRideById(id);
        if (ride.getStatus() != Ride.RideStatus.ACCEPTED) {
            throw new RuntimeException("Ride cannot be started in current status: " + ride.getStatus());
        }
        ride.setStatus(Ride.RideStatus.IN_PROGRESS);
        ride.setStartedAt(LocalDateTime.now());
        return rideRepository.save(ride);
    }
    
    public Ride completeRide(String id) {
        Ride ride = getRideById(id);
        if (ride.getStatus() != Ride.RideStatus.IN_PROGRESS) {
            throw new RuntimeException("Ride cannot be completed in current status: " + ride.getStatus());
        }
        ride.setStatus(Ride.RideStatus.COMPLETED);
        ride.setCompletedAt(LocalDateTime.now());
        return rideRepository.save(ride);
    }
    
    public Ride cancelRide(String id) {
        Ride ride = getRideById(id);
        if (ride.getStatus() == Ride.RideStatus.COMPLETED || ride.getStatus() == Ride.RideStatus.CANCELLED) {
            throw new RuntimeException("Ride cannot be cancelled in current status: " + ride.getStatus());
        }
        ride.setStatus(Ride.RideStatus.CANCELLED);
        return rideRepository.save(ride);
    }
    
    public List<Ride> getRidesByDriver(Long driverId) {
        return rideRepository.findByDriverId(driverId);
    }
    
    public List<Ride> getRidesByRider(Long riderId) {
        return rideRepository.findByRiderId(riderId);
    }
    
    public List<Ride> getRidesByStatus(Ride.RideStatus status) {
        return rideRepository.findByStatus(status);
    }
}
