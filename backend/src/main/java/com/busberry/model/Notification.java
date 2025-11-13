package com.busberry.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Document(collection = "notifications")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Notification {
    @Id
    private String id;
    
    private String userId;
    private String operatorId;
    private String type; // BOOKING, CANCELLATION, PAYMENT, REMINDER
    private String title;
    private String message;
    private Boolean isRead = false;
    private Map<String, Object> metadata = new HashMap<>();
    private LocalDateTime createdAt;
}

