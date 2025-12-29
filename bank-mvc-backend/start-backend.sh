#!/bin/bash

echo "🏦 Starting Banking Backend Server"
echo "=================================="
echo ""
echo "📍 Backend will run on: http://localhost:4444"
echo "🗄️  Database: MySQL on localhost:3306"
echo "🔗 API Base URL: http://localhost:4444/api"
echo ""
echo "🔧 Available Endpoints:"
echo "   POST /api/auth/register - User Registration"
echo "   POST /api/auth/login    - User Login"
echo "   GET  /api/users/profile - Get User Profile"
echo "   GET  /api/accounts      - Get User Accounts"
echo "   POST /api/accounts      - Create Account"
echo "   POST /api/transactions/deposit/{id}  - Deposit Money"
echo "   POST /api/transactions/withdraw/{id} - Withdraw Money"
echo "   POST /api/transactions/transfer/{id} - Transfer Money"
echo "   GET  /api/transactions/account/{id}  - Get Transactions"
echo ""

# Start the Spring Boot application
mvn spring-boot:run