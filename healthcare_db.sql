CREATE DATABASE HealthcareDB;
USE HealthcareDB;

-- Patient Table
CREATE TABLE Patient (
    Patient_ID INT PRIMARY KEY AUTO_INCREMENT,
    First_Name VARCHAR(50) NOT NULL,
    Last_Name VARCHAR(50) NOT NULL,
    DOB DATE NOT NULL,
    Gender ENUM('Male', 'Female', 'Other') NOT NULL
);

-- Specialization Table
CREATE TABLE Specialization (
    Specialization_ID INT PRIMARY KEY AUTO_INCREMENT,
    Specialization_Name VARCHAR(50) NOT NULL UNIQUE
);

-- Doctor Table
CREATE TABLE Doctor (
    Doctor_ID INT PRIMARY KEY AUTO_INCREMENT,
    First_Name VARCHAR(50) NOT NULL,
    Last_Name VARCHAR(50) NOT NULL,
    Specialization_ID INT,
    FOREIGN KEY (Specialization_ID) REFERENCES Specialization(Specialization_ID)
);

-- Appointment Table
CREATE TABLE Appointment (
    Appointment_ID INT PRIMARY KEY AUTO_INCREMENT,
    Patient_ID INT,
    Doctor_ID INT,
    Appointment_Date DATE NOT NULL,
    Status ENUM('Scheduled', 'Completed', 'Cancelled') DEFAULT 'Scheduled',
    FOREIGN KEY (Patient_ID) REFERENCES Patient(Patient_ID),
    FOREIGN KEY (Doctor_ID) REFERENCES Doctor(Doctor_ID)
);

-- Billing Table
CREATE TABLE Billing (
    Bill_ID INT PRIMARY KEY AUTO_INCREMENT,
    Appointment_ID INT,
    Amount DECIMAL(10,2) NOT NULL,
    Payment_Status ENUM('Paid', 'Pending') DEFAULT 'Pending',
    FOREIGN KEY (Appointment_ID) REFERENCES Appointment(Appointment_ID)
);
