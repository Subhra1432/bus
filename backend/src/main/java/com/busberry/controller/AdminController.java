package com.busberry.controller;

import com.busberry.dto.*;
import com.busberry.service.AdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*")
@PreAuthorize("hasRole('ADMIN')")
public class AdminController {
    
    @Autowired
    private AdminService adminService;
    
    // Dashboard
    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardResponse> getDashboard() {
        return ResponseEntity.ok(adminService.getDashboardStats());
    }
    
    // Operator Management
    @GetMapping("/operators")
    public ResponseEntity<List<OperatorResponse>> getAllOperators(
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(adminService.getAllOperators(status));
    }
    
    @PostMapping("/operators/{operatorId}/approve")
    public ResponseEntity<?> approveOperator(@PathVariable String operatorId) {
        adminService.approveOperator(operatorId);
        return ResponseEntity.ok("Operator approved successfully");
    }
    
    @PostMapping("/operators/{operatorId}/reject")
    public ResponseEntity<?> rejectOperator(
            @PathVariable String operatorId,
            @RequestParam(required = false) String reason) {
        adminService.rejectOperator(operatorId, reason);
        return ResponseEntity.ok("Operator rejected");
    }
    
    // Bookings Management
    @GetMapping("/bookings")
    public ResponseEntity<List<BookingResponse>> getAllBookings(
            @RequestParam(required = false) String status) {
        return ResponseEntity.ok(adminService.getAllBookings(status));
    }
    
    // Coupon Management
    @PostMapping("/coupons")
    public ResponseEntity<CouponResponse> createCoupon(@Valid @RequestBody CouponRequest request) {
        return ResponseEntity.ok(adminService.createCoupon(request));
    }
    
    @GetMapping("/coupons")
    public ResponseEntity<List<CouponResponse>> getAllCoupons() {
        return ResponseEntity.ok(adminService.getAllCoupons());
    }
    
    @PutMapping("/coupons/{couponId}")
    public ResponseEntity<CouponResponse> updateCoupon(
            @PathVariable String couponId,
            @Valid @RequestBody CouponRequest request) {
        return ResponseEntity.ok(adminService.updateCoupon(couponId, request));
    }
    
    @DeleteMapping("/coupons/{couponId}")
    public ResponseEntity<?> deleteCoupon(@PathVariable String couponId) {
        adminService.deleteCoupon(couponId);
        return ResponseEntity.ok("Coupon deleted");
    }
    
    // Analytics
    @GetMapping("/analytics")
    public ResponseEntity<AdminAnalyticsResponse> getAnalytics(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String period) {
        return ResponseEntity.ok(adminService.getAnalytics(type, period));
    }
    
    // Live Monitoring
    @GetMapping("/buses/live")
    public ResponseEntity<List<LiveBusResponse>> getLiveBuses() {
        return ResponseEntity.ok(adminService.getLiveBuses());
    }
    
    // Fraud Detection
    @GetMapping("/fraud/bookings")
    public ResponseEntity<List<BookingResponse>> getFraudBookings() {
        return ResponseEntity.ok(adminService.getFraudBookings());
    }
}

