-- Retail E-Commerce Database Schema
-- ==========================================================

CREATE DATABASE IF NOT EXISTS retail_db;
USE retail_db;

-- Products table
CREATE TABLE IF NOT EXISTS products (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT,
    price DECIMAL(10, 2) NOT NULL,
    quantity INTEGER NOT NULL DEFAULT 0,
    image_url VARCHAR(500),
    created_at DATETIME NOT NULL,
    updated_at DATETIME
);

-- Ratings table
CREATE TABLE IF NOT EXISTS ratings (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    product_id BIGINT NOT NULL,
    rating INTEGER NOT NULL,
    user_name VARCHAR(100),
    created_at DATETIME NOT NULL,
    FOREIGN KEY (product_id) REFERENCES products(id) ON DELETE CASCADE
);

-- Indexes for performance
CREATE INDEX idx_products_title ON products(title);
CREATE INDEX idx_products_price ON products(price);