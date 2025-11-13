package com.busberry.controller;

import com.busberry.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = "*")
public class PaymentController {
    
    @Autowired
    private PaymentService paymentService;
    
    @PostMapping("/create-order")
    public ResponseEntity<Map<String, Object>> createPaymentOrder(
            @RequestParam String bookingId,
            Authentication authentication) {
        // Get booking and create payment order
        return ResponseEntity.ok(paymentService.createPaymentOrder(null)); // Pass actual booking
    }
    
    @PostMapping("/verify")
    public ResponseEntity<?> verifyPayment(
            @RequestParam String bookingId,
            @RequestParam String orderId,
            @RequestParam String paymentId,
            @RequestParam String signature) {
        
        boolean verified = paymentService.verifyPayment(orderId, paymentId, signature);
        if (verified) {
            paymentService.processPaymentSuccess(bookingId, paymentId, orderId);
            return ResponseEntity.ok("Payment verified successfully");
        } else {
            return ResponseEntity.badRequest().body("Payment verification failed");
        }
    }
    
    @PostMapping("/refund")
    public ResponseEntity<?> processRefund(
            @RequestParam String bookingId,
            @RequestParam Double amount) {
        paymentService.processRefund(bookingId, amount);
        return ResponseEntity.ok("Refund processed successfully");
    }
}

