Bus Ticket Reservation System:

A simple Java-based Bus Ticket Reservation System using Collections + JDBC + MySQL.
This console-based application allows users to log in, view available buses, book tickets, manage passengers, and view bookings.

Features:

1.User Authentication

Login using credentials stored in MySQL

Validates username & password

2.Bus Management

View all buses

Search buses by source and destination

Check available seats

3.Passenger Management

Add passenger details (name, age, gender, email)

4.Ticket Booking

Book seats on available buses

Reduce seat count automatically

View all bookings

5.Database Connectivity

MySQL backend using JDBC

DAO architecture for clean separation

Uses models, services, and data access layers


Project Structure:


bus-ticket-reservation-system/
│
├── bin/                     
│
├── lib/
│   └── mysql-connector-j-9.5.0.jar
│
├── src/
│   ├── Main.java
│   │
│   ├── dao/
│   │     ├── DBConnection.java
│   │     ├── UserDAO.java
│   │     ├── BusDAO.java
│   │     ├── PassengerDAO.java
│   │     └── BookingDAO.java
│   │
│   ├── model/
│   │     ├── User.java
│   │     ├── Bus.java
│   │     ├── Passenger.java
│   │     └── Booking.java
│   │
│   └── service/
│         ├── BusService.java
│         └── BookingService.java
│
└── README.md

Technologies Used:

Java 8+

MySQL 8/9

JDBC

Collections Framework

DAO + Model + Service Architecture

Database Setup:

1️. Create Database
CREATE DATABASE busdb;
USE busdb;

2️.Insert Sample Login
INSERT INTO users (username, password) VALUES
('admin', 'admin123');

3️.Sample Bus Data
INSERT INTO bus (bus_no, source, destination, date, time, seats_available) VALUES
('TN07A1234', 'Chennai', 'Bangalore', '2025-01-15', '08:00', 40);

How to Compile & Run:

STEP 1 — Open Terminal
cd bus-ticket-reservation-system

STEP 2 — Compile
javac -d bin -cp "lib/mysql-connector-j-9.5.0.jar;." src/*.java src/dao/*.java src/model/*.java src/service/*.java

STEP 3 — Run
java -cp "bin;lib/mysql-connector-j-9.5.0.jar" Main

Default Login:

Username: admin
Password: admin123

Future Enhancements:

Add ticket cancellation

Admin panel for CRUD operations

GUI using JavaFX

Auto-generated ticket PDF

Switch to Maven/Gradle