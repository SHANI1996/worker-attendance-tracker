# Worker Attendance Tracker

## Project Overview

Worker Attendance Tracker is a Spring Boot application designed to manage worker attendance, active worker tracking, overtime calculation, and overtime settlement for construction sites.

The system allows supervisors to:
- Register workers and sites
- Clock workers in and out
- Track active workers using Redis
- Calculate overtime automatically
- Generate monthly overtime summaries
- Settle overtime payments

---

## Technology Stack

- Java 17
- Spring Boot 3.4.6
- Spring Data JPA
- PostgreSQL (Supabase)
- Redis
- Maven
- Lombok

---

# Setup Instructions

## Prerequisites

Install:

- Java 17
- Maven 3.9+
- PostgreSQL (or Supabase account)
- Redis Server

---


## Configure Database

Create a PostgreSQL database or Supabase project.

Update `application.yml`:

```yaml
server:
  port: 8085

spring:
  datasource:
    url: jdbc:postgresql://YOUR_HOST:5432/postgres?sslmode=require
    username: YOUR_USERNAME
    password: YOUR_PASSWORD

  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

---

## Configure Redis

Install Redis and start it:

```bash
redis-server
```

Verify:

```bash
redis-cli ping
```

Output:

```text
PONG
```

Add Redis configuration:

```yaml
spring:
  redis:
    host: localhost
    port: 6379
```

---

## Run Application

```bash
mvn clean install
mvn spring-boot:run
```

Application starts at:

```text
http://localhost:8085
```

---

# HRMS Reference

The project was inspired by a workforce attendance management system because it closely matched worker attendance, overtime tracking, and settlement workflows.

---

# AI Tools Used

### ChatGPT
Used for:

- API design discussions
- Entity relationship modeling
- Redis integration guidance
- Error debugging


---

# Design Decisions

## Schema Design

Created separate entities:

### Worker
Stores worker details.

### Site
Stores construction site information.

### AttendanceLog
Stores attendance history.

### OvertimeEntry
Stores overtime calculations and settlement status.

This normalization avoids data duplication and keeps attendance history immutable.

---

## Redis Caching

Redis stores active workers.

Example:

```text
ACTIVE:1
```

Reason:

- Fast active worker lookup
- Prevent duplicate clock-ins
- Reduce database access

---

## Overtime Calculation

Overtime is calculated at clock-out.

Rules:

- First 8 hours = Regular hours
- Hours above 8 = Overtime



## Settlement Logic

Only past months can be settled.

Reason:

Payroll calculations for the current month may still change.

---

## Future Improvements

Given more time, I would add:

- JWT Authentication
- SMS Notifications
- Swagger/OpenAPI
- Docker Support
- Unit Tests
- Integration Tests
- CI/CD Pipeline

---

# API Documentation

## Worker APIs

### Create Worker

POST

```http
/api/workers
```

Request:

```json
{
  "name": "Rahul",
  "phone": "9876543210",
  "designation": "MASON",
  "dailyWageRate": 800,
  "active": true
}
```

---

### Get Workers

GET

```http
/api/workers
```

---

## Site APIs

### Create Site

POST

```http
/api/sites
```

Request:

```json
{
  "siteName": "Metro Project",
  "location": "Mumbai",
  "active": true
}
```

---

### Get Sites

GET

```http
/api/sites
```

---

## Attendance APIs

### Clock In

POST

```http
/api/attendance/clock-in
```

Request:

```json
{
  "workerId": 1,
  "siteId": 1
}
```

Response:

```text
OK
```

---

### Clock Out

POST

```http
/api/attendance/clock-out
```

Request:

```json
{
  "workerId": 1
}
```

Response:

```text
OK
```

---

### Active Workers

GET

```http
/api/attendance/active
```

---

### Attendance Logs

GET

```http
/api/attendance/log?workerId=1&page=0&size=20
```

---

## Overtime APIs

### Monthly Summary

GET

```http
/api/overtime/summary/1?month=2026-06
```

Returns:

- Total Overtime Hours
- Total Overtime Amount
- Settlement Status
- Daily Breakdown

---

### Settle Overtime

POST

```http
/api/overtime/settle/1?month=2026-05
```

Marks all overtime records for that worker and month as SETTLED.

---

# Example Workflow

### Step 1

Create Worker

```http
POST /api/workers
```

### Step 2

Create Site

```http
POST /api/sites
```

### Step 3

Clock In Worker

```http
POST /api/attendance/clock-in
```

### Step 4

Clock Out Worker

```http
POST /api/attendance/clock-out
```

### Step 5

Check Attendance Logs

```http
GET /api/attendance/log
```

### Step 6

View Overtime Summary

```http
GET /api/overtime/summary/{workerId}
```

### Step 7

Settle Overtime

```http
POST /api/overtime/settle/{workerId}
```

---

# Suggested Commit History

```text
LF-201 Schema Design
LF-202 Worker Management APIs
LF-203 Site Management APIs
LF-204 Attendance APIs
LF-204 Redis Active Worker Tracking
LF-204 Attendance Business Logic
LF-205 Overtime Summary
LF-205 Overtime Settlement
README and Postman Collection
```

---

# Postman Collection

Include:

```text
Worker-Attendance-Tracker.postman_collection.json
```

inside the repository root.

---

# Author

Shani Gupta

Java Backend Developer

Tech Stack:
Java | Spring Boot | PostgreSQL | Redis | Maven
