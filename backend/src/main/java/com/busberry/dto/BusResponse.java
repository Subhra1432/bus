package com.busberry.dto;

import lombok.Data;
import java.util.List;

@Data
public class BusResponse {
    private String id;
    private String busName;
    private String vehicleNumber;
    private Integer seatsCount;
    private Boolean isAC;
    private List<String> amenities;
    private String seatingLayout;
    private Boolean isActive;
}

