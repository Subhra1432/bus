package com.busberry.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;

@Data
public class BusRequest {
    @NotBlank(message = "Bus name is required")
    private String busName;
    
    @NotBlank(message = "Vehicle number is required")
    private String vehicleNumber;
    
    @NotBlank(message = "Chassis number is required")
    private String chassisNumber;
    
    @NotBlank(message = "Registration number is required")
    private String registrationNumber;
    
    @NotNull(message = "Seats count is required")
    @Positive(message = "Seats count must be positive")
    private Integer seatsCount;
    
    @NotNull(message = "AC status is required")
    private Boolean isAC;
    
    private List<String> amenities;
    
    @NotBlank(message = "Seating layout is required")
    private String seatingLayout; // 2x2, 2x1, Sleeper, Semi-Sleeper
    
    private String gpsDeviceId;
}

