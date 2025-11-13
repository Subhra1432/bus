package com.busberry.repository;

import com.busberry.model.Route;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RouteRepository extends MongoRepository<Route, String> {
    List<Route> findByBusId(String busId);
    List<Route> findByFromAndTo(String from, String to);
}

