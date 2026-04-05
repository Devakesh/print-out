-- Create database
CREATE DATABASE IF NOT EXISTS printout_app;
USE printout_app;

-- Create table to store user input with timestamp
CREATE TABLE IF NOT EXISTS user_data (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data TEXT NOT NULL,
    created_at DATETIME NOT NULL
);
