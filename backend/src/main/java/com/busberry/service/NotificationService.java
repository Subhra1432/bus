package com.busberry.service;

import com.busberry.model.Booking;
import com.busberry.model.Notification;
import com.busberry.model.User;
import com.busberry.repository.NotificationRepository;
import com.busberry.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {
    
    @Autowired
    private NotificationRepository notificationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired(required = false)
    private JavaMailSender mailSender;
    
    @Value("${sms.provider:twilio}")
    private String smsProvider;
    
    public void sendBookingConfirmation(Booking booking) {
        User user = userRepository.findById(booking.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Create notification
        Notification notification = new Notification();
        notification.setUserId(user.getId());
        notification.setType("BOOKING");
        notification.setTitle("Booking Confirmed");
        notification.setMessage("Your booking " + booking.getBookingId() + " has been confirmed.");
        notification.setCreatedAt(LocalDateTime.now());
        notificationRepository.save(notification);
        
        // Send email
        sendEmail(user.getEmail(), "Booking Confirmed", 
            "Your booking " + booking.getBookingId() + " has been confirmed. Amount: ₹" + booking.getFinalAmount());
        
        // Send SMS
        sendSMS(user.getPhone(), "Your BusBerry booking " + booking.getBookingId() + " is confirmed. Amount: ₹" + booking.getFinalAmount());
    }
    
    public void sendTicketEmail(Booking booking, byte[] ticketPdf) {
        User user = userRepository.findById(booking.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        // Send email with ticket attachment
        // This is a placeholder - implement actual email with attachment
        sendEmail(user.getEmail(), "Your Bus Ticket", 
            "Please find your ticket attached. Booking ID: " + booking.getBookingId());
    }
    
    public void sendCancellationNotification(Booking booking) {
        User user = userRepository.findById(booking.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        Notification notification = new Notification();
        notification.setUserId(user.getId());
        notification.setType("CANCELLATION");
        notification.setTitle("Booking Cancelled");
        notification.setMessage("Your booking " + booking.getBookingId() + " has been cancelled. Refund: ₹" + booking.getRefundAmount());
        notification.setCreatedAt(LocalDateTime.now());
        notificationRepository.save(notification);
        
        sendEmail(user.getEmail(), "Booking Cancelled", 
            "Your booking " + booking.getBookingId() + " has been cancelled. Refund amount: ₹" + booking.getRefundAmount());
    }
    
    public void sendOTP(String phone, String otp) {
        String message = "Your BusBerry OTP is: " + otp + ". Valid for 5 minutes.";
        sendSMS(phone, message);
    }
    
    private void sendEmail(String to, String subject, String body) {
        if (mailSender == null) {
            System.out.println("Email not configured. Would send to: " + to);
            System.out.println("Subject: " + subject);
            System.out.println("Body: " + body);
            return;
        }
        
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);
            message.setFrom("noreply@busberry.in");
            mailSender.send(message);
        } catch (Exception e) {
            System.err.println("Error sending email: " + e.getMessage());
        }
    }
    
    private void sendSMS(String phone, String message) {
        // SMS integration (Twilio/AWS SNS)
        // This is a placeholder - implement actual SMS service
        
        System.out.println("SMS not configured. Would send to: " + phone);
        System.out.println("Message: " + message);
        
        // Twilio example:
        // Twilio.init(accountSid, authToken);
        // Message.creator(new PhoneNumber(phone), new PhoneNumber("+1234567890"), message).create();
    }
    
    public List<Notification> getUserNotifications(String userId) {
        return notificationRepository.findByUserId(userId);
    }
}

