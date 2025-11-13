package com.busberry.dto;

import lombok.Data;

@Data
public class PassengerListResponse {
    private String name;
    private Integer age;
    private String gender;
    private Integer seatNumber;
    private String boardingPoint;
}

