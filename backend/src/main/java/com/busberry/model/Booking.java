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

@Document(collection = "bookings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Booking {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String bookingId; // BB-YYYYMMDD-XXXXX
    
    private String userId;
    private String tripId;
    private String busId;
    private String operatorId;
    
    private List<Passenger> passengers = new ArrayList<>();
    
    private BoardingPoint boardingPoint;
    private DroppingPoint droppingPoint;
    
    private Double totalFare;
    private Double discount = 0.0;
    private String couponCode;
    private Double finalAmount;
    
    private String paymentStatus; // PENDING, SUCCESS, FAILED, REFUNDED
    private String paymentMethod; // UPI, CARD, NETBANKING, WALLET
    private String transactionId;
    
    private String bookingStatus; // CONFIRMED, CANCELLED, COMPLETED
    private String cancellationReason;
    private LocalDateTime cancelledAt;
    private Double refundAmount;
    private String refundStatus; // PENDING, COMPLETED
    
    private String ticketPdfUrl;
    private String qrCode;
    private Boolean whatsappSent = false;
    
    @Indexed
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Passenger {
        private String name;
        private Integer age;
        private String gender;
        private Integer seatNumber;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BoardingPoint {
        private String name;
        private String time;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class DroppingPoint {
        private String name;
        private String time;
    }
}

