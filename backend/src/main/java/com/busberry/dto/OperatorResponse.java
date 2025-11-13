package com.busberry.dto;

import lombok.Data;

@Data
public class OperatorResponse {
    private String id;
    private String companyName;
    private String ownerName;
    private String email;
    private String phone;
    private Boolean isVerified;
    private Boolean isActive;
}

