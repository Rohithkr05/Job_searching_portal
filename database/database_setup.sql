-- ============================================
-- JOB SEARCHING PORTAL
-- DATABASE SETUP
-- ============================================

CREATE DATABASE IF NOT EXISTS job_searching_portal;

USE job_searching_portal;


-- ============================================
-- USERS TABLE
-- ============================================

CREATE TABLE IF NOT EXISTS users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);


-- ============================================
-- JOBS TABLE
-- ============================================

CREATE TABLE IF NOT EXISTS jobs (
    job_id INT AUTO_INCREMENT PRIMARY KEY,
    company_id INT NOT NULL,
    designation VARCHAR(100) NOT NULL,
    description TEXT,
    location VARCHAR(100),
    salary DOUBLE,
    skills TEXT,

    FOREIGN KEY (company_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);


-- ============================================
-- APPLICATIONS TABLE
-- ============================================

CREATE TABLE IF NOT EXISTS applications (
    application_id INT AUTO_INCREMENT PRIMARY KEY,
    job_id INT NOT NULL,
    applicant_id INT NOT NULL,
    status VARCHAR(30) DEFAULT 'Applied',

    FOREIGN KEY (job_id)
        REFERENCES jobs(job_id)
        ON DELETE CASCADE,

    FOREIGN KEY (applicant_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);


-- ============================================
-- RESUME TABLE
-- ============================================

CREATE TABLE IF NOT EXISTS resume (
    resume_id INT AUTO_INCREMENT PRIMARY KEY,
    applicant_id INT NOT NULL,
    resume_text TEXT NOT NULL,

    FOREIGN KEY (applicant_id)
        REFERENCES users(user_id)
        ON DELETE CASCADE
);


-- ============================================
-- SAMPLE ADMIN
-- ============================================

INSERT INTO users
(name, email, password, role)
VALUES
('Admin', 'admin@gmail.com', 'admin123', 'ADMIN');


-- ============================================
-- SAMPLE COMPANY
-- ============================================

INSERT INTO users
(name, email, password, role)
VALUES
('campany', 'company@gmail.com', '123', 'COMPANY');


-- ============================================
-- SAMPLE APPLICANT
-- ============================================

INSERT INTO users
(name, email, password, role)
VALUES
('vinod', 'vinod@gmail.com', '1122', 'APPLICANT');
