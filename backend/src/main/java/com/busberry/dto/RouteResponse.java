package com.busberry.dto;

import lombok.Data;

@Data
public class RouteResponse {
    private String id;
    private String from;
    private String to;
    private Integer distance;
    private Integer duration;
    private Double baseFare;
}

