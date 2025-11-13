package com.busberry.dto;

import lombok.Data;

@Data
public class AdminDashboardResponse {
    private Long totalBookings;
    private Double totalRevenue;
    private Long activeBuses;
    private Long activeOperators;
    private Long todayBookings;
    private Double todayRevenue;
}

