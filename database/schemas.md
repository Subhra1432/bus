# BusBerry MongoDB Schemas

## Collections Overview

### 1. users (Passengers)
```javascript
{
  _id: ObjectId,
  email: String (unique, required),
  phone: String (unique, required),
  password: String (hashed, required),
  firstName: String (required),
  lastName: String (required),
  dateOfBirth: Date,
  gender: String (MALE/FEMALE/OTHER),
  isEmailVerified: Boolean (default: false),
  isPhoneVerified: Boolean (default: false),
  role: String (PASSENGER, default),
  walletBalance: Number (default: 0),
  cashbackBalance: Number (default: 0),
  loyaltyTier: String (BRONZE/SILVER/GOLD/PLATINUM, default: BRONZE),
  loyaltyPoints: Number (default: 0),
  badges: [String],
  savedPassengers: [{
    name: String,
    age: Number,
    gender: String
  }],
  savedRoutes: [{
    from: String,
    to: String
  }],
  referralCode: String (unique),
  referredBy: String (userId),
  createdAt: Date,
  updatedAt: Date
}
```

### 2. operators (Bus Owners)
```javascript
{
  _id: ObjectId,
  email: String (unique, required),
  phone: String (unique, required),
  password: String (hashed, required),
  companyName: String (required),
  ownerName: String (required),
  gstNumber: String,
  panNumber: String,
  address: {
    street: String,
    city: String,
    state: String,
    pincode: String
  },
  bankDetails: {
    accountNumber: String,
    ifscCode: String,
    bankName: String,
    accountHolderName: String
  },
  isVerified: Boolean (default: false),
  isActive: Boolean (default: false),
  totalEarnings: Number (default: 0),
  pendingPayout: Number (default: 0),
  createdAt: Date,
  updatedAt: Date
}
```

### 3. buses
```javascript
{
  _id: ObjectId,
  operatorId: ObjectId (required),
  busName: String (required),
  vehicleNumber: String (unique, required),
  chassisNumber: String (unique, required),
  registrationNumber: String (unique, required),
  seatsCount: Number (required),
  isAC: Boolean (required),
  amenities: [String], // WiFi, Charging, Entertainment, etc.
  seatingLayout: String (2x2, 2x1, Sleeper, Semi-Sleeper),
  seatMap: {
    layout: String, // JSON string of seat arrangement
    upperDeck: Number,
    lowerDeck: Number
  },
  images: [String], // URLs
  gpsDeviceId: String (optional),
  isActive: Boolean (default: true),
  createdAt: Date,
  updatedAt: Date
}
```

### 4. routes
```javascript
{
  _id: ObjectId,
  busId: ObjectId (required),
  from: String (required),
  to: String (required),
  distance: Number (km, required),
  duration: Number (minutes, required),
  stops: [{
    name: String,
    arrivalTime: String,
    departureTime: String,
    sequence: Number
  }],
  baseFare: Number (required),
  isActive: Boolean (default: true),
  createdAt: Date,
  updatedAt: Date
}
```

### 5. trips (Scheduled Trips)
```javascript
{
  _id: ObjectId,
  busId: ObjectId (required),
  routeId: ObjectId (required),
  operatorId: ObjectId (required),
  departureDate: Date (required),
  departureTime: String (required),
  arrivalDate: Date (required),
  arrivalTime: String (required),
  availableSeats: [Number], // Seat numbers
  bookedSeats: [Number],
  fare: Number (required),
  status: String (SCHEDULED/IN_PROGRESS/COMPLETED/CANCELLED),
  driverId: ObjectId,
  conductorId: ObjectId,
  currentLocation: {
    latitude: Number,
    longitude: Number,
    lastUpdated: Date
  },
  createdAt: Date,
  updatedAt: Date
}
```

### 6. bookings
```javascript
{
  _id: ObjectId,
  bookingId: String (unique, required), // BB-YYYYMMDD-XXXXX
  userId: ObjectId (required),
  tripId: ObjectId (required),
  busId: ObjectId (required),
  operatorId: ObjectId (required),
  passengers: [{
    name: String (required),
    age: Number (required),
    gender: String (required),
    seatNumber: Number (required)
  }],
  boardingPoint: {
    name: String,
    time: String
  },
  droppingPoint: {
    name: String,
    time: String
  },
  totalFare: Number (required),
  discount: Number (default: 0),
  couponCode: String,
  finalAmount: Number (required),
  paymentStatus: String (PENDING/SUCCESS/FAILED/REFUNDED),
  paymentMethod: String (UPI/CARD/NETBANKING/WALLET),
  transactionId: String,
  bookingStatus: String (CONFIRMED/CANCELLED/COMPLETED),
  cancellationReason: String,
  cancelledAt: Date,
  refundAmount: Number,
  refundStatus: String (PENDING/COMPLETED),
  ticketPdfUrl: String,
  qrCode: String,
  whatsappSent: Boolean (default: false),
  createdAt: Date,
  updatedAt: Date
}
```

### 7. coupons
```javascript
{
  _id: ObjectId,
  code: String (unique, required, uppercase),
  title: String (required),
  description: String,
  discountType: String (PERCENTAGE/FIXED),
  discountValue: Number (required),
  minAmount: Number,
  maxDiscount: Number,
  validFrom: Date (required),
  validTo: Date (required),
  usageLimit: Number,
  usedCount: Number (default: 0),
  applicableRoutes: [String], // City pairs
  applicableUsers: [ObjectId], // Specific users
  isActive: Boolean (default: true),
  createdAt: Date,
  updatedAt: Date
}
```

### 8. transactions
```javascript
{
  _id: ObjectId,
  transactionId: String (unique, required),
  userId: ObjectId,
  bookingId: ObjectId,
  type: String (BOOKING/REFUND/WALLET_TOPUP/CASHBACK),
  amount: Number (required),
  status: String (PENDING/SUCCESS/FAILED),
  paymentMethod: String,
  paymentGateway: String,
  gatewayTransactionId: String,
  description: String,
  createdAt: Date,
  updatedAt: Date
}
```

### 9. payouts (Operator Payouts)
```javascript
{
  _id: ObjectId,
  operatorId: ObjectId (required),
  amount: Number (required),
  status: String (PENDING/COMPLETED/FAILED),
  transactionId: String,
  bookingIds: [ObjectId],
  processedAt: Date,
  createdAt: Date,
  updatedAt: Date
}
```

### 10. drivers
```javascript
{
  _id: ObjectId,
  operatorId: ObjectId (required),
  name: String (required),
  licenseNumber: String (unique, required),
  phone: String (required),
  email: String,
  address: String,
  isActive: Boolean (default: true),
  createdAt: Date,
  updatedAt: Date
}
```

### 11. maintenance
```javascript
{
  _id: ObjectId,
  busId: ObjectId (required),
  operatorId: ObjectId (required),
  maintenanceType: String (ROUTINE/REPAIR/INSPECTION),
  description: String,
  cost: Number,
  serviceDate: Date (required),
  nextServiceDate: Date,
  serviceProvider: String,
  documents: [String], // URLs
  createdAt: Date,
  updatedAt: Date
}
```

### 12. notifications
```javascript
{
  _id: ObjectId,
  userId: ObjectId,
  operatorId: ObjectId,
  type: String (BOOKING/CANCELLATION/PAYMENT/REMINDER),
  title: String (required),
  message: String (required),
  isRead: Boolean (default: false),
  metadata: Object,
  createdAt: Date
}
```

### 13. reviews
```javascript
{
  _id: ObjectId,
  bookingId: ObjectId (required),
  userId: ObjectId (required),
  busId: ObjectId (required),
  operatorId: ObjectId (required),
  rating: Number (1-5, required),
  comment: String,
  categories: {
    cleanliness: Number,
    comfort: Number,
    punctuality: Number,
    staff: Number
  },
  isVerified: Boolean (default: false),
  createdAt: Date,
  updatedAt: Date
}
```

### 14. admin_logs
```javascript
{
  _id: ObjectId,
  adminId: ObjectId (required),
  action: String (required),
  entityType: String,
  entityId: ObjectId,
  details: Object,
  ipAddress: String,
  userAgent: String,
  createdAt: Date
}
```

### 15. stats (Analytics)
```javascript
{
  _id: ObjectId,
  date: Date (required),
  totalBookings: Number (default: 0),
  totalRevenue: Number (default: 0),
  totalRefunds: Number (default: 0),
  activeBuses: Number (default: 0),
  activeOperators: Number (default: 0),
  routeStats: [{
    route: String, // "Mumbai-Pune"
    bookings: Number,
    revenue: Number
  }],
  hourlyBookings: [Number], // 24-hour array
  createdAt: Date,
  updatedAt: Date
}
```

## Indexes

### users
- email: unique
- phone: unique
- referralCode: unique

### operators
- email: unique
- phone: unique
- gstNumber: unique

### buses
- vehicleNumber: unique
- chassisNumber: unique
- registrationNumber: unique

### bookings
- bookingId: unique
- userId: index
- tripId: index
- createdAt: index

### trips
- busId: index
- routeId: index
- departureDate: index

### routes
- busId: index
- from: index
- to: index

