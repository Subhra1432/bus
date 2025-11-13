package com.busberry.service;

import com.busberry.dto.*;
import com.busberry.model.*;
import com.busberry.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {
    
    @Autowired
    private OperatorRepository operatorRepository;
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private BusRepository busRepository;
    
    @Autowired
    private TripRepository tripRepository;
    
    @Autowired
    private CouponRepository couponRepository;
    
    public AdminDashboardResponse getDashboardStats() {
        AdminDashboardResponse response = new AdminDashboardResponse();
        
        long totalBookings = bookingRepository.count();
        double totalRevenue = bookingRepository.findAll().stream()
            .filter(b -> b.getPaymentStatus().equals("SUCCESS"))
            .mapToDouble(Booking::getFinalAmount)
            .sum();
        
        long activeBuses = busRepository.findByIsActiveTrue().size();
        long activeOperators = operatorRepository.findAll().stream()
            .filter(Operator::getIsActive)
            .count();
        
        LocalDate today = LocalDate.now();
        long todayBookings = bookingRepository.findAll().stream()
            .filter(b -> b.getCreatedAt().toLocalDate().equals(today))
            .count();
        
        double todayRevenue = bookingRepository.findAll().stream()
            .filter(b -> b.getCreatedAt().toLocalDate().equals(today))
            .filter(b -> b.getPaymentStatus().equals("SUCCESS"))
            .mapToDouble(Booking::getFinalAmount)
            .sum();
        
        response.setTotalBookings(totalBookings);
        response.setTotalRevenue(totalRevenue);
        response.setActiveBuses(activeBuses);
        response.setActiveOperators(activeOperators);
        response.setTodayBookings(todayBookings);
        response.setTodayRevenue(todayRevenue);
        
        return response;
    }
    
    public List<OperatorResponse> getAllOperators(String status) {
        List<Operator> operators = operatorRepository.findAll();
        
        if (status != null && !status.isEmpty()) {
            if (status.equals("verified")) {
                operators = operators.stream()
                    .filter(Operator::getIsVerified)
                    .collect(Collectors.toList());
            } else if (status.equals("pending")) {
                operators = operators.stream()
                    .filter(o -> !o.getIsVerified())
                    .collect(Collectors.toList());
            }
        }
        
        return operators.stream()
            .map(this::mapToOperatorResponse)
            .collect(Collectors.toList());
    }
    
    public void approveOperator(String operatorId) {
        Operator operator = operatorRepository.findById(operatorId)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        operator.setIsVerified(true);
        operator.setIsActive(true);
        operator.setUpdatedAt(LocalDateTime.now());
        operatorRepository.save(operator);
    }
    
    public void rejectOperator(String operatorId, String reason) {
        Operator operator = operatorRepository.findById(operatorId)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        operator.setIsVerified(false);
        operator.setIsActive(false);
        operator.setUpdatedAt(LocalDateTime.now());
        operatorRepository.save(operator);
    }
    
    public List<BookingResponse> getAllBookings(String status) {
        List<Booking> bookings = bookingRepository.findAll();
        
        if (status != null && !status.isEmpty()) {
            bookings = bookings.stream()
                .filter(b -> b.getBookingStatus().equals(status))
                .collect(Collectors.toList());
        }
        
        return bookings.stream()
            .map(this::mapToBookingResponse)
            .collect(Collectors.toList());
    }
    
    public CouponResponse createCoupon(CouponRequest request) {
        Coupon coupon = new Coupon();
        coupon.setCode(request.getCode().toUpperCase());
        coupon.setTitle(request.getTitle());
        coupon.setDescription(request.getDescription());
        coupon.setDiscountType(request.getDiscountType());
        coupon.setDiscountValue(request.getDiscountValue());
        coupon.setMinAmount(request.getMinAmount());
        coupon.setMaxDiscount(request.getMaxDiscount());
        coupon.setValidFrom(request.getValidFrom());
        coupon.setValidTo(request.getValidTo());
        coupon.setUsageLimit(request.getUsageLimit());
        coupon.setIsActive(true);
        coupon.setCreatedAt(LocalDateTime.now());
        coupon.setUpdatedAt(LocalDateTime.now());
        
        coupon = couponRepository.save(coupon);
        return mapToCouponResponse(coupon);
    }
    
    public List<CouponResponse> getAllCoupons() {
        return couponRepository.findAll().stream()
            .map(this::mapToCouponResponse)
            .collect(Collectors.toList());
    }
    
    public CouponResponse updateCoupon(String couponId, CouponRequest request) {
        Coupon coupon = couponRepository.findById(couponId)
            .orElseThrow(() -> new RuntimeException("Coupon not found"));
        
        coupon.setTitle(request.getTitle());
        coupon.setDescription(request.getDescription());
        coupon.setDiscountValue(request.getDiscountValue());
        coupon.setValidFrom(request.getValidFrom());
        coupon.setValidTo(request.getValidTo());
        coupon.setIsActive(request.getIsActive());
        coupon.setUpdatedAt(LocalDateTime.now());
        
        coupon = couponRepository.save(coupon);
        return mapToCouponResponse(coupon);
    }
    
    public void deleteCoupon(String couponId) {
        couponRepository.deleteById(couponId);
    }
    
    public AdminAnalyticsResponse getAnalytics(String type, String period) {
        AdminAnalyticsResponse response = new AdminAnalyticsResponse();
        // Analytics implementation
        return response;
    }
    
    public List<LiveBusResponse> getLiveBuses() {
        // Live bus tracking implementation
        return List.of();
    }
    
    public List<BookingResponse> getFraudBookings() {
        // Fraud detection implementation
        return List.of();
    }
    
    private OperatorResponse mapToOperatorResponse(Operator operator) {
        OperatorResponse response = new OperatorResponse();
        response.setId(operator.getId());
        response.setCompanyName(operator.getCompanyName());
        response.setOwnerName(operator.getOwnerName());
        response.setEmail(operator.getEmail());
        response.setPhone(operator.getPhone());
        response.setIsVerified(operator.getIsVerified());
        response.setIsActive(operator.getIsActive());
        return response;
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
    
    private CouponResponse mapToCouponResponse(Coupon coupon) {
        CouponResponse response = new CouponResponse();
        response.setId(coupon.getId());
        response.setCode(coupon.getCode());
        response.setTitle(coupon.getTitle());
        response.setDiscountType(coupon.getDiscountType());
        response.setDiscountValue(coupon.getDiscountValue());
        response.setValidFrom(coupon.getValidFrom());
        response.setValidTo(coupon.getValidTo());
        response.setIsActive(coupon.getIsActive());
        return response;
    }
}

