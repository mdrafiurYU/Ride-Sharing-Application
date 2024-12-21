package com.ridesharring.ride.repository;

import com.ridesharring.ride.model.Ride;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RideRepository extends MongoRepository<Ride, String> {
    List<Ride> findByDriverId(Long driverId);
    List<Ride> findByRiderId(Long riderId);
    List<Ride> findByStatus(Ride.RideStatus status);
    List<Ride> findByDriverIdAndStatus(Long driverId, Ride.RideStatus status);
    List<Ride> findByRiderIdAndStatus(Long riderId, Ride.RideStatus status);
}
