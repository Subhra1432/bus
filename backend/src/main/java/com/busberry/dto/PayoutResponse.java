package com.busberry.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class PayoutResponse {
    private String id;
    private Double amount;
    private String status;
    private LocalDateTime processedAt;
    private LocalDateTime createdAt;
}

