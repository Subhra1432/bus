# BusBerry Platform - Setup Guide

## Prerequisites

- **Java 17+** (JDK)
- **Maven 3.6+**
- **MongoDB 6.0+**
- **Node.js 16+** (optional, for frontend tooling)
- **Git**

---

## Step 1: Clone/Download Project

```bash
cd BusBerry
```

---

## Step 2: MongoDB Setup

### Install MongoDB

**Windows:**
1. Download MongoDB Community Server from [mongodb.com](https://www.mongodb.com/try/download/community)
2. Install with default settings
3. MongoDB will run as a Windows service automatically

**macOS:**
```bash
brew tap mongodb/brew
brew install mongodb-community
brew services start mongodb-community
```

**Linux:**
```bash
sudo apt-get install -y mongodb
sudo systemctl start mongodb
sudo systemctl enable mongodb
```

### Verify MongoDB is Running

```bash
mongosh
# or
mongo
```

You should see the MongoDB shell prompt.

### Create Database (Optional)

MongoDB will create the database automatically when first used. However, you can create it manually:

```bash
mongosh
use busberry
db.createCollection("users")
exit
```

---

## Step 3: Backend Setup

### Navigate to Backend Directory

```bash
cd backend
```

### Configure Application Properties

Edit `src/main/resources/application.properties`:

```properties
# Update MongoDB connection if needed
spring.data.mongodb.uri=mongodb://localhost:27017/busberry

# Set your email credentials (for email notifications)
spring.mail.username=your-email@gmail.com
spring.mail.password=your-app-password

# Set SMS API credentials (optional)
sms.api.key=your-sms-api-key
sms.api.secret=your-sms-api-secret

# Set Payment Gateway credentials (optional)
payment.api.key=your-payment-api-key
payment.api.secret=your-payment-api-secret
```

### Build and Run Backend

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The backend will start on `http://localhost:8080`

### Verify Backend is Running

Open browser and visit: `http://localhost:8080/api/public/health` (if health endpoint exists)

Or check logs for: `Started BusBerryApplication`

---

## Step 4: Frontend Setup

### Navigate to Frontend Directory

```bash
cd frontend
```

### Option 1: Simple HTTP Server (Recommended for Development)

**Python 3:**
```bash
python -m http.server 8000
```

**Python 2:**
```bash
python -m SimpleHTTPServer 8000
```

**Node.js (http-server):**
```bash
npx http-server -p 8000
```

**PHP:**
```bash
php -S localhost:8000
```

### Option 2: Live Server (VS Code Extension)

1. Install "Live Server" extension in VS Code
2. Right-click on `index.html`
3. Select "Open with Live Server"

### Access Frontend

Open browser and visit: `http://localhost:8000`

---

## Step 5: Create Admin User

### Option 1: Via MongoDB Shell

```bash
mongosh busberry
```

```javascript
db.users.insertOne({
  email: "admin@busberry.in",
  phone: "9999999999",
  password: "$2a$10$YourHashedPasswordHere", // Use bcrypt to hash "Admin@BusBerry2024!"
  firstName: "Admin",
  lastName: "User",
  role: "ADMIN",
  isEmailVerified: true,
  isPhoneVerified: true,
  createdAt: new Date(),
  updatedAt: new Date()
})
```

### Option 2: Via Registration API

Use the registration endpoint and manually update the role in MongoDB:

```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "admin@busberry.in",
    "phone": "9999999999",
    "password": "Admin@BusBerry2024!",
    "firstName": "Admin",
    "lastName": "User"
  }'
```

Then update role in MongoDB:
```javascript
db.users.updateOne(
  { email: "admin@busberry.in" },
  { $set: { role: "ADMIN" } }
)
```

---

## Step 6: Verify Installation

### Test Backend API

```bash
# Test registration
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "phone": "9876543210",
    "password": "Test123!",
    "firstName": "Test",
    "lastName": "User"
  }'
```

### Test Frontend

1. Open `http://localhost:8000`
2. Try searching for buses
3. Register a new account
4. Login

---

## Step 7: Environment Variables (Production)

For production deployment, use environment variables instead of hardcoding in `application.properties`:

```bash
export MONGODB_URI=mongodb://your-mongodb-host:27017/busberry
export JWT_SECRET=your-super-secret-jwt-key
export MAIL_USERNAME=your-email@gmail.com
export MAIL_PASSWORD=your-app-password
```

---

## Troubleshooting

### MongoDB Connection Error

**Error:** `Cannot connect to MongoDB`

**Solution:**
1. Verify MongoDB is running: `mongosh` or `mongo`
2. Check connection string in `application.properties`
3. Ensure MongoDB is accessible on port 27017

### Port Already in Use

**Error:** `Port 8080 is already in use`

**Solution:**
1. Change port in `application.properties`: `server.port=8081`
2. Or kill the process using port 8080:
   ```bash
   # Windows
   netstat -ano | findstr :8080
   taskkill /PID <PID> /F
   
   # Linux/macOS
   lsof -ti:8080 | xargs kill
   ```

### CORS Error

**Error:** `CORS policy blocked`

**Solution:**
1. Update `cors.allowed-origins` in `application.properties`
2. Add your frontend URL to the allowed origins list

### JWT Token Error

**Error:** `JWT signature does not match`

**Solution:**
1. Ensure `jwt.secret` in `application.properties` is set
2. Use a strong, random secret key (at least 256 bits)

---

## Development Workflow

### Backend Development

```bash
cd backend
mvn spring-boot:run
```

### Frontend Development

```bash
cd frontend
# Use any HTTP server (see Step 4)
python -m http.server 8000
```

### Database Management

Use MongoDB Compass (GUI) or mongosh (CLI) to manage data.

---

## Next Steps

1. **Configure Email Service:** Set up SMTP credentials for email notifications
2. **Configure SMS Service:** Set up Twilio or similar for OTP delivery
3. **Configure Payment Gateway:** Integrate Razorpay/PayU for payments
4. **Set Up SSL:** Configure HTTPS for production
5. **Deploy:** Deploy to cloud (AWS, Azure, GCP)

---

## Support

For issues or questions:
- Check the documentation in `/docs` folder
- Review API documentation: `/docs/API_DOCUMENTATION.md`
- Review architecture: `/docs/ARCHITECTURE.md`

---

## License

Proprietary - BusBerry Platform

