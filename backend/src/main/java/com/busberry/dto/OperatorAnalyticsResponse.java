package com.busberry.dto;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class OperatorAnalyticsResponse {
    private Map<String, Double> earningsByRoute;
    private List<DailyBookingStats> dailyBookings;
    private Double averageOccupancy;
    private Integer totalTrips;
    private Integer completedTrips;
    
    @Data
    public static class DailyBookingStats {
        private String date;
        private Long bookings;
        private Double revenue;
    }
}

