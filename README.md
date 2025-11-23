# Hospital Management System

A minimal Java application using JDBC for hospital management operations.

## Setup

1. Install MySQL and create database:
   ```sql
   mysql -u root -p < database.sql
   ```

2. Update database credentials in `src/main/java/DatabaseConnection.java`

3. Build and run with Maven:
   ```bash
   mvn compile exec:java
   ```

## Features

- Add/View Patients
- Add/View Doctors  
- Book Appointments
- Console-based interface