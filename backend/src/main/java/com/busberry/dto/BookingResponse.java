package com.busberry.dto;

import lombok.Data;
import java.util.List;

@Data
public class BookingResponse {
    private String bookingId;
    private String status;
    private Double totalFare;
    private Double finalAmount;
    private String paymentStatus;
    private String ticketPdfUrl;
    private String qrCode;
}

