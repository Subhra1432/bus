package com.busberry.dto;

import lombok.Data;

@Data
public class LiveBusResponse {
    private String busId;
    private String busName;
    private String route;
    private Double latitude;
    private Double longitude;
    private String status;
    private Integer occupancy;
}

