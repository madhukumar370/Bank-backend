-- Test user for login
INSERT INTO users (username, first_name, last_name, email, password, phone, is_active, created_at, updated_at) 
VALUES ('testuser', 'Test', 'User', 'test@example.com', '$2a$12$LQv3c1yqBWVHxkd0LHAkCOYz6TtxMQJqhN8/LewfBPdkKms.LhDvO', '1234567890', true, NOW(), NOW());

-- Password is 'password123' encoded with BCrypt