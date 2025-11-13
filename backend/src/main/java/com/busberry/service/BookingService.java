package com.busberry.service;

import com.busberry.dto.BookingRequest;
import com.busberry.dto.BookingResponse;
import com.busberry.model.Booking;
import com.busberry.model.Trip;
import com.busberry.model.User;
import com.busberry.repository.BookingRepository;
import com.busberry.repository.TripRepository;
import com.busberry.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class BookingService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private TripRepository tripRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public BookingResponse createBooking(BookingRequest request, String userEmail) {
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Trip trip = tripRepository.findById(request.getTripId())
            .orElseThrow(() -> new RuntimeException("Trip not found"));
        
        Booking booking = new Booking();
        booking.setBookingId(generateBookingId());
        booking.setUserId(user.getId());
        booking.setTripId(trip.getId());
        booking.setBusId(trip.getBusId());
        booking.setOperatorId(trip.getOperatorId());
        booking.setCreatedAt(LocalDateTime.now());
        booking.setUpdatedAt(LocalDateTime.now());
        
        // Map passengers
        booking.setPassengers(request.getPassengers().stream()
            .map(p -> {
                Booking.Passenger passenger = new Booking.Passenger();
                passenger.setName(p.getName());
                passenger.setAge(p.getAge());
                passenger.setGender(p.getGender());
                passenger.setSeatNumber(p.getSeatNumber());
                return passenger;
            })
            .collect(Collectors.toList()));
        
        // Calculate fare
        double totalFare = trip.getFare() * request.getPassengers().size();
        booking.setTotalFare(totalFare);
        booking.setFinalAmount(totalFare);
        booking.setPaymentStatus("PENDING");
        booking.setBookingStatus("CONFIRMED");
        
        booking = bookingRepository.save(booking);
        
        return mapToBookingResponse(booking);
    }
    
    public BookingResponse getBooking(String bookingId) {
        Booking booking = bookingRepository.findByBookingId(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        return mapToBookingResponse(booking);
    }
    
    public List<BookingResponse> getUserBookings(String userEmail) {
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new RuntimeException("User not found"));
        return bookingRepository.findByUserId(user.getId()).stream()
            .map(this::mapToBookingResponse)
            .collect(Collectors.toList());
    }
    
    public BookingResponse cancelBooking(String bookingId, String userEmail, String reason) {
        Booking booking = bookingRepository.findByBookingId(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        User user = userRepository.findByEmail(userEmail)
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        if (!booking.getUserId().equals(user.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        booking.setBookingStatus("CANCELLED");
        booking.setCancellationReason(reason);
        booking.setCancelledAt(LocalDateTime.now());
        booking.setRefundStatus("PENDING");
        booking.setUpdatedAt(LocalDateTime.now());
        
        booking = bookingRepository.save(booking);
        return mapToBookingResponse(booking);
    }
    
    public byte[] generateTicketPdf(String bookingId) {
        // PDF generation logic using iText
        // This is a placeholder
        return new byte[0];
    }
    
    private String generateBookingId() {
        return "BB-" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd")) + 
               "-" + String.format("%05d", (int)(Math.random() * 100000));
    }
    
    private BookingResponse mapToBookingResponse(Booking booking) {
        BookingResponse response = new BookingResponse();
        response.setBookingId(booking.getBookingId());
        response.setStatus(booking.getBookingStatus());
        response.setTotalFare(booking.getTotalFare());
        response.setFinalAmount(booking.getFinalAmount());
        response.setPaymentStatus(booking.getPaymentStatus());
        return response;
    }
}

