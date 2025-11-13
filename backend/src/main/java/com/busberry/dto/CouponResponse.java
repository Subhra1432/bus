package com.busberry.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CouponResponse {
    private String id;
    private String code;
    private String title;
    private String discountType;
    private Double discountValue;
    private LocalDate validFrom;
    private LocalDate validTo;
    private Boolean isActive;
}

