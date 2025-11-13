package com.busberry.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

import java.util.List;

@Data
public class BookingRequest {
    @NotBlank(message = "Trip ID is required")
    private String tripId;
    
    @NotEmpty(message = "At least one passenger is required")
    @Valid
    private List<PassengerDto> passengers;
    
    private String boardingPoint;
    private String droppingPoint;
    private String couponCode;
    private String paymentMethod;
    
    @Data
    public static class PassengerDto {
        @NotBlank(message = "Name is required")
        private String name;
        
        private Integer age;
        
        @NotBlank(message = "Gender is required")
        private String gender;
        
        private Integer seatNumber;
    }
}

