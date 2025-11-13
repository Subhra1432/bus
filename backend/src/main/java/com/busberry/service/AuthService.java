package com.busberry.service;

import com.busberry.dto.AuthResponse;
import com.busberry.dto.LoginRequest;
import com.busberry.dto.RegisterRequest;
import com.busberry.model.User;
import com.busberry.repository.UserRepository;
import com.busberry.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class AuthService {
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    @Autowired
    private JwtUtil jwtUtil;
    
    public AuthResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
        if (userRepository.existsByPhone(request.getPhone())) {
            throw new RuntimeException("Phone already exists");
        }
        
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setReferralCode(generateReferralCode());
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        
        // Handle referral
        if (request.getReferralCode() != null) {
            userRepository.findByReferralCode(request.getReferralCode())
                .ifPresent(referrer -> {
                    user.setReferredBy(referrer.getId());
                    // Add referral bonus logic here
                });
        }
        
        user = userRepository.save(user);
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());
        
        return new AuthResponse(token, refreshToken, "Bearer", mapToUserDto(user));
    }
    
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail())
            .orElse(userRepository.findByPhone(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Invalid credentials")));
        
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid credentials");
        }
        
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole());
        String refreshToken = jwtUtil.generateRefreshToken(user.getEmail());
        
        return new AuthResponse(token, refreshToken, "Bearer", mapToUserDto(user));
    }
    
    public AuthResponse refreshToken(String refreshToken) {
        // Validate refresh token and generate new access token
        String username = jwtUtil.extractUsername(refreshToken);
        User user = userRepository.findByEmail(username)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        String newToken = jwtUtil.generateToken(user.getEmail(), user.getRole());
        String newRefreshToken = jwtUtil.generateRefreshToken(user.getEmail());
        
        return new AuthResponse(newToken, newRefreshToken, "Bearer", mapToUserDto(user));
    }
    
    public void verifyEmail(String token) {
        // Email verification logic
    }
    
    public void verifyPhone(String phone, String otp) {
        // OTP verification logic
    }
    
    public void sendOTP(String phone) {
        // Send OTP logic
    }
    
    private String generateReferralCode() {
        return "BB" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
    
    private AuthResponse.UserDto mapToUserDto(User user) {
        return new AuthResponse.UserDto(
            user.getId(),
            user.getEmail(),
            user.getPhone(),
            user.getFirstName(),
            user.getLastName(),
            user.getRole()
        );
    }
}

