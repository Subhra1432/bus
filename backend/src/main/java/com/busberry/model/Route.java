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

@Document(collection = "routes")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Route {
    @Id
    private String id;
    
    @Indexed
    private String busId;
    
    @Indexed
    private String from;
    
    @Indexed
    private String to;
    
    private Integer distance; // km
    private Integer duration; // minutes
    
    private List<Stop> stops = new ArrayList<>();
    private Double baseFare;
    private Boolean isActive = true;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Stop {
        private String name;
        private String arrivalTime;
        private String departureTime;
        private Integer sequence;
    }
}

