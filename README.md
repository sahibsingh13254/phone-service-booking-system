# Phone Service Booking System - Backend

A comprehensive Spring Boot backend for managing phone service bookings, designed to work seamlessly with the React frontend.

## 🚀 Features

### Core Functionality
- **User Management**: Customer and technician registration, authentication, and profile management
- **Service Catalog**: Comprehensive phone repair services with pricing and categorization
- **Booking System**: Complete booking lifecycle from creation to completion
- **Device Management**: Support for various phone brands and models
- **Status Tracking**: Real-time booking status updates and notifications

### Technical Features
- **RESTful API**: Clean, well-documented REST endpoints
- **Data Validation**: Comprehensive input validation and error handling
- **Database Management**: Liquibase for database versioning and migrations
- **Security**: Spring Security with CORS configuration for frontend integration
- **Performance**: Optimized database queries with proper indexing

## 🛠️ Technology Stack

- **Java 21**: Latest LTS version for optimal performance
- **Spring Boot 3.5.5**: Modern Spring framework with auto-configuration
- **Spring Data JPA**: Data access layer with repository pattern
- **Spring Security**: Authentication and authorization
- **PostgreSQL**: Robust relational database
- **Liquibase**: Database schema versioning and migration
- **ModelMapper**: Object mapping between entities and DTOs
- **Lombok**: Reduces boilerplate code
- **Maven**: Dependency management and build tool

## 📋 Prerequisites

- Java 21 or higher
- Maven 3.6+
- PostgreSQL 12+
- Git

## 🚀 Quick Start

### 1. Clone the Repository
```bash
git clone <repository-url>
cd Phone-Service-Booking-System
```

### 2. Database Setup
1. Create a PostgreSQL database:
```sql
CREATE DATABASE phoneservice;
```

2. Update `application.properties` with your database credentials:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/phoneservice
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

### Base URL
```
http://localhost:8080/api/v1
```

### Endpoints

#### Users
- `POST /users` - Create a new user
- `GET /users/{id}` - Get user by ID
- `GET /users/email/{email}` - Get user by email
- `GET /users/phone/{phone}` - Get user by phone
- `GET /users` - Get all users
- `GET /users/paginated` - Get paginated users
- `GET /users/role/{role}` - Get users by role
- `GET /users/search?searchTerm={term}` - Search users
- `PUT /users/{id}` - Update user
- `DELETE /users/{id}` - Delete user

#### Services
- `POST /services` - Create a new service
- `GET /services/{id}` - Get service by ID
- `GET /services` - Get all services
- `GET /services/active` - Get active services only
- `GET /services/category/{category}` - Get services by category
- `GET /services/device-type/{deviceType}` - Get services by device type
- `GET /services/price-range?minPrice={min}&maxPrice={max}` - Get services by price range
- `GET /services/search?searchTerm={term}` - Search services
- `GET /services/categories` - Get all service categories
- `GET /services/device-types` - Get all device types
- `PUT /services/{id}` - Update service
- `DELETE /services/{id}` - Delete service
- `POST /services/{id}/activate` - Activate service
- `POST /services/{id}/deactivate` - Deactivate service

#### Bookings
- `POST /bookings` - Create a new booking
- `GET /bookings/{id}` - Get booking by ID
- `GET /bookings/customer/email/{email}` - Get bookings by customer email
- `GET /bookings/customer/phone/{phone}` - Get bookings by customer phone
- `GET /bookings/customer/{customerId}` - Get bookings by customer ID
- `GET /bookings/status/{status}` - Get bookings by status
- `GET /bookings/date-range?startDate={start}&endDate={end}` - Get bookings by date range
- `PUT /bookings/{id}/status?status={status}` - Update booking status
- `PUT /bookings/{id}/assign-technician?technicianId={id}` - Assign technician
- `PUT /bookings/{id}/reschedule?newDate={date}` - Reschedule booking
- `POST /bookings/{id}/cancel` - Cancel booking
- `GET /bookings/search?searchTerm={term}` - Search bookings

## 🗄️ Database Schema

### Users Table
- `id` - Primary key
- `name` - User's full name
- `email` - Unique email address
- `phone` - Phone number
- `role` - User role (CUSTOMER, TECHNICIAN, ADMIN)
- `password` - Encrypted password
- `address` - User's address
- `created_at` - Account creation timestamp
- `updated_at` - Last update timestamp

### Services Table
- `id` - Primary key
- `name` - Service name
- `description` - Service description
- `price` - Service price
- `category` - Service category
- `device_type` - Supported device type
- `estimated_duration` - Estimated repair time in minutes
- `is_active` - Service availability flag
- `created_at` - Service creation timestamp
- `updated_at` - Last update timestamp

### Bookings Table
- `id` - Primary key
- `customer_id` - Reference to customer user
- `technician_id` - Reference to technician user (optional)
- `service_id` - Reference to service
- `status` - Booking status
- `booking_date` - When booking was created
- `scheduled_date` - Scheduled appointment date
- `estimated_completion_date` - Estimated completion date
- `actual_completion_date` - Actual completion date
- `issue_description` - Description of the problem
- `device_model` - Phone model
- `device_brand` - Phone brand
- `total_amount` - Total service cost
- `advance_amount` - Advance payment amount
- `notes` - Additional notes
- `created_at` - Booking creation timestamp
- `updated_at` - Last update timestamp

### Devices Table
- `id` - Primary key
- `brand` - Device brand
- `model` - Device model
- `color` - Device color
- `storage` - Storage capacity
- `ram` - RAM capacity
- `description` - Device description
- `is_active` - Device availability flag
- `created_at` - Device creation timestamp
- `updated_at` - Last update timestamp

## 🔧 Configuration

### Application Properties
Key configuration options in `application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/phoneservice
spring.datasource.username=postgres
spring.datasource.password=postgres

# JPA Configuration
spring.jpa.hibernate.ddl-auto=none
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# Liquibase Configuration
spring.liquibase.change-log=classpath:db/changelog/db.changelog-master.xml
spring.liquibase.enabled=true

# Logging Configuration
logging.level.org.springframework=INFO
logging.level.org.hibernate.SQL=DEBUG
```

### CORS Configuration
The application is configured to allow cross-origin requests from the frontend:
- All origins allowed (`*`)
- All HTTP methods supported
- All headers allowed
- Credentials supported

## 🧪 Testing

### Run Tests
```bash
mvn test
```

### Test Coverage
The project includes comprehensive test coverage for:
- Service layer business logic
- Repository layer data access
- Controller layer API endpoints
- Entity validation and mapping

## 📦 Build and Deployment

### Build JAR
```bash
mvn clean package
```

### Run JAR
```bash
java -jar target/Phone-Service-Booking-System-0.0.1-SNAPSHOT.jar
```

### Docker (Optional)
```bash
docker build -t phone-service-backend .
docker run -p 8080:8080 phone-service-backend
```

## 🔒 Security

### Current Implementation
- Basic Spring Security configuration
- CORS enabled for frontend integration
- CSRF disabled for API usage
- All API endpoints publicly accessible (for development)

### Production Considerations
- Implement JWT authentication
- Add role-based access control
- Enable CSRF protection
- Implement rate limiting
- Add API key authentication for external services

## 📈 Performance Optimization

### Database Optimization
- Proper indexing on frequently queried columns
- Optimized queries with pagination support
- Connection pooling configuration
- Query result caching

### Application Optimization
- Lazy loading for entity relationships
- Efficient DTO mapping
- Pagination for large result sets
- Async processing for long-running operations

## 🚨 Error Handling

### Global Exception Handler
- `NotFoundException` - Resource not found (404)
- `ValidationException` - Invalid input data (400)
- `GlobalExceptionHandler` - Centralized error handling

### API Response Format
```json
{
  "success": true,
  "message": "Operation completed successfully",
  "data": {...},
  "timestamp": "2024-01-01T12:00:00",
  "errorCode": null
}
```

## 🔄 Database Migrations

### Liquibase Changelogs
- `001-create-users-table.xml` - Initial users table
- `002-create-bookings-table.xml` - Initial bookings table
- `003-create-services-table.xml` - Initial services table
- `004-create-booking-status-log.xml` - Status logging table
- `005-seed-services.xml` - Initial service data
- `006-update-entities-schema.xml` - Enhanced schema updates
- `007-seed-enhanced-services.xml` - Comprehensive service data

### Running Migrations
Migrations run automatically on application startup. To manually run:
```bash
mvn liquibase:update
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Contact the development team
- Check the API documentation

## 🔮 Future Enhancements

- **Real-time Notifications**: WebSocket support for live updates
- **Payment Integration**: Stripe/PayPal payment processing
- **SMS Notifications**: Twilio integration for SMS alerts
- **File Upload**: Support for device photos and documents
- **Analytics Dashboard**: Booking statistics and reports
- **Multi-language Support**: Internationalization (i18n)
- **Mobile App**: React Native mobile application
- **AI Chatbot**: Customer support automation
