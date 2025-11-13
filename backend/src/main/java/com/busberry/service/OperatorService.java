package com.busberry.service;

import com.busberry.dto.*;
import com.busberry.model.*;
import com.busberry.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class OperatorService {
    
    @Autowired
    private OperatorRepository operatorRepository;
    
    @Autowired
    private BusRepository busRepository;
    
    @Autowired
    private RouteRepository routeRepository;
    
    @Autowired
    private TripRepository tripRepository;
    
    @Autowired
    private BookingRepository bookingRepository;
    
    public BusResponse registerBus(BusRequest request, String operatorEmail) {
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        if (busRepository.findByVehicleNumber(request.getVehicleNumber()).isPresent()) {
            throw new RuntimeException("Vehicle number already exists");
        }
        
        Bus bus = new Bus();
        bus.setOperatorId(operator.getId());
        bus.setBusName(request.getBusName());
        bus.setVehicleNumber(request.getVehicleNumber());
        bus.setChassisNumber(request.getChassisNumber());
        bus.setRegistrationNumber(request.getRegistrationNumber());
        bus.setSeatsCount(request.getSeatsCount());
        bus.setIsAC(request.getIsAC());
        bus.setAmenities(request.getAmenities());
        bus.setSeatingLayout(request.getSeatingLayout());
        bus.setGpsDeviceId(request.getGpsDeviceId());
        bus.setCreatedAt(LocalDateTime.now());
        bus.setUpdatedAt(LocalDateTime.now());
        
        // Initialize seat map
        Bus.SeatMap seatMap = new Bus.SeatMap();
        seatMap.setLayout(generateSeatLayout(request.getSeatsCount(), request.getSeatingLayout()));
        bus.setSeatMap(seatMap);
        
        bus = busRepository.save(bus);
        return mapToBusResponse(bus);
    }
    
    public List<BusResponse> getMyBuses(String operatorEmail) {
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        return busRepository.findByOperatorId(operator.getId()).stream()
            .map(this::mapToBusResponse)
            .collect(Collectors.toList());
    }
    
    public BusResponse getBus(String busId) {
        Bus bus = busRepository.findById(busId)
            .orElseThrow(() -> new RuntimeException("Bus not found"));
        return mapToBusResponse(bus);
    }
    
    public BusResponse updateBus(String busId, BusRequest request, String operatorEmail) {
        Bus bus = busRepository.findById(busId)
            .orElseThrow(() -> new RuntimeException("Bus not found"));
        
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        if (!bus.getOperatorId().equals(operator.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        bus.setBusName(request.getBusName());
        bus.setIsAC(request.getIsAC());
        bus.setAmenities(request.getAmenities());
        bus.setUpdatedAt(LocalDateTime.now());
        
        bus = busRepository.save(bus);
        return mapToBusResponse(bus);
    }
    
    public void uploadBusImages(String busId, MultipartFile[] files, String operatorEmail) {
        Bus bus = busRepository.findById(busId)
            .orElseThrow(() -> new RuntimeException("Bus not found"));
        
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        if (!bus.getOperatorId().equals(operator.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        // Image upload logic - save to storage and update URLs
        // This is a placeholder - implement actual file storage
    }
    
    public RouteResponse createRoute(RouteRequest request, String operatorEmail) {
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        Bus bus = busRepository.findById(request.getBusId())
            .orElseThrow(() -> new RuntimeException("Bus not found"));
        
        if (!bus.getOperatorId().equals(operator.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        Route route = new Route();
        route.setBusId(request.getBusId());
        route.setFrom(request.getFrom());
        route.setTo(request.getTo());
        route.setDistance(request.getDistance());
        route.setDuration(request.getDuration());
        route.setStops(request.getStops().stream().map(s -> {
            Route.Stop stop = new Route.Stop();
            stop.setName(s.getName());
            stop.setArrivalTime(s.getArrivalTime());
            stop.setDepartureTime(s.getDepartureTime());
            stop.setSequence(s.getSequence());
            return stop;
        }).collect(Collectors.toList()));
        route.setBaseFare(request.getBaseFare());
        route.setCreatedAt(LocalDateTime.now());
        route.setUpdatedAt(LocalDateTime.now());
        
        route = routeRepository.save(route);
        return mapToRouteResponse(route);
    }
    
    public List<RouteResponse> getMyRoutes(String operatorEmail) {
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        List<String> busIds = busRepository.findByOperatorId(operator.getId()).stream()
            .map(Bus::getId)
            .collect(Collectors.toList());
        
        return routeRepository.findAll().stream()
            .filter(r -> busIds.contains(r.getBusId()))
            .map(this::mapToRouteResponse)
            .collect(Collectors.toList());
    }
    
    public TripResponse createTrip(TripRequest request, String operatorEmail) {
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        Bus bus = busRepository.findById(request.getBusId())
            .orElseThrow(() -> new RuntimeException("Bus not found"));
        
        if (!bus.getOperatorId().equals(operator.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        Trip trip = new Trip();
        trip.setBusId(request.getBusId());
        trip.setRouteId(request.getRouteId());
        trip.setOperatorId(operator.getId());
        trip.setDepartureDate(request.getDepartureDate());
        trip.setDepartureTime(request.getDepartureTime());
        trip.setArrivalDate(request.getArrivalDate());
        trip.setArrivalTime(request.getArrivalTime());
        trip.setFare(request.getFare());
        trip.setStatus("SCHEDULED");
        trip.setDriverId(request.getDriverId());
        
        // Initialize available seats
        Bus busEntity = busRepository.findById(request.getBusId()).orElseThrow();
        for (int i = 1; i <= busEntity.getSeatsCount(); i++) {
            trip.getAvailableSeats().add(i);
        }
        
        trip.setCreatedAt(LocalDateTime.now());
        trip.setUpdatedAt(LocalDateTime.now());
        
        trip = tripRepository.save(trip);
        return mapToTripResponse(trip);
    }
    
    public List<TripResponse> getMyTrips(String operatorEmail, String status) {
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        List<Trip> trips = tripRepository.findByOperatorId(operator.getId());
        
        if (status != null && !status.isEmpty()) {
            trips = trips.stream()
                .filter(t -> t.getStatus().equals(status))
                .collect(Collectors.toList());
        }
        
        return trips.stream()
            .map(this::mapToTripResponse)
            .collect(Collectors.toList());
    }
    
    public List<PassengerListResponse> getTripPassengers(String tripId, String operatorEmail) {
        Trip trip = tripRepository.findById(tripId)
            .orElseThrow(() -> new RuntimeException("Trip not found"));
        
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        if (!trip.getOperatorId().equals(operator.getId())) {
            throw new RuntimeException("Unauthorized");
        }
        
        List<Booking> bookings = bookingRepository.findByTripId(tripId);
        
        return bookings.stream()
            .filter(b -> b.getBookingStatus().equals("CONFIRMED"))
            .flatMap(b -> b.getPassengers().stream().map(p -> {
                PassengerListResponse response = new PassengerListResponse();
                response.setName(p.getName());
                response.setAge(p.getAge());
                response.setGender(p.getGender());
                response.setSeatNumber(p.getSeatNumber());
                response.setBoardingPoint(b.getBoardingPoint() != null ? b.getBoardingPoint().getName() : "");
                return response;
            }))
            .collect(Collectors.toList());
    }
    
    public EarningsResponse getEarnings(String operatorEmail, String period) {
        Operator operator = operatorRepository.findByEmail(operatorEmail)
            .orElseThrow(() -> new RuntimeException("Operator not found"));
        
        List<Booking> bookings = bookingRepository.findByOperatorId(operator.getId());
        
        LocalDate startDate = getStartDateForPeriod(period);
        bookings = bookings.stream()
            .filter(b -> b.getCreatedAt().toLocalDate().isAfter(startDate.minusDays(1)))
            .filter(b -> b.getPaymentStatus().equals("SUCCESS"))
            .collect(Collectors.toList());
        
        double totalEarnings = bookings.stream()
            .mapToDouble(Booking::getFinalAmount)
            .sum();
        
        long totalBookings = bookings.size();
        
        EarningsResponse response = new EarningsResponse();
        response.setTotalEarnings(totalEarnings);
        response.setTotalBookings(totalBookings);
        response.setPeriod(period);
        return response;
    }
    
    public OperatorAnalyticsResponse getAnalytics(String operatorEmail, String period) {
        // Analytics implementation
        OperatorAnalyticsResponse response = new OperatorAnalyticsResponse();
        return response;
    }
    
    public List<PayoutResponse> getPayouts(String operatorEmail) {
        // Payout implementation
        return List.of();
    }
    
    public PayoutResponse requestPayout(String operatorEmail, Double amount) {
        // Payout request implementation
        PayoutResponse response = new PayoutResponse();
        return response;
    }
    
    private String generateSeatLayout(int seatsCount, String layoutType) {
        // Generate seat layout JSON based on layout type
        // This is a simplified version
        return "{\"layout\":\"" + layoutType + "\",\"seats\":" + seatsCount + "}";
    }
    
    private LocalDate getStartDateForPeriod(String period) {
        LocalDate now = LocalDate.now();
        return switch (period.toLowerCase()) {
            case "daily" -> now;
            case "weekly" -> now.minusWeeks(1);
            case "monthly" -> now.minusMonths(1);
            case "yearly" -> now.minusYears(1);
            default -> now.minusMonths(1);
        };
    }
    
    private BusResponse mapToBusResponse(Bus bus) {
        BusResponse response = new BusResponse();
        response.setId(bus.getId());
        response.setBusName(bus.getBusName());
        response.setVehicleNumber(bus.getVehicleNumber());
        response.setSeatsCount(bus.getSeatsCount());
        response.setIsAC(bus.getIsAC());
        response.setAmenities(bus.getAmenities());
        return response;
    }
    
    private RouteResponse mapToRouteResponse(Route route) {
        RouteResponse response = new RouteResponse();
        response.setId(route.getId());
        response.setFrom(route.getFrom());
        response.setTo(route.getTo());
        response.setDistance(route.getDistance());
        response.setDuration(route.getDuration());
        response.setBaseFare(route.getBaseFare());
        return response;
    }
    
    private TripResponse mapToTripResponse(Trip trip) {
        TripResponse response = new TripResponse();
        response.setId(trip.getId());
        response.setDepartureDate(trip.getDepartureDate());
        response.setDepartureTime(trip.getDepartureTime());
        response.setArrivalDate(trip.getArrivalDate());
        response.setArrivalTime(trip.getArrivalTime());
        response.setFare(trip.getFare());
        response.setStatus(trip.getStatus());
        response.setAvailableSeats(trip.getAvailableSeats().size());
        return response;
    }
}

