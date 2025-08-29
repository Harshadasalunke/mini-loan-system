CREATE DATABASE IF NOT EXISTS mini_loan;
USE mini_loan;

CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(100)
);

CREATE TABLE IF NOT EXISTS loans (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT,
    principal DOUBLE,
    interest_rate DOUBLE,
    tenure_months INT,
    interest_amount DOUBLE,
    total_amount DOUBLE,
    emi_amount DOUBLE,
    remaining_amount DOUBLE,
    FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE IF NOT EXISTS payments (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    loan_id BIGINT,
    payment_date DATE,
    amount DOUBLE,
    FOREIGN KEY (loan_id) REFERENCES loans(id)
);
