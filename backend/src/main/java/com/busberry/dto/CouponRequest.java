package com.busberry.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDate;

@Data
public class CouponRequest {
    @NotBlank(message = "Coupon code is required")
    private String code;
    
    @NotBlank(message = "Title is required")
    private String title;
    
    private String description;
    
    @NotBlank(message = "Discount type is required")
    private String discountType; // PERCENTAGE, FIXED
    
    @NotNull(message = "Discount value is required")
    @Positive(message = "Discount value must be positive")
    private Double discountValue;
    
    private Double minAmount;
    private Double maxDiscount;
    
    @NotNull(message = "Valid from date is required")
    private LocalDate validFrom;
    
    @NotNull(message = "Valid to date is required")
    private LocalDate validTo;
    
    private Integer usageLimit;
    private Boolean isActive = true;
}

