package com.busberry.controller;

import com.busberry.dto.LoginRequest;
import com.busberry.dto.RegisterRequest;
import com.busberry.dto.AuthResponse;
import com.busberry.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*")
public class AuthController {
    
    @Autowired
    private AuthService authService;
    
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }
    
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
    
    @PostMapping("/refresh")
    public ResponseEntity<AuthResponse> refreshToken(@RequestBody String refreshToken) {
        return ResponseEntity.ok(authService.refreshToken(refreshToken));
    }
    
    @PostMapping("/verify-email")
    public ResponseEntity<?> verifyEmail(@RequestParam String token) {
        authService.verifyEmail(token);
        return ResponseEntity.ok("Email verified successfully");
    }
    
    @PostMapping("/verify-phone")
    public ResponseEntity<?> verifyPhone(@RequestParam String phone, @RequestParam String otp) {
        authService.verifyPhone(phone, otp);
        return ResponseEntity.ok("Phone verified successfully");
    }
    
    @PostMapping("/send-otp")
    public ResponseEntity<?> sendOTP(@RequestParam String phone) {
        authService.sendOTP(phone);
        return ResponseEntity.ok("OTP sent successfully");
    }
}

