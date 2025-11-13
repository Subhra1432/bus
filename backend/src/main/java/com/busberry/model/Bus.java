package com.busberry.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "buses")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Bus {
    @Id
    private String id;
    
    private String operatorId;
    
    private String busName;
    
    @Indexed(unique = true)
    private String vehicleNumber;
    
    @Indexed(unique = true)
    private String chassisNumber;
    
    @Indexed(unique = true)
    private String registrationNumber;
    
    private Integer seatsCount;
    private Boolean isAC;
    private List<String> amenities = new ArrayList<>(); // WiFi, Charging, Entertainment, etc.
    private String seatingLayout; // 2x2, 2x1, Sleeper, Semi-Sleeper
    
    private SeatMap seatMap;
    private List<String> images = new ArrayList<>(); // URLs
    private String gpsDeviceId; // Optional
    
    private Boolean isActive = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SeatMap {
        private String layout; // JSON string of seat arrangement
        private Integer upperDeck;
        private Integer lowerDeck;
    }
}

