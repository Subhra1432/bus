package com.busberry.controller;

import com.busberry.dto.BookingRequest;
import com.busberry.dto.BookingResponse;
import com.busberry.service.BookingService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    
    @Autowired
    private BookingService bookingService;
    
    @PostMapping
    public ResponseEntity<BookingResponse> createBooking(
            @Valid @RequestBody BookingRequest request,
            Authentication authentication) {
        String userId = authentication.getName(); // Email from JWT
        return ResponseEntity.ok(bookingService.createBooking(request, userId));
    }
    
    @GetMapping("/{bookingId}")
    public ResponseEntity<BookingResponse> getBooking(@PathVariable String bookingId) {
        return ResponseEntity.ok(bookingService.getBooking(bookingId));
    }
    
    @GetMapping("/user/my-bookings")
    public ResponseEntity<List<BookingResponse>> getMyBookings(Authentication authentication) {
        String userId = authentication.getName();
        return ResponseEntity.ok(bookingService.getUserBookings(userId));
    }
    
    @PostMapping("/{bookingId}/cancel")
    public ResponseEntity<BookingResponse> cancelBooking(
            @PathVariable String bookingId,
            @RequestParam(required = false) String reason,
            Authentication authentication) {
        String userId = authentication.getName();
        return ResponseEntity.ok(bookingService.cancelBooking(bookingId, userId, reason));
    }
    
    @GetMapping("/{bookingId}/ticket")
    public ResponseEntity<byte[]> downloadTicket(@PathVariable String bookingId) {
        return ResponseEntity.ok(bookingService.generateTicketPdf(bookingId));
    }
}

