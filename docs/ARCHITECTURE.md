# BusBerry Platform Architecture

## System Overview

BusBerry is a full-stack bus ticket booking platform built with:
- **Frontend:** HTML5, CSS3, JavaScript (ES6+)
- **Backend:** Java Spring Boot 3.2.0
- **Database:** MongoDB
- **Security:** JWT Authentication, bcrypt password hashing

---

## Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        Frontend Layer                        │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │   HTML   │  │   CSS    │  │    JS    │  │  Assets  │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
└─────────────────────────────────────────────────────────────┘
                            │
                            │ HTTP/REST
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                     API Gateway Layer                        │
│              (Spring Boot REST Controllers)                  │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                    Security Layer                            │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐     │
│  │ JWT Filter   │  │   CORS       │  │  Password    │     │
│  │              │  │   Config     │  │  Encoder     │     │
│  └──────────────┘  └──────────────┘  └──────────────┘     │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                    Service Layer                             │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │   Auth   │  │ Booking  │  │ Operator │  │  Admin   │   │
│  │ Service  │  │ Service  │  │ Service  │  │ Service  │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                  Repository Layer                            │
│              (Spring Data MongoDB)                           │
└─────────────────────────────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────┐
│                    MongoDB Database                          │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │  users   │  │ operators│  │  buses   │  │ bookings │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
│  ┌──────────┐  ┌──────────┐  ┌──────────┐  ┌──────────┐   │
│  │  trips   │  │  routes  │  │ coupons  │  │   ...    │   │
│  └──────────┘  └──────────┘  └──────────┘  └──────────┘   │
└─────────────────────────────────────────────────────────────┘
```

---

## Component Details

### Frontend Architecture

```
frontend/
├── index.html          # Home page
├── css/
│   ├── main.css       # Main stylesheet with theme support
│   └── auth.css       # Authentication pages styles
├── js/
│   ├── theme.js       # Dark/light mode management
│   ├── navigation.js  # Navigation and routing
│   ├── search.js      # Search functionality
│   ├── routes.js      # Popular routes display
│   ├── offers.js      # Coupons and offers
│   ├── stats.js       # Statistics animation
│   ├── chatbot.js     # Chatbot functionality
│   ├── auth.js        # Authentication logic
│   └── main.js        # Main app initialization
└── pages/
    ├── login.html
    ├── register.html
    ├── search-results.html
    ├── booking.html
    ├── passenger-dashboard.html
    ├── operator-dashboard.html
    └── admin-dashboard.html
```

### Backend Architecture

```
backend/
├── src/main/java/com/busberry/
│   ├── BusBerryApplication.java    # Main application class
│   ├── controller/                 # REST Controllers
│   │   ├── AuthController.java
│   │   ├── BookingController.java
│   │   ├── OperatorController.java
│   │   └── AdminController.java
│   ├── service/                    # Business Logic
│   │   ├── AuthService.java
│   │   ├── BookingService.java
│   │   ├── OperatorService.java
│   │   └── AdminService.java
│   ├── repository/                 # Data Access
│   │   ├── UserRepository.java
│   │   ├── OperatorRepository.java
│   │   ├── BusRepository.java
│   │   └── BookingRepository.java
│   ├── model/                      # MongoDB Documents
│   │   ├── User.java
│   │   ├── Operator.java
│   │   ├── Bus.java
│   │   └── Booking.java
│   ├── dto/                        # Data Transfer Objects
│   │   ├── LoginRequest.java
│   │   ├── RegisterRequest.java
│   │   └── BookingRequest.java
│   ├── security/                   # Security Configuration
│   │   ├── SecurityConfig.java
│   │   ├── JwtUtil.java
│   │   ├── JwtRequestFilter.java
│   │   └── JwtAuthenticationEntryPoint.java
│   └── config/                     # Configuration Classes
│       └── MongoConfig.java
└── src/main/resources/
    └── application.properties      # Application configuration
```

---

## Data Flow

### Booking Flow

1. **User searches for buses**
   - Frontend → `GET /api/public/search`
   - Service queries MongoDB for available trips
   - Returns filtered results

2. **User selects bus and seats**
   - Frontend displays seat map
   - User selects seats and enters passenger details

3. **User creates booking**
   - Frontend → `POST /api/bookings`
   - Service validates trip availability
   - Creates booking record
   - Generates booking ID and QR code
   - Returns booking confirmation

4. **Payment processing**
   - Frontend integrates payment gateway
   - Payment webhook updates booking status
   - Generates PDF ticket

5. **Ticket delivery**
   - Email sent with ticket PDF
   - WhatsApp notification (optional)
   - Ticket available in dashboard

---

## Security Architecture

### Authentication Flow

```
1. User Login
   ↓
2. Validate Credentials (bcrypt)
   ↓
3. Generate JWT Access Token (15 min)
   ↓
4. Generate JWT Refresh Token (7 days)
   ↓
5. Return tokens to client
   ↓
6. Client stores tokens
   ↓
7. Subsequent requests include: Authorization: Bearer <token>
   ↓
8. JwtRequestFilter validates token
   ↓
9. Extract user info and set SecurityContext
```

### Authorization

- **Role-based access control (RBAC)**
  - `PASSENGER` - Can book, cancel, view own bookings
  - `OPERATOR` - Can manage buses, routes, trips, view earnings
  - `ADMIN` - Full platform access

### Security Features

- ✅ JWT token-based authentication
- ✅ bcrypt password hashing (10 rounds)
- ✅ CORS configuration
- ✅ Input validation
- ✅ SQL injection prevention (MongoDB)
- ✅ XSS protection
- ✅ Rate limiting (recommended)
- ✅ HTTPS enforcement (production)

---

## Database Design

### Key Collections

1. **users** - Passenger accounts
2. **operators** - Bus owner accounts
3. **buses** - Bus fleet information
4. **routes** - Route definitions
5. **trips** - Scheduled trips
6. **bookings** - Ticket bookings
7. **coupons** - Promotional codes
8. **transactions** - Payment records

### Indexing Strategy

- Unique indexes on: email, phone, vehicle numbers
- Compound indexes on: (from, to, departureDate) for trip search
- TTL indexes on: temporary OTPs, expired sessions

---

## Integration Points

### External Services

1. **Payment Gateway** (Razorpay/PayU)
   - Payment processing
   - Refund handling
   - Webhook callbacks

2. **SMS Service** (Twilio/AWS SNS)
   - OTP delivery
   - Booking confirmations
   - Trip reminders

3. **Email Service** (SMTP/SendGrid)
   - Account verification
   - Ticket delivery
   - Notifications

4. **GPS Tracking** (Optional)
   - Real-time bus location
   - ETA calculations

5. **WhatsApp API** (Twilio/WhatsApp Business)
   - Ticket delivery
   - Trip updates

---

## Scalability Considerations

### Horizontal Scaling

- **Load Balancing:** Multiple Spring Boot instances behind Nginx
- **Database Sharding:** MongoDB sharded clusters by region
- **CDN:** Static assets served via CDN
- **Caching:** Redis for session management and frequently accessed data

### Performance Optimization

- Database query optimization
- Connection pooling
- Async processing for notifications
- Background jobs for ticket expiry
- Image optimization and lazy loading

---

## Deployment Architecture

### Production Setup

```
                    ┌─────────────┐
                    │   Nginx     │
                    │  (Reverse   │
                    │   Proxy)    │
                    └──────┬──────┘
                           │
        ┌──────────────────┼──────────────────┐
        │                  │                  │
   ┌────▼────┐       ┌────▼────┐       ┌────▼────┐
   │ Spring  │       │ Spring  │       │ Spring  │
   │  Boot   │       │  Boot   │       │  Boot   │
   │  App 1  │       │  App 2  │       │  App 3  │
   └────┬────┘       └────┬────┘       └────┬────┘
        │                  │                  │
        └──────────────────┼──────────────────┘
                           │
                    ┌──────▼──────┐
                    │   MongoDB   │
                    │  Replica    │
                    │    Set      │
                    └─────────────┘
```

---

## Monitoring & Logging

### Recommended Tools

- **Application Monitoring:** Spring Boot Actuator, Prometheus, Grafana
- **Logging:** Logback, ELK Stack (Elasticsearch, Logstash, Kibana)
- **Error Tracking:** Sentry
- **APM:** New Relic / Datadog

---

## Future Enhancements

1. **Microservices Architecture**
   - Split into: Auth Service, Booking Service, Payment Service, Notification Service

2. **Message Queue**
   - RabbitMQ/Kafka for async processing

3. **API Gateway**
   - Spring Cloud Gateway for routing and rate limiting

4. **Service Discovery**
   - Eureka/Consul for service registration

5. **Containerization**
   - Docker containers
   - Kubernetes orchestration

