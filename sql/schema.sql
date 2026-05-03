-- ============================================================
--  Coursera Demo Project — Database Schema
--  Run this file first in MySQL before running the Java code
-- ============================================================

-- Step 1: Create the database
CREATE DATABASE IF NOT EXISTS coursera_db;
USE coursera_db;

-- Step 2: Create the users table (Module 1 — User Registration)
CREATE TABLE IF NOT EXISTS users (
    user_id        INT PRIMARY KEY AUTO_INCREMENT,
    full_name      VARCHAR(100) NOT NULL,
    email          VARCHAR(100) NOT NULL UNIQUE,
    password       VARCHAR(100) NOT NULL,
    phone_number   VARCHAR(15),
    created_date   DATE
);

-- Step 3: Create the courses table (Module 2 — Course Enrollment)
CREATE TABLE IF NOT EXISTS courses (
    course_id        INT PRIMARY KEY AUTO_INCREMENT,
    course_name      VARCHAR(100) NOT NULL,
    instructor_name  VARCHAR(100),
    duration_hours   INT
);

-- Step 4: Create the enrollments table — links users and courses
CREATE TABLE IF NOT EXISTS enrollments (
    enrollment_id  INT PRIMARY KEY AUTO_INCREMENT,
    user_id        INT NOT NULL,
    course_id      INT NOT NULL,
    status         VARCHAR(20) DEFAULT 'enrolled',
    enrolled_date  DATE,
    FOREIGN KEY (user_id)   REFERENCES users(user_id),
    FOREIGN KEY (course_id) REFERENCES courses(course_id)
);

-- Step 5: Create the certificates table (Module 3 — Certificate Generation)
CREATE TABLE IF NOT EXISTS certificates (
    certificate_id  INT PRIMARY KEY AUTO_INCREMENT,
    enrollment_id   INT NOT NULL,
    issued_date     DATE,
    FOREIGN KEY (enrollment_id) REFERENCES enrollments(enrollment_id)
);