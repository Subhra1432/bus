package com.busberry.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "trips")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Trip {
    @Id
    private String id;
    
    @Indexed
    private String busId;
    
    @Indexed
    private String routeId;
    
    private String operatorId;
    
    @Indexed
    private LocalDate departureDate;
    
    private String departureTime;
    private LocalDate arrivalDate;
    private String arrivalTime;
    
    private List<Integer> availableSeats = new ArrayList<>();
    private List<Integer> bookedSeats = new ArrayList<>();
    
    private Double fare;
    private String status; // SCHEDULED, IN_PROGRESS, COMPLETED, CANCELLED
    
    private String driverId;
    private String conductorId;
    
    private Location currentLocation;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Location {
        private Double latitude;
        private Double longitude;
        private LocalDateTime lastUpdated;
    }
}

