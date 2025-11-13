package com.busberry.dto;

import lombok.Data;
import java.util.List;
import java.util.Map;

@Data
public class AdminAnalyticsResponse {
    private Map<String, Double> salesHeatmap;
    private List<RoutePerformance> routePerformance;
    private List<SeasonalTrend> seasonalTrends;
    private List<OperatorLeaderboard> operatorLeaderboard;
    private List<HourlyBooking> hourlyBookings;
    
    @Data
    public static class RoutePerformance {
        private String route;
        private Long bookings;
        private Double revenue;
    }
    
    @Data
    public static class SeasonalTrend {
        private String month;
        private Long bookings;
        private Double revenue;
    }
    
    @Data
    public static class OperatorLeaderboard {
        private String operatorName;
        private Long bookings;
        private Double revenue;
    }
    
    @Data
    public static class HourlyBooking {
        private Integer hour;
        private Long bookings;
    }
}

