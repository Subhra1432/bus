package com.busberry.controller;

import com.busberry.dto.*;
import com.busberry.service.OperatorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/operator")
@CrossOrigin(origins = "*")
public class OperatorController {
    
    @Autowired
    private OperatorService operatorService;
    
    // Bus Management
    @PostMapping("/buses")
    public ResponseEntity<BusResponse> registerBus(
            @Valid @RequestBody BusRequest request,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.registerBus(request, operatorEmail));
    }
    
    @GetMapping("/buses")
    public ResponseEntity<List<BusResponse>> getMyBuses(Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.getMyBuses(operatorEmail));
    }
    
    @GetMapping("/buses/{busId}")
    public ResponseEntity<BusResponse> getBus(@PathVariable String busId) {
        return ResponseEntity.ok(operatorService.getBus(busId));
    }
    
    @PutMapping("/buses/{busId}")
    public ResponseEntity<BusResponse> updateBus(
            @PathVariable String busId,
            @Valid @RequestBody BusRequest request,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.updateBus(busId, request, operatorEmail));
    }
    
    @PostMapping("/buses/{busId}/images")
    public ResponseEntity<?> uploadBusImages(
            @PathVariable String busId,
            @RequestParam("files") MultipartFile[] files,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        operatorService.uploadBusImages(busId, files, operatorEmail);
        return ResponseEntity.ok("Images uploaded successfully");
    }
    
    // Route Management
    @PostMapping("/routes")
    public ResponseEntity<RouteResponse> createRoute(
            @Valid @RequestBody RouteRequest request,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.createRoute(request, operatorEmail));
    }
    
    @GetMapping("/routes")
    public ResponseEntity<List<RouteResponse>> getMyRoutes(Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.getMyRoutes(operatorEmail));
    }
    
    // Trip Management
    @PostMapping("/trips")
    public ResponseEntity<TripResponse> createTrip(
            @Valid @RequestBody TripRequest request,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.createTrip(request, operatorEmail));
    }
    
    @GetMapping("/trips")
    public ResponseEntity<List<TripResponse>> getMyTrips(
            @RequestParam(required = false) String status,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.getMyTrips(operatorEmail, status));
    }
    
    @GetMapping("/trips/{tripId}/passengers")
    public ResponseEntity<List<PassengerListResponse>> getTripPassengers(
            @PathVariable String tripId,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.getTripPassengers(tripId, operatorEmail));
    }
    
    // Earnings & Analytics
    @GetMapping("/earnings")
    public ResponseEntity<EarningsResponse> getEarnings(
            @RequestParam(defaultValue = "monthly") String period,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.getEarnings(operatorEmail, period));
    }
    
    @GetMapping("/analytics")
    public ResponseEntity<OperatorAnalyticsResponse> getAnalytics(
            @RequestParam(required = false) String period,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.getAnalytics(operatorEmail, period));
    }
    
    // Payouts
    @GetMapping("/payouts")
    public ResponseEntity<List<PayoutResponse>> getPayouts(Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.getPayouts(operatorEmail));
    }
    
    @PostMapping("/payouts/request")
    public ResponseEntity<PayoutResponse> requestPayout(
            @RequestParam Double amount,
            Authentication authentication) {
        String operatorEmail = authentication.getName();
        return ResponseEntity.ok(operatorService.requestPayout(operatorEmail, amount));
    }
}

