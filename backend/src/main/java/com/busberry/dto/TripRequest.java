package com.busberry.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TripRequest {
    @NotBlank(message = "Bus ID is required")
    private String busId;
    
    @NotBlank(message = "Route ID is required")
    private String routeId;
    
    @NotNull(message = "Departure date is required")
    private LocalDate departureDate;
    
    @NotBlank(message = "Departure time is required")
    private String departureTime;
    
    @NotNull(message = "Arrival date is required")
    private LocalDate arrivalDate;
    
    @NotBlank(message = "Arrival time is required")
    private String arrivalTime;
    
    @NotNull(message = "Fare is required")
    @Positive(message = "Fare must be positive")
    private Double fare;
    
    private String driverId;
}

