package com.busberry.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.index.Indexed;

import java.time.LocalDateTime;

@Document(collection = "operators")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Operator {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String email;
    
    @Indexed(unique = true)
    private String phone;
    
    private String password;
    private String companyName;
    private String ownerName;
    
    @Indexed(unique = true, sparse = true)
    private String gstNumber;
    
    private String panNumber;
    
    private Address address;
    private BankDetails bankDetails;
    
    private Boolean isVerified = false;
    private Boolean isActive = false;
    private Double totalEarnings = 0.0;
    private Double pendingPayout = 0.0;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class Address {
        private String street;
        private String city;
        private String state;
        private String pincode;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class BankDetails {
        private String accountNumber;
        private String ifscCode;
        private String bankName;
        private String accountHolderName;
    }
}

