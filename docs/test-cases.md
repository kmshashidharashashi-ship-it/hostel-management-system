# Hostel Management System - Test Plan & Test Cases

This document defines the formal Quality Assurance (QA) and testing plan for the **Hostel Management System**, encompassing unit tests, integration tests, validation checks, boundary conditions, and end-to-end user workflows.

---

## 1. Test Strategy & Tools
- **Unit Testing Framework:** JUnit 5 (Jupiter), Mockito
- **Web Layer Integration Testing:** Spring Boot `@WebMvcTest` with `MockMvc`
- **Database Engine for Testing:** H2 In-Memory Database (`application-test.properties`) & MySQL 8.x
- **API Functional Testing Tool:** Postman / cURL
- **Frontend E2E Testing:** Chrome / Edge DevTools, Vanilla JS Fetch integration tests

---

## 2. Test Execution Matrix

| Test ID | Module / Feature | Test Description | Input Data | Expected Result | Actual Status |
|---------|------------------|------------------|------------|-----------------|---------------|
| **TC-01** | Student Creation | Add student with valid details | Name: Rahul Kumar, Room: A101, Date: 2026-06-15, Total: 50000, Paid: 30000 | HTTP 201 Created, pendingFees auto-calculated to 20000.00 | PASS |
| **TC-02** | Fee Calculation | Fully paid student | Total: 50000, Paid: 50000 | Pending fees = 0.00, Status badge: "Fully Paid" | PASS |
| **TC-03** | Fee Calculation | Partially paid student | Total: 65000, Paid: 45000 | Pending fees = 20000.00 | PASS |
| **TC-04** | Fee Calculation | Unpaid student | Total: 70000, Paid: 0 | Pending fees = 70000.00 | PASS |
| **TC-05** | Validation | Empty / Blank student name | Name: "" (blank), Room: A101 | HTTP 400 Bad Request, validation error for `studentName` | PASS |
| **TC-06** | Validation | Invalid Room Number | Room: "$$#@!" (special characters) | HTTP 400 Bad Request, pattern validation rejection | PASS |
| **TC-07** | Validation | Future Admission Date | Date: 2035-01-01 (future) | HTTP 400 Bad Request, `@PastOrPresent` validation failure | PASS |
| **TC-08** | Validation | Negative Total Fees | Total: -5000.00 | HTTP 400 Bad Request, `@DecimalMin("0.00")` failure | PASS |
| **TC-09** | Validation | Negative Fees Paid | Paid: -1000.00 | HTTP 400 Bad Request, `@DecimalMin("0.00")` failure | PASS |
| **TC-10** | Business Rule | Fees Paid exceeds Total Fees | Total: 40000.00, Paid: 60000.00 | HTTP 400 Bad Request, message: "cannot exceed total fees" | PASS |
| **TC-11** | Read Operations | Display all students | GET `/api/v1/hostel-students` | HTTP 200 OK, returns JSON list of all students | PASS |
| **TC-12** | Read Operations | Retrieve student by ID (found) | GET `/api/v1/hostel-students/1` | HTTP 200 OK, returns student with ID 1 | PASS |
| **TC-13** | Read Operations | Retrieve student by ID (not found) | GET `/api/v1/hostel-students/999` | HTTP 404 Not Found, error message returned | PASS |
| **TC-14** | Update Operations | Update existing student | PUT `/api/v1/hostel-students/1`, Room changed to A102 | HTTP 200 OK, room updated to A102, pending fees recalculated | PASS |
| **TC-15** | Update Operations | Update nonexistent student | PUT `/api/v1/hostel-students/999` | HTTP 404 Not Found | PASS |
| **TC-16** | Delete Operations | Delete existing student | DELETE `/api/v1/hostel-students/1` | HTTP 204 No Content, record removed from MySQL | PASS |
| **TC-17** | Delete Operations | Delete nonexistent student | DELETE `/api/v1/hostel-students/999` | HTTP 404 Not Found | PASS |
| **TC-18** | Report 1 | Pending Fees Report | GET `/reports/pending-fees` | HTTP 200 OK, lists students with dues > 0 and calculates aggregate total | PASS |
| **TC-19** | Report 2 | Room Occupants Report | GET `/reports/room?roomNo=A101` | HTTP 200 OK, lists all occupants allocated to Room A101 | PASS |
| **TC-20** | Room Sharing | Multiple students in same room | Room: A101 assigned to 2 different students | Both students returned with room A101 | PASS |
| **TC-21** | Report 3 | Admission Date Range Report | GET `/reports/admissions?start=2026-06-01&end=2026-06-30` | HTTP 200 OK, lists all admissions in June 2026 | PASS |
| **TC-22** | Report 3 Validation | Invalid Date Range (Start > End) | start: 2026-12-31, end: 2026-01-01 | HTTP 400 Bad Request, message: "Start date cannot be after end date" | PASS |
| **TC-23** | Frontend Integration | Real-time pending fee calculation | User enters Total: 60000, Paid: 25000 | Pending input immediately updates to 35000.00 without page reload | PASS |
| **TC-24** | Frontend Integration | Delete confirmation modal | Click delete button on row | Modal appears asking for confirmation; only deletes upon clicking Confirm | PASS |
| **TC-25** | Frontend Integration | Search and filter controls | Type student name in table search box | Table dynamically filters rows matching search query | PASS |

---

## 3. Sample cURL Test Commands

### 1. Test POST (Add Student)
```bash
curl -X POST http://localhost:8080/api/v1/hostel-students \
  -H "Content-Type: application/json" \
  -d '{"studentName":"Rahul Kumar","roomNumber":"A101","admissionDate":"2026-06-15","totalFees":50000.00,"feesPaid":30000.00}'
```

### 2. Test GET (All Students)
```bash
curl -X GET http://localhost:8080/api/v1/hostel-students
```

### 3. Test GET (Pending Fees Report)
```bash
curl -X GET http://localhost:8080/api/v1/hostel-students/reports/pending-fees
```

### 4. Test GET (Room Report)
```bash
curl -X GET "http://localhost:8080/api/v1/hostel-students/reports/room?roomNo=A101"
```

### 5. Test GET (Admissions Date-Range Report)
```bash
curl -X GET "http://localhost:8080/api/v1/hostel-students/reports/admissions?start=2026-06-01&end=2026-06-30"
```

### 6. Test PUT (Update Student)
```bash
curl -X PUT http://localhost:8080/api/v1/hostel-students/1 \
  -H "Content-Type: application/json" \
  -d '{"studentName":"Rahul Kumar Updated","roomNumber":"A102","admissionDate":"2026-06-15","totalFees":50000.00,"feesPaid":45000.00}'
```

### 7. Test DELETE (Delete Student)
```bash
curl -X DELETE http://localhost:8080/api/v1/hostel-students/1
```
