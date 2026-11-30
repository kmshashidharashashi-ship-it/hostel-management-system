-- ====================================================================
-- HOSTEL MANAGEMENT SYSTEM - DATABASE CREATION & SAMPLE DATA SCRIPT
-- Database: hostel_management
-- Table: HostelStudents
-- Compatible with: MySQL 8.x
-- ====================================================================

-- 1. Create the Database if it does not already exist
CREATE DATABASE IF NOT EXISTS hostel_management
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

-- 2. Select the Database for subsequent commands
USE hostel_management;

-- 3. Drop existing table if needed (to ensure clean setup during reinstall)
DROP TABLE IF EXISTS HostelStudents;

-- 4. Create the HostelStudents Table
CREATE TABLE HostelStudents (
    StudentID INT NOT NULL AUTO_INCREMENT,
    StudentName VARCHAR(100) NOT NULL,
    RoomNumber VARCHAR(10) NOT NULL,
    AdmissionDate DATE NOT NULL,
    TotalFees DECIMAL(10, 2) NOT NULL,
    FeesPaid DECIMAL(10, 2) NOT NULL,
    PendingFees DECIMAL(10, 2) NOT NULL,
    PRIMARY KEY (StudentID),
    CONSTRAINT chk_total_fees CHECK (TotalFees >= 0),
    CONSTRAINT chk_fees_paid CHECK (FeesPaid >= 0 AND FeesPaid <= TotalFees),
    CONSTRAINT chk_pending_fees CHECK (PendingFees = TotalFees - FeesPaid)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- 5. Create helpful indices for fast querying and reports
CREATE INDEX idx_room_number ON HostelStudents (RoomNumber);
CREATE INDEX idx_admission_date ON HostelStudents (AdmissionDate);
CREATE INDEX idx_pending_fees ON HostelStudents (PendingFees);

-- ====================================================================
-- 6. Insert Sample Data (12 realistic hostel student records)
-- Demonstrating:
--  - Fully paid students (PendingFees = 0.00)
--  - Partially paid students (PendingFees > 0.00)
--  - Unpaid students (FeesPaid = 0.00, PendingFees = TotalFees)
--  - Multiple students sharing rooms (e.g., Room A101, Room B202, Room 101)
--  - Varied admission dates spanning the academic cycle
-- ====================================================================

INSERT INTO HostelStudents (StudentName, RoomNumber, AdmissionDate, TotalFees, FeesPaid, PendingFees) VALUES
-- Room A101 (2 roommates: 1 partially paid, 1 fully paid)
('Rahul Kumar', 'A101', '2026-06-15', 50000.00, 30000.00, 20000.00),
('Ananya Sharma', 'A101', '2026-06-16', 50000.00, 50000.00, 0.00),

-- Room B202 (2 roommates: 1 unpaid, 1 partially paid)
('Vikramaditya Rao', 'B202', '2026-07-01', 65000.00, 0.00, 65000.00),
('Pooja Hegde', 'B202', '2026-07-03', 65000.00, 45000.00, 20000.00),

-- Room G01 (Ground floor: 1 fully paid)
('Mohammed Zeeshan', 'G01', '2026-06-20', 45000.00, 45000.00, 0.00),

-- Room 101 (Numeric room: 2 roommates: 1 partially paid, 1 fully paid)
('Sneha Patel', '101', '2026-08-10', 55000.00, 25000.00, 30000.00),
('Aditya Verma', '101', '2026-08-12', 55000.00, 55000.00, 0.00),

-- Room C303 (1 partially paid)
('Kavya Natarajan', 'C303', '2026-06-25', 60000.00, 35000.00, 25000.00),

-- Room D404 (1 fully paid)
('Rohan Deshmukh', 'D404', '2026-07-15', 50000.00, 50000.00, 0.00),

-- Room E505 (1 unpaid)
('Meera Nambiar', 'E505', '2026-08-01', 70000.00, 0.00, 70000.00),

-- Room G02 (Ground floor: 1 partially paid)
('Siddharth Joshi', 'G02', '2026-09-05', 48000.00, 24000.00, 24000.00),

-- Room B203 (1 fully paid)
('Tanvi Kulkarni', 'B203', '2026-09-10', 52000.00, 52000.00, 0.00);

-- ====================================================================
-- Verification queries (can be executed to verify database state)
-- ====================================================================
-- SELECT * FROM HostelStudents;
-- SELECT COUNT(*) AS TotalStudents, SUM(TotalFees) AS TotalRevenue, SUM(FeesPaid) AS Collected, SUM(PendingFees) AS Outstanding FROM HostelStudents;
