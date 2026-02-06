# Incentive Calculation System

## Project Overview
This project implements an Incentive Calculation System using Spring Boot (backend) and React (frontend).
The application focuses on core incentive calculation logic, database design, and REST APIs.

CSV-based data ingestion is intentionally not included in this version.

---

## Technology Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database (testing)
- PostgreSQL (production-ready)
- Maven

### Frontend
- React
- Axios
- HTML / CSS

---

## Application Architecture

- Controller Layer – Handles REST APIs
- Service Layer – Contains incentive calculation logic
- Repository Layer – Database access using JPA
- Model Layer – Entity definitions
- DTO Layer – Request/response objects

---

## Database Design

### Sales Transaction
Stores individual sales records.

Fields:
- employeeId (String)
- branch
- amount
- transactionDate

---

### Incentive Rule
Stores incentive rules.

Fields:
- role
- vehicleType
- minUnits
- maxUnits
- incentiveAmount
- priority

---

### Incentive Result
Stores calculated incentive results.

Fields:
- employeeId
- totalIncentive
- calculationDate
- status

---

## Incentive Calculation Flow

1. Fetch sales data from database
2. Group sales by employee
3. Apply incentive rules based on role and vehicle type
4. Resolve conflicts using rule priority
5. Calculate final incentive
6. Store incentive result
7. Return response via API

---

## REST APIs

- POST /api/incentives/calculate  
- GET /api/incentives  

---


---

## Frontend Features

- Trigger incentive calculation
- View incentive results
- Display employee-wise incentive summary

---

## Implemented Features

- Incentive calculation engine
- Rule-based incentive processing
- Database schema design
- REST APIs
- Frontend dashboard
- H2 and PostgreSQL configuration using profiles
- Clean layered architecture

---

## Not Implemented (Intentionally)

- CSV upload for sales data
- CSV upload for incentive rules
- Authentication and authorization
- Batch incentive processing
- Payroll export

Reason:
Focus was kept on implementing and validating core business logic within limited time.

---

## Assumptions

- Employee IDs are alphanumeric (e.g. ASM1002)
- Incentive rules are preloaded in the database
- Incentives are calculated on-demand
- Single-user system

---

## Future Enhancements

- CSV ingestion for sales and rules
- Rule versioning
- Payroll integration
- Authentication and role-based access
- Performance optimization

---

## Author
Anushka Deshmukh