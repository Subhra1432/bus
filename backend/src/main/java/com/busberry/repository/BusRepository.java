package com.busberry.repository;

import com.busberry.model.Bus;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusRepository extends MongoRepository<Bus, String> {
    List<Bus> findByOperatorId(String operatorId);
    Optional<Bus> findByVehicleNumber(String vehicleNumber);
    List<Bus> findByIsActiveTrue();
}

