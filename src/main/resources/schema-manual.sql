-- ============================================
-- Personal Finance Manager - Database Setup
-- Run this in MySQL Workbench or the mysql CLI
-- ============================================

CREATE DATABASE IF NOT EXISTS finance_manager;
USE finance_manager;

-- Users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    email VARCHAR(100) NOT NULL,
    password_hash VARCHAR(255) NOT NULL
);

-- Categories table (shared by income and expense entries)
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    type ENUM('INCOME', 'EXPENSE') NOT NULL
);

-- Income table
CREATE TABLE IF NOT EXISTS incomes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    amount DECIMAL(12,2) NOT NULL,
    description VARCHAR(255),
    date DATE NOT NULL,
    user_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- Expenses table
CREATE TABLE IF NOT EXISTS expenses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    amount DECIMAL(12,2) NOT NULL,
    description VARCHAR(255),
    date DATE NOT NULL,
    user_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- Budgets table (monthly cap per user per category)
CREATE TABLE IF NOT EXISTS budgets (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    monthly_limit DECIMAL(12,2) NOT NULL,
    user_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- Seed default categories
INSERT INTO categories (name, type) VALUES
  ('Salary', 'INCOME'),
  ('Freelance', 'INCOME'),
  ('Other Income', 'INCOME'),
  ('Groceries', 'EXPENSE'),
  ('Rent', 'EXPENSE'),
  ('Utilities', 'EXPENSE'),
  ('Entertainment', 'EXPENSE'),
  ('Transport', 'EXPENSE'),
  ('Healthcare', 'EXPENSE'),
  ('Miscellaneous', 'EXPENSE');
