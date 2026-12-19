# Car Rental Management System

A RESTful Backend API for managing a car rental system, built with Java and Spring Boot.

## Technologies Used

- Java 17
- Spring Boot 4
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- MapStruct
- Lombok
- Bean Validation
- REST API

## Project Features

### 1. Car Management
- Add a new car
- Get car by ID
- Get all cars
- Update car information
- Delete a car

### 2. Customer Management
- Add a new customer
- Get customer by ID
- Get all customers
- Update customer information
- Delete a customer

### 3. Employee Management
- Add a new employee
- Get employee by ID
- Get all employees
- Update employee information
- Delete an employee

### 4. Rental Management
- Create a rental
- Get rental by ID
- Get all rentals
- Delete a rental
- Calculate rental cost automatically
- Update car availability when a rental is created

### 5. Payment Management
- Create a payment record
- Get payment by ID
- Get all payments
- Delete a payment record
- Link each payment to its rental

## Project Structure

The project follows a Package-by-Feature structure to organize the code by business functionality.

```text
com.carrental
├── car
├── customer
├── employee
├── rental
├── payment
└── common
```

Each feature contains its own Controller, Service, Repository, Entity, DTO, and Mapper packages.

## Architecture

The project follows a layered architecture:

- Controller: Handles HTTP requests and responses.
- Service: Contains business logic.
- Repository: Handles database operations.
- Entity: Represents database tables.
- DTO: Transfers data between client and API.
- Mapper: Converts between DTOs and Entities.

## Exception Handling

- Global exception handling using `@RestControllerAdvice`
- Request validation
- Custom exceptions for missing and duplicate resources
- Standardized API response structure

## Database Relationships

- Rental has a Many-to-One relationship with Car.
- Rental has a Many-to-One relationship with Customer.
- Rental has a Many-to-One relationship with Employee.
- Payment has a One-to-One relationship with Rental.

## API Base URL

```text
http://localhost:8080
```

## API Endpoints

| Feature | Endpoint |
|---|---|
| Cars | `/api/cars` |
| Customers | `/api/customers` |
| Employees | `/api/employees` |
| Rentals | `/api/rentals` |
| Payments | `/api/payments` |

## Getting Started

1. Clone the repository.
2. Create a MySQL database named `car_rental`.
3. Configure your database credentials in `application.yml`.
4. Run the application using IntelliJ IDEA or Maven.

## Project Goal

This project was developed to practice building RESTful backend applications using Spring Boot, database relationships, DTOs, MapStruct, validation, and exception handling.
