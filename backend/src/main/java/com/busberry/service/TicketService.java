package com.busberry.service;

import com.busberry.model.Booking;
import com.busberry.model.Trip;
import com.busberry.model.User;
import com.busberry.repository.BookingRepository;
import com.busberry.repository.TripRepository;
import com.busberry.repository.UserRepository;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;

@Service
public class TicketService {
    
    @Autowired
    private BookingRepository bookingRepository;
    
    @Autowired
    private TripRepository tripRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public byte[] generateTicketPdf(String bookingId) {
        Booking booking = bookingRepository.findByBookingId(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        Trip trip = tripRepository.findById(booking.getTripId())
            .orElseThrow(() -> new RuntimeException("Trip not found"));
        
        User user = userRepository.findById(booking.getUserId())
            .orElseThrow(() -> new RuntimeException("User not found"));
        
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            PdfWriter writer = new PdfWriter(baos);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);
            
            // Header
            document.add(new Paragraph("BusBerry - Bus Ticket")
                .setFontSize(20)
                .setBold());
            
            document.add(new Paragraph("Booking ID: " + booking.getBookingId())
                .setFontSize(12));
            
            // Passenger Details
            document.add(new Paragraph("\nPassenger Details:")
                .setBold());
            
            for (Booking.Passenger passenger : booking.getPassengers()) {
                document.add(new Paragraph("Name: " + passenger.getName()));
                document.add(new Paragraph("Age: " + passenger.getAge()));
                document.add(new Paragraph("Seat: " + passenger.getSeatNumber()));
            }
            
            // Trip Details
            document.add(new Paragraph("\nTrip Details:")
                .setBold());
            document.add(new Paragraph("Date: " + trip.getDepartureDate()));
            document.add(new Paragraph("Time: " + trip.getDepartureTime()));
            
            // Payment Details
            document.add(new Paragraph("\nPayment Details:")
                .setBold());
            document.add(new Paragraph("Amount: ₹" + booking.getFinalAmount()));
            document.add(new Paragraph("Status: " + booking.getPaymentStatus()));
            
            // QR Code
            String qrCodeData = generateQRCode(bookingId);
            document.add(new Paragraph("\nQR Code: " + qrCodeData));
            
            document.close();
            return baos.toByteArray();
            
        } catch (Exception e) {
            throw new RuntimeException("Error generating PDF", e);
        }
    }
    
    public String generateQRCode(String bookingId) {
        try {
            QRCodeWriter qrCodeWriter = new QRCodeWriter();
            BitMatrix bitMatrix = qrCodeWriter.encode(
                bookingId,
                BarcodeFormat.QR_CODE,
                200,
                200
            );
            
            BufferedImage qrImage = MatrixToImageWriter.toBufferedImage(bitMatrix);
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ImageIO.write(qrImage, "PNG", baos);
            
            byte[] imageBytes = baos.toByteArray();
            return "data:image/png;base64," + Base64.getEncoder().encodeToString(imageBytes);
            
        } catch (WriterException | IOException e) {
            throw new RuntimeException("Error generating QR code", e);
        }
    }
    
    public void updateBookingWithTicket(String bookingId, byte[] pdfBytes, String qrCode) {
        Booking booking = bookingRepository.findByBookingId(bookingId)
            .orElseThrow(() -> new RuntimeException("Booking not found"));
        
        // Save PDF to storage and get URL
        // This is a placeholder - implement actual file storage
        String pdfUrl = "/api/bookings/" + bookingId + "/ticket";
        
        booking.setTicketPdfUrl(pdfUrl);
        booking.setQrCode(qrCode);
        bookingRepository.save(booking);
    }
}

