# Bank MVC Backend

Traditional MVC architecture for Banking Application with modular structure and JWT security.

## Architecture Overview

```
┌─────────────────┐    ┌─────────────────┐
│   Angular UI    │────│  Spring Boot    │
│  (Port: 4200)   │    │  MVC Backend    │
└─────────────────┘    │  (Port: 8080)   │
                       └─────────────────┘
                               │
                    ┌──────────┼──────────┐
                    │          │          │
            ┌───────▼──┐ ┌─────▼─────┐ ┌──▼──────┐
            │Auth Mod  │ │Account Mod│ │Trans Mod│
            └──────────┘ └───────────┘ └─────────┘
                    │          │          │
            ┌───────▼──┐ ┌─────▼─────┐ ┌──▼──────┐
            │User Mod  │ │Dashboard  │ │ Config  │
            └──────────┘ └───────────┘ └─────────┘
                               │
                        ┌──────▼──────┐
                        │   MySQL     │
                        │  Database   │
                        └─────────────┘
```

## Project Structure

```
src/main/java/com/bank/
├── auth/                    # Authentication Module
│   ├── controller/          # Login/Register endpoints
│   ├── service/            # Auth business logic
│   └── dto/                # Auth data transfer objects
├── user/                   # User Management Module
│   ├── controller/         # User profile endpoints
│   ├── service/           # User business logic
│   ├── entity/            # User JPA entity
│   ├── repository/        # User data access
│   └── dto/               # User DTOs
├── account/               # Account Management Module
│   ├── controller/        # Account CRUD endpoints
│   ├── service/          # Account business logic
│   ├── entity/           # Account JPA entity
│   ├── repository/       # Account data access
│   └── dto/              # Account DTOs
├── transaction/          # Transaction Processing Module
│   ├── controller/       # Deposit/Withdraw/Transfer endpoints
│   ├── service/         # Transaction business logic
│   ├── entity/          # Transaction JPA entity
│   ├── repository/      # Transaction data access
│   └── dto/             # Transaction DTOs
├── dashboard/           # Dashboard Analytics Module
│   ├── controller/      # Dashboard data endpoints
│   ├── service/        # Dashboard aggregation logic
│   └── dto/            # Dashboard response DTOs
├── config/             # Configuration Module
│   ├── JwtUtil.java           # JWT token utilities
│   ├── SecurityConfig.java    # Spring Security config
│   ├── JwtAuthenticationEntryPoint.java
│   └── JwtRequestFilter.java  # JWT authentication filter
└── BankMvcApplication.java    # Main Spring Boot class
```

## Features by Module

### 🔐 Auth Module
- User registration with validation
- JWT-based login system
- Password encryption with BCrypt
- Token generation and validation

### 👤 User Module
- User profile management
- User data CRUD operations
- Profile update functionality
- User authentication integration

### 🏦 Account Module
- Account creation (Savings/Checking)
- Account balance management
- Account status tracking
- User-account relationship management

### 💰 Transaction Module
- **Deposit operations** with balance updates
- **Withdrawal operations** with insufficient funds check
- **Transfer operations** between accounts
- Transaction history tracking
- Atomic transaction processing

### 📊 Dashboard Module
- Aggregated account summaries
- Total balance calculations
- Recent transaction counts
- User financial overview

### ⚙️ Config Module
- JWT security configuration
- CORS setup for Angular integration
- Authentication filters and entry points
- Password encoding configuration

## Database Schema

Single MySQL database with related tables:
- `users` - User information
- `accounts` - Bank accounts linked to users
- `transactions` - All banking transactions

## API Endpoints

### Authentication (No JWT required)
- `POST /api/auth/login` - User login
- `POST /api/auth/register` - User registration

### User Management (JWT required)
- `GET /api/users/profile` - Get user profile
- `PUT /api/users/profile` - Update user profile

### Account Management (JWT required)
- `GET /api/accounts` - Get user accounts
- `POST /api/accounts` - Create new account
- `GET /api/accounts/{id}` - Get account details
- `DELETE /api/accounts/{id}` - Deactivate account

### Transactions (JWT required)
- `POST /api/transactions/deposit/{accountId}` - Deposit money
- `POST /api/transactions/withdraw/{accountId}` - Withdraw money
- `POST /api/transactions/transfer/{fromAccountId}` - Transfer money
- `GET /api/transactions/account/{accountId}` - Transaction history

### Dashboard (JWT required)
- `GET /api/dashboard` - Get dashboard data

## Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8.0+

### Database Setup
```sql
CREATE DATABASE bank_mvc_db;
```

### Configuration
Update `application.properties` with your database credentials:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Running the Application
```bash
mvn clean install
mvn spring-boot:run
```

The application will be available at `http://localhost:8080`

## Security Features

- **JWT Authentication**: Stateless token-based security
- **Password Encryption**: BCrypt hashing
- **CORS Configuration**: Angular frontend integration
- **Request Filtering**: JWT validation on protected endpoints
- **Role-based Access**: User-specific data access

## Frontend Integration

Configure Angular services to use:
- Base URL: `http://localhost:8080/api`
- Authorization header: `Bearer <jwt-token>`

## Advantages of MVC Architecture

✅ **Simpler Deployment**: Single JAR file
✅ **Easier Development**: All modules in one project
✅ **Better Performance**: No network overhead between modules
✅ **Simplified Testing**: Integrated testing environment
✅ **Faster Development**: Direct method calls between modules
✅ **Single Database**: Simplified data consistency

## Development Notes

- Modular structure for maintainability
- Service layer separation for business logic
- Repository pattern for data access
- DTO pattern for API contracts
- Transaction management for data consistency