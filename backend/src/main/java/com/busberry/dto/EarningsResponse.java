package com.busberry.dto;

import lombok.Data;

@Data
public class EarningsResponse {
    private Double totalEarnings;
    private Long totalBookings;
    private String period;
}

