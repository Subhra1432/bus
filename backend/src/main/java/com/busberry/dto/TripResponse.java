package com.busberry.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class TripResponse {
    private String id;
    private String busId;
    private String routeId;
    private LocalDate departureDate;
    private String departureTime;
    private LocalDate arrivalDate;
    private String arrivalTime;
    private Double fare;
    private String status;
    private Integer availableSeats;
}

