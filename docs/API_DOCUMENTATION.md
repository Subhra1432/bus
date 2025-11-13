# BusBerry API Documentation

Base URL: `http://localhost:8080/api`

## Authentication

All protected endpoints require a JWT token in the Authorization header:
```
Authorization: Bearer <token>
```

---

## Public Endpoints

### 1. Register User
**POST** `/auth/register`

Request Body:
```json
{
  "email": "user@example.com",
  "phone": "9876543210",
  "password": "SecurePass123!",
  "firstName": "John",
  "lastName": "Doe",
  "referralCode": "BB12345678" // Optional
}
```

Response:
```json
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "refreshToken": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "user": {
    "id": "507f1f77bcf86cd799439011",
    "email": "user@example.com",
    "phone": "9876543210",
    "firstName": "John",
    "lastName": "Doe",
    "role": "PASSENGER"
  }
}
```

### 2. Login
**POST** `/auth/login`

Request Body:
```json
{
  "email": "user@example.com",
  "password": "SecurePass123!"
}
```

Response: Same as Register

### 3. Search Buses
**GET** `/public/search`

Query Parameters:
- `from` (required): Departure city
- `to` (required): Destination city
- `date` (required): Travel date (YYYY-MM-DD)

Response:
```json
{
  "trips": [
    {
      "id": "507f1f77bcf86cd799439011",
      "busName": "Luxury Express",
      "from": "Mumbai",
      "to": "Pune",
      "departureTime": "08:00",
      "arrivalTime": "11:30",
      "fare": 450.0,
      "availableSeats": 35,
      "amenities": ["WiFi", "AC", "Charging"],
      "operatorName": "Premium Travels"
    }
  ]
}
```

---

## Passenger Endpoints

### 4. Create Booking
**POST** `/bookings`

Request Body:
```json
{
  "tripId": "507f1f77bcf86cd799439011",
  "passengers": [
    {
      "name": "John Doe",
      "age": 30,
      "gender": "MALE",
      "seatNumber": 12
    }
  ],
  "boardingPoint": "Mumbai Central",
  "droppingPoint": "Pune Station",
  "couponCode": "FIRST100",
  "paymentMethod": "UPI"
}
```

Response:
```json
{
  "bookingId": "BB-20241201-12345",
  "status": "CONFIRMED",
  "totalFare": 450.0,
  "finalAmount": 350.0,
  "paymentStatus": "SUCCESS",
  "ticketPdfUrl": "/api/bookings/BB-20241201-12345/ticket",
  "qrCode": "data:image/png;base64,..."
}
```

### 5. Get My Bookings
**GET** `/bookings/user/my-bookings`

Response:
```json
{
  "bookings": [
    {
      "bookingId": "BB-20241201-12345",
      "status": "CONFIRMED",
      "from": "Mumbai",
      "to": "Pune",
      "departureDate": "2024-12-01",
      "totalFare": 450.0
    }
  ]
}
```

### 6. Cancel Booking
**POST** `/bookings/{bookingId}/cancel?reason=Change of plans`

Response:
```json
{
  "bookingId": "BB-20241201-12345",
  "status": "CANCELLED",
  "refundAmount": 405.0,
  "refundStatus": "PENDING"
}
```

### 7. Download Ticket
**GET** `/bookings/{bookingId}/ticket`

Returns: PDF file

---

## Operator Endpoints

### 8. Register Bus
**POST** `/operator/buses`

Request Body:
```json
{
  "busName": "Luxury Express",
  "vehicleNumber": "MH-01-AB-1234",
  "chassisNumber": "CH123456789",
  "registrationNumber": "REG123456",
  "seatsCount": 40,
  "isAC": true,
  "amenities": ["WiFi", "Charging", "Entertainment"],
  "seatingLayout": "2x2",
  "images": ["url1", "url2"],
  "gpsDeviceId": "GPS123"
}
```

### 9. Get My Buses
**GET** `/operator/buses`

### 10. Create Route
**POST** `/operator/routes`

Request Body:
```json
{
  "busId": "507f1f77bcf86cd799439011",
  "from": "Mumbai",
  "to": "Pune",
  "distance": 150,
  "duration": 210,
  "stops": [
    {
      "name": "Thane",
      "arrivalTime": "08:30",
      "departureTime": "08:35",
      "sequence": 1
    }
  ],
  "baseFare": 450.0
}
```

### 11. Create Trip
**POST** `/operator/trips`

Request Body:
```json
{
  "busId": "507f1f77bcf86cd799439011",
  "routeId": "507f1f77bcf86cd799439012",
  "departureDate": "2024-12-01",
  "departureTime": "08:00",
  "arrivalDate": "2024-12-01",
  "arrivalTime": "11:30",
  "fare": 450.0,
  "driverId": "507f1f77bcf86cd799439013"
}
```

### 12. Get Earnings
**GET** `/operator/earnings?period=monthly`

---

## Admin Endpoints

### 13. Get Dashboard Stats
**GET** `/admin/dashboard`

Response:
```json
{
  "totalBookings": 1250,
  "totalRevenue": 562500.0,
  "activeBuses": 250,
  "activeOperators": 50,
  "todayBookings": 45,
  "todayRevenue": 20250.0
}
```

### 14. Approve/Reject Operator
**POST** `/admin/operators/{operatorId}/approve`
**POST** `/admin/operators/{operatorId}/reject`

### 15. Create Coupon
**POST** `/admin/coupons`

Request Body:
```json
{
  "code": "WEEKEND25",
  "title": "Weekend Special",
  "description": "25% off on weekends",
  "discountType": "PERCENTAGE",
  "discountValue": 25.0,
  "minAmount": 500.0,
  "maxDiscount": 200.0,
  "validFrom": "2024-12-01",
  "validTo": "2024-12-31",
  "usageLimit": 1000
}
```

### 16. Get Analytics
**GET** `/admin/analytics?type=route&period=monthly`

---

## Error Responses

All errors follow this format:
```json
{
  "error": "Error Type",
  "message": "Detailed error message",
  "timestamp": "2024-12-01T10:00:00Z"
}
```

Common HTTP Status Codes:
- `200` - Success
- `201` - Created
- `400` - Bad Request
- `401` - Unauthorized
- `403` - Forbidden
- `404` - Not Found
- `500` - Internal Server Error

