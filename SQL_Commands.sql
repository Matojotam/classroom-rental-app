-- SQL Database Schema

-- Step 1: Create the database
CREATE DATABASE booking_system;

-- Step 2: Use the database
USE booking_system;

-- Step 3: Create tables
CREATE TABLE Customer (
                          id INT PRIMARY KEY AUTO_INCREMENT,
                          name VARCHAR(255) NOT NULL,
                          type ENUM('COMPANY', 'INDIVIDUAL') NOT NULL,
                          contact_info VARCHAR(255) NOT NULL
);

CREATE TABLE Classroom (
                           id INT PRIMARY KEY AUTO_INCREMENT,
                           name VARCHAR(255) NOT NULL,
                           capacity INT NOT NULL,
                           equipment TEXT, -- Comma-separated list of equipment
                           isAccessible BOOLEAN DEFAULT FALSE
);

CREATE TABLE Booking (
                         id INT PRIMARY KEY AUTO_INCREMENT,
                         customer_id INT NOT NULL,
                         classroom_id INT NOT NULL,
                         start_time DATETIME NOT NULL,
                         end_time DATETIME NOT NULL,
                         comments TEXT,
                         FOREIGN KEY (customer_id) REFERENCES Customer(id),
                         FOREIGN KEY (classroom_id) REFERENCES Classroom(id)
);


INSERT INTO Customer (name, type, contact_info)
 VALUES ('Volvo AB', 'COMPANY', 'info@volvo.example');

 INSERT INTO Customer (name, type, contact_info)
 VALUES ('John Smith', 'INDIVIDUAL', 'john@example.com');

 INSERT INTO Customer (name, type, contact_info)
 VALUES ('Tech Solutions', 'COMPANY', 'info@tech.example');



 INSERT INTO Classroom (name, capacity, equipment, isAccessible)
 VALUES ('Room A101', 30, 'Projector, Whiteboard, WiFi', TRUE);

 INSERT INTO Classroom (name, capacity, equipment, isAccessible)
 VALUES ('Room B202', 50, 'Projector, Computers, WiFi', TRUE);

 INSERT INTO Classroom (name, capacity, equipment, isAccessible)
 VALUES ('Room C303', 20, 'Whiteboard, Speakers', FALSE);


 INSERT INTO Booking (customer_id, classroom_id,  start_time, end_time, comments)
 VALUES (1, 1, '2026-12-01 09:00:00', '2026-12-01 11:00:00', 'Company meeting');

 INSERT INTO Booking (customer_id, classroom_id,  start_time, end_time, comments)
 VALUES (2, 2, '2026-12-02 10:00:00', '2026-12-02 12:00:00', 'Private workshop');

 INSERT INTO Booking (customer_id, classroom_id,  start_time, end_time, comments)
 VALUES (3, 3,'2026-12-03 13:00:00', '2026-12-03 15:00:00', 'Staff training');

 INSERT INTO Booking (customer_id, classroom_id,  start_time, end_time, comments)
 VALUES (1, 2, '2026-12-04 14:00:00', '2026-12-04 16:00:00', 'Business presentation');

