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

@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;
    
    @Indexed(unique = true)
    private String email;
    
    @Indexed(unique = true)
    private String phone;
    
    private String password;
    private String firstName;
    private String lastName;
    private LocalDate dateOfBirth;
    private String gender; // MALE, FEMALE, OTHER
    
    private Boolean isEmailVerified = false;
    private Boolean isPhoneVerified = false;
    private String role = "PASSENGER"; // PASSENGER, OPERATOR, ADMIN
    
    private Double walletBalance = 0.0;
    private Double cashbackBalance = 0.0;
    private String loyaltyTier = "BRONZE"; // BRONZE, SILVER, GOLD, PLATINUM
    private Integer loyaltyPoints = 0;
    private List<String> badges = new ArrayList<>();
    
    private List<SavedPassenger> savedPassengers = new ArrayList<>();
    private List<SavedRoute> savedRoutes = new ArrayList<>();
    
    @Indexed(unique = true)
    private String referralCode;
    private String referredBy;
    
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SavedPassenger {
        private String name;
        private Integer age;
        private String gender;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    public static class SavedRoute {
        private String from;
        private String to;
    }
}

