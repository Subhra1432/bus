package com.busberry.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "coupons")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Coupon {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String code; // Uppercase
    
    private String title;
    private String description;
    private String discountType; // PERCENTAGE, FIXED
    private Double discountValue;
    private Double minAmount;
    private Double maxDiscount;
    
    private LocalDate validFrom;
    private LocalDate validTo;
    
    private Integer usageLimit;
    private Integer usedCount = 0;
    
    private List<String> applicableRoutes = new ArrayList<>(); // City pairs
    private List<String> applicableUsers = new ArrayList<>(); // User IDs
    
    private Boolean isActive = true;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

