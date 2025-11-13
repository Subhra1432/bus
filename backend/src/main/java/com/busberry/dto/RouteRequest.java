package com.busberry.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.List;

@Data
public class RouteRequest {
    @NotBlank(message = "Bus ID is required")
    private String busId;
    
    @NotBlank(message = "From city is required")
    private String from;
    
    @NotBlank(message = "To city is required")
    private String to;
    
    @NotNull(message = "Distance is required")
    @Positive(message = "Distance must be positive")
    private Integer distance; // km
    
    @NotNull(message = "Duration is required")
    @Positive(message = "Duration must be positive")
    private Integer duration; // minutes
    
    @Valid
    private List<StopDto> stops;
    
    @NotNull(message = "Base fare is required")
    @Positive(message = "Base fare must be positive")
    private Double baseFare;
    
    @Data
    public static class StopDto {
        @NotBlank(message = "Stop name is required")
        private String name;
        
        private String arrivalTime;
        private String departureTime;
        
        @NotNull(message = "Sequence is required")
        private Integer sequence;
    }
}

