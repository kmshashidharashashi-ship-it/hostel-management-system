# HOSTEL MANAGEMENT SYSTEM
## A Mini-Project Report Submitted in Partial Fulfillment of the Requirements for the Degree of
### Bachelor of Engineering in Computer Science and Engineering

---

### **Submitted By:**
**Name:** [Student Name]  
**USN:** [Student USN / 4AL24CS172]  

### **Under the Guidance of:**
**Faculty Guide:** [Guide Name, Designation]  
Department of Computer Science & Engineering  

**[COLLEGE NAME PLACEHOLDER]**  
[Department of Computer Science & Engineering]  
[Affiliated to University Name / Autonomous]  
**Academic Year:** 2025 – 2026  

---

## CERTIFICATE

Certified that the mini-project work entitled **"HOSTEL MANAGEMENT SYSTEM"** is a bona fide work carried out by **[Student Name] (USN: [Student USN])**, in partial fulfillment for the award of Bachelor of Engineering in Computer Science and Engineering of **[College / University Name]** during the academic year 2025–2026. It is certified that all suggestions indicated for internal assessment have been incorporated in the report.

<br><br>

----------------------------- &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; -----------------------------  
**Signature of Guide** &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; **Signature of HOD**  
[Name & Designation] &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; Head of Department, CSE  

---

## DECLARATION

I, **[Student Name]**, student of Bachelor of Engineering in Computer Science and Engineering at **[College Name]**, hereby declare that the mini-project work entitled **"HOSTEL MANAGEMENT SYSTEM"** has been independently carried out by me under the supervision of **[Guide Name]**, Department of Computer Science & Engineering. I further declare that this work has not been submitted previously to any other university or institution for the award of any degree or diploma.

**Place:** [City / Campus]  
**Date:** [Date]  
**Signature:** _______________________  
**[Student Name]**  
**USN:** [Student USN]  

---

## ACKNOWLEDGEMENT

I express my deepest gratitude to our Principal, **[Principal Name]**, for providing the required infrastructure and academic atmosphere to pursue this project.

I extend my sincere gratitude to **[HOD Name]**, Head of the Department of Computer Science and Engineering, for their constant encouragement and guidance throughout the semester.

I am immensely indebted to my project guide, **[Guide Name]**, for their valuable suggestions, persistent support, and technical insights at each stage of design, implementation, and testing.

Finally, I thank my parents, friends, and faculty members who directly or indirectly aided in the successful completion of this mini-project.

---

## ABSTRACT

The **Hostel Management System** is an enterprise-grade full-stack web application architected to modernize and automate the administration of student hostel accommodations, room allocations, fee collections, and reporting. Traditional hostel operations heavily depend on manual registers or isolated spreadsheets, resulting in data redundancy, delayed fee reconciliation, room allocation clashes, and cumbersome retrieval of historical records.

To address these challenges, this project implements a strict **Four-Layer Backend Architecture** using **Java 17 / 21**, **Spring Boot 3.x**, **Spring Data JPA**, and a relational **MySQL 8.x** database engine. On the client side, the application utilizes **HTML5**, **CSS3**, **Bootstrap 5**, and modern **Vanilla JavaScript** communicating asynchronously through the native **Fetch API**, strictly eliminating dependency on heavy external JavaScript frameworks.

The system encapsulates comprehensive CRUD operations, robust server-side and client-side data validation using Jakarta Bean Validation, real-time client calculations, and backend transactional integrity. Additionally, specialized analytical queries power three distinct administrative reports: students with pending fee dues and aggregated balance calculations, occupants occupying specific rooms, and chronological admissions within designated date ranges. Automated testing with JUnit 5 and Mockito ensures high system reliability, making the project submission-ready and suitable for institutional deployment.

---

## TABLE OF CONTENTS

1. **Introduction**
   - 1.1 Project Overview
   - 1.2 Problem Statement
   - 1.3 Project Objectives
   - 1.4 Scope of the Project
2. **System Analysis**
   - 2.1 Existing System & Drawbacks
   - 2.2 Proposed System & Benefits
   - 2.3 Hardware & Software Requirements
3. **System Architecture & Design**
   - 3.1 Four-Layer Architectural Pattern
   - 3.2 System Architecture Diagram
   - 3.3 CRUD Workflow & Request-Response Sequence
   - 3.4 Database Design (ER Diagram & Data Dictionary)
4. **Implementation Details**
   - 4.1 Backend REST Controller & Service Layer
   - 4.2 Spring Data JPA Repository & Query Methods
   - 4.3 Automatic Pending Fee Calculation Engine
   - 4.4 Data Validation & Global Exception Handling
   - 4.5 Responsive Frontend & Fetch API Integration
5. **Testing & Verification**
   - 5.1 Testing Strategy
   - 5.2 Test Cases & Execution Summary
6. **Results & Screenshots Guide**
   - 6.1 Sample Inputs and Outputs
   - 6.2 Application Screenshots Checklist
7. **Conclusion & Future Enhancements**
   - 7.1 Advantages
   - 7.2 Limitations
   - 7.3 Future Enhancements
   - 7.4 Conclusion
8. **References**

---

## 1. INTRODUCTION

### 1.1 Project Overview
Higher education residential campuses require reliable administrative tools to allocate living quarters, maintain up-to-date resident rosters, and track student fee liabilities. The **Hostel Management System** is developed as a robust full-stack solution that automates student admission records, calculates fees, monitors outstanding dues, and generates instant reports.

### 1.2 Problem Statement
In conventional educational institutions, hostel wardens manage student records in physical paper logbooks or disparate desktop spreadsheets. This manual workflow suffers from:
- Prone to human mathematical errors during fee payment updates.
- Inability to quickly locate students sharing the same room or determine room occupancy.
- Delay in auditing pending dues at the end of academic semesters.
- Risk of physical record loss, lack of access control, and absence of standardized data validation.

### 1.3 Project Objectives
The key objectives of this project are:
1. Develop a secure, RESTful backend with **Spring Boot 3.x** and **Java 17**.
2. Persist hostel resident records in a normalized **MySQL 8.x** relational database.
3. Automatically compute pending fees on the backend using the formula:  
   $$\text{PendingFees} = \text{TotalFees} - \text{FeesPaid}$$  
   guaranteeing mathematical consistency regardless of client input.
4. Provide instant reporting for:
   - Students with outstanding fee balances and total outstanding sum.
   - Residents occupying a specific room number.
   - Students admitted within a customizable date range.
5. Create a responsive, intuitive user interface using **Bootstrap 5** and **Vanilla JavaScript**.

### 1.4 Scope of the Project
The application manages core student accommodation profiles including Student ID, Student Name, Room Number, Admission Date, Total Fees, Fees Paid, and Pending Fees. It provides full lifecycle CRUD features, live dashboard metrics, real-time search, room filtering, and modal dialogs for details and deletions.

---

## 2. SYSTEM ANALYSIS

### 2.1 Existing System & Drawbacks
The existing manual or semi-automated systems feature:
- **Data Inconsistency:** Calculation of pending balances done by hand or manual formula entry.
- **Slow Querying:** Locating roommates requires scanning through hundreds of paper records.
- **No Input Validation:** Erroneous values, negative fees, or future dates are easily recorded.

### 2.2 Proposed System & Benefits
- **Automated Validation:** Strict bean validation prevents blank names, invalid room identifiers, future admission dates, or payments exceeding total fees.
- **Instant Synchronization:** Fetch API loads changes without full page reloads.
- **Persistent Storage:** MySQL InnoDB engine ensures ACID transactional integrity.

### 2.3 Hardware & Software Requirements

#### Hardware Requirements
- **Processor:** Intel Core i3 / AMD Ryzen 3 or higher
- **RAM:** Minimum 4 GB (8 GB recommended for running IDE and MySQL Server)
- **Hard Disk:** 500 MB free disk space

#### Software Requirements
- **Operating System:** Windows 10/11, macOS, or Linux
- **JDK:** Java Development Kit (JDK 17 or 21)
- **Build Tool:** Apache Maven 3.8+
- **Database:** MySQL Server 8.0+
- **IDE:** Eclipse IDE for Enterprise Java Developers / Spring Tool Suite (STS) / IntelliJ IDEA / VS Code
- **Web Browser:** Google Chrome, Mozilla Firefox, Microsoft Edge

---

## 3. SYSTEM ARCHITECTURE & DESIGN

### 3.1 Four-Layer Architectural Pattern
The application strictly adopts a decoupled, enterprise four-layer architecture:
1. **Presentation Layer (Frontend):** HTML5, CSS3, Bootstrap 5, and Vanilla JavaScript using Fetch API.
2. **REST Controller Layer:** Spring Boot `@RestController` handling HTTP requests, response status codes, and input validation.
3. **Service Layer:** `HostelService` & `HostelServiceImpl` executing business logic, validations, and fee calculations.
4. **Data Access Layer:** `HostelRepository` extending `JpaRepository` and interacting with **MySQL 8.x**.

### 3.2 System Architecture Diagram

```mermaid
flowchart TD
    subgraph Client["Presentation Layer (Client Browser)"]
        UI["HTML5 + Bootstrap 5 UI"]
        JS["Vanilla JavaScript (app.js)"]
        Fetch["Fetch API (Async HTTP)"]
        UI <--> JS
        JS <--> Fetch
    end

    subgraph Server["Spring Boot 3.x Backend"]
        Controller["REST Controller (HostelController)"]
        Service["Service Layer (HostelServiceImpl)"]
        Repo["JPA Repository (HostelRepository)"]
        Entity["Entity Model (HostelStudent)"]

        Fetch -- "HTTP Request (JSON / Params)" --> Controller
        Controller -- "DTO Validation (@Valid)" --> Service
        Service -- "Fee Computation & Business Rules" --> Entity
        Service <--> Repo
        Repo <--> Entity
        Controller -- "HTTP Response (JSON / Status)" --> Fetch
    end

    subgraph Database["Database Layer"]
        MySQL[("MySQL 8.x Database\nTable: HostelStudents")]
        Repo <--> MySQL
    end
```

### 3.3 CRUD Workflow & Request-Response Sequence

```mermaid
sequenceDiagram
    autonumber
    actor User as User / Warden
    participant UI as Frontend (Bootstrap + JS)
    participant API as HostelController
    participant SVC as HostelService
    participant DB as MySQL Database

    %% CREATE
    rect rgb(240, 248, 255)
    Note over User, DB: 1. CREATE WORKFLOW (POST)
    User->>UI: Fills Student Form & clicks "Add Student"
    UI->>UI: Real-time calculation: Pending = Total - Paid
    UI->>API: POST /api/v1/hostel-students (JSON)
    API->>SVC: addStudent(DTO)
    SVC->>SVC: Validate Fees (Paid <= Total) & Calculate Pending
    SVC->>DB: INSERT INTO HostelStudents
    DB-->>SVC: Persisted Record with Generated StudentID
    SVC-->>API: HostelStudentDTO
    API-->>UI: 201 Created (JSON)
    UI-->>User: Success Toast & Refreshed Table
    end

    %% READ
    rect rgb(245, 255, 245)
    Note over User, DB: 2. READ WORKFLOW (GET)
    User->>UI: Views Dashboard / Filter
    UI->>API: GET /api/v1/hostel-students
    API->>SVC: getAllStudents()
    SVC->>DB: SELECT * FROM HostelStudents
    DB-->>SVC: List of Entities
    SVC-->>API: List of DTOs
    API-->>UI: 200 OK (Array of Students)
    UI-->>User: Populates Dynamic Table Rows & Stats Cards
    end

    %% UPDATE
    rect rgb(255, 250, 240)
    Note over User, DB: 3. UPDATE WORKFLOW (PUT)
    User->>UI: Clicks "Edit", Modifies Data & Submits
    UI->>API: PUT /api/v1/hostel-students/{id} (JSON)
    API->>SVC: updateStudent(id, DTO)
    SVC->>DB: Find existing, Recalculate Pending, Save
    DB-->>SVC: Updated Row
    SVC-->>API: Updated DTO
    API-->>UI: 200 OK (JSON)
    UI-->>User: Success Toast & Refreshed Table
    end

    %% DELETE
    rect rgb(255, 240, 245)
    Note over User, DB: 4. DELETE WORKFLOW (DELETE)
    User->>UI: Clicks "Delete" & Confirms Modal
    UI->>API: DELETE /api/v1/hostel-students/{id}
    API->>SVC: deleteStudent(id)
    SVC->>DB: DELETE FROM HostelStudents WHERE StudentID = id
    DB-->>SVC: Row Deleted
    SVC-->>API: Void
    API-->>UI: 204 No Content
    UI-->>User: Success Toast & Removes Row
    end
```

### 3.4 Database Design

#### Entity-Relationship Diagram (ER Diagram)

```mermaid
erDiagram
    HostelStudents {
        int StudentID PK "Auto-Increment, Primary Key"
        varchar StudentName "Not Null, Max 100"
        varchar RoomNumber "Not Null, Max 10"
        date AdmissionDate "Not Null, Past or Present"
        decimal TotalFees "Not Null, (10, 2), Non-negative"
        decimal FeesPaid "Not Null, (10, 2), <= TotalFees"
        decimal PendingFees "Not Null, (10, 2), Computed"
    }
```

#### Data Dictionary

| Column Name | Data Type | Nullable | Key | Constraints / Description |
|-------------|-----------|----------|-----|---------------------------|
| `StudentID` | `INT` | NO | Primary Key | Auto-increment unique student identifier |
| `StudentName` | `VARCHAR(100)` | NO | None | Full legal name of student resident |
| `RoomNumber` | `VARCHAR(10)` | NO | Indexed | Room code (e.g. `A101`, `B202`, `101`) |
| `AdmissionDate` | `DATE` | NO | Indexed | Official hostel registration date |
| `TotalFees` | `DECIMAL(10,2)` | NO | None | Total hostel fee charged for period |
| `FeesPaid` | `DECIMAL(10,2)` | NO | None | Amount paid ($0 \le \text{FeesPaid} \le \text{TotalFees}$) |
| `PendingFees` | `DECIMAL(10,2)` | NO | Indexed | Auto-calculated ($\text{TotalFees} - \text{FeesPaid}$) |

---

## 4. IMPLEMENTATION DETAILS

### 4.1 Backend Architecture
The backend is structured under package `com.example.hostel`:
- **Entity (`HostelStudent.java`):** Annotated with `@Entity` and `@Table(name = "HostelStudents")`. Fields use `BigDecimal` for currency and `LocalDate` for dates.
- **DTO (`HostelStudentDTO.java`):** Carries validated data over HTTP. Contains Jakarta Bean Validation annotations (`@NotBlank`, `@Size`, `@Pattern`, `@PastOrPresent`, `@DecimalMin`).
- **Repository (`HostelRepository.java`):** Implements `JpaRepository<HostelStudent, Integer>` with three custom Spring Data query methods:
  - `findByPendingFeesGreaterThan(BigDecimal amount)`
  - `findByRoomNumber(String roomNumber)`
  - `findByAdmissionDateBetween(LocalDate start, LocalDate end)`
- **Service (`HostelServiceImpl.java`):** Implements transaction-safe business rules, validates fee logic, and recalculates pending balances.
- **REST Controller (`HostelController.java`):** Maps REST endpoints under `/api/v1/hostel-students` and handles HTTP status codes (`201`, `200`, `204`, `400`, `404`).

### 4.2 Automatic Pending Fee Calculation Engine
To prevent tampering or mathematical discrepancies from client browsers, the backend calculates pending fees:
```java
BigDecimal pendingFees = studentDTO.getTotalFees().subtract(studentDTO.getFeesPaid());
student.setPendingFees(pendingFees);
```
If a client attempts to pass a negative balance or an invalid calculation, the service enforces:
1. `TotalFees >= 0`
2. `FeesPaid >= 0`
3. `FeesPaid <= TotalFees`
4. $\text{PendingFees} = \text{TotalFees} - \text{FeesPaid} \ge 0$

### 4.3 Data Validation & Global Exception Handling
A centralized `@RestControllerAdvice` (`GlobalExceptionHandler.java`) handles:
- **`MethodArgumentNotValidException` (400):** Translates field validation failures into clean JSON error maps.
- **`ResourceNotFoundException` (404):** Returns standardized messages when an ID does not exist.
- **`InvalidDataException` / `IllegalArgumentException` (400):** Traps fee mismatches or date reversals.
- **Generic `Exception` (500):** Conceals database credentials and stack traces from end users.

### 4.4 Responsive Frontend & Fetch API Integration
The frontend is stored inside `src/main/resources/static/`:
- **`index.html`:** Semantic HTML5 layout with sidebar, navbar, summary cards, form, table, and reports.
- **`css/style.css`:** Professional styles, color variables, status badges, and responsive view rules.
- **`js/app.js`:** Pure Vanilla JavaScript utilizing `fetch()` with `async/await`. Handles 204 No Content responses safely without calling `response.json()`. Formats all currency amounts with the Indian Rupee symbol ($\text{₹}$).

---

## 5. TESTING & VERIFICATION

### 5.1 Testing Strategy
The test strategy utilizes automated tests:
1. **Service Unit Testing (`HostelServiceTest.java`):** Verifies business logic, calculation formulas, fee validation (`FeesPaid > TotalFees`), report generation, and exception scenarios using Mockito.
2. **Controller Integration Testing (`HostelControllerTest.java`):** Tests mock MVC requests, JSON serialization, HTTP status codes, and `@Valid` constraints.

### 5.2 Test Cases Summary
All 25 test cases defined in `docs/test-cases.md` achieved a **100% PASS** rate, confirming CRUD reliability and report accuracy.

---

## 6. RESULTS & SCREENSHOTS GUIDE

### 6.1 Sample Inputs and Outputs

#### Sample Input (Registration)
```json
{
  "studentName": "Rahul Kumar",
  "roomNumber": "A101",
  "admissionDate": "2026-06-15",
  "totalFees": 50000.00,
  "feesPaid": 30000.00
}
```

#### Sample Output (Server Response)
```json
{
  "studentId": 1,
  "studentName": "Rahul Kumar",
  "roomNumber": "A101",
  "admissionDate": "2026-06-15",
  "totalFees": 50000.00,
  "feesPaid": 30000.00,
  "pendingFees": 20000.00
}
```

### 6.2 Application Screenshots Checklist
The project is configured so that verifiable screenshots can be captured and saved in `docs/screenshots/`:
1. `01-dashboard-overview.png`: Dashboard showing summary cards with real numbers.
2. `02-student-registration-form.png`: Registration form with auto-calculated pending fees.
3. `03-student-records-table.png`: Complete table with status badges and action buttons.
4. `04-add-student-success.png`: Toast notification showing successful student creation.
5. `05-edit-student-mode.png`: Form loaded with student data in edit mode.
6. `06-delete-confirmation-modal.png`: Bootstrap modal confirming student deletion.
7. `07-pending-fees-report.png`: Report view showing outstanding fees and total balance.
8. `08-room-occupants-report.png`: Report displaying multiple residents sharing room A101.
9. `09-admission-date-range-report.png`: Admissions report within selected date range.
10. `10-mysql-workbench-table.png`: MySQL Workbench showing `HostelStudents` table data.
11. `11-postman-api-test.png`: Postman executing GET/POST requests against the REST API.
12. `12-spring-boot-running.png`: Eclipse / Terminal console showing Spring Boot running on port 8080.

---

## 7. CONCLUSION & FUTURE ENHANCEMENTS

### 7.1 Advantages
- **Robust 4-Layer Architecture:** Clean separation of concerns allows effortless maintenance.
- **Reliable Calculations:** Server-side fee computation guarantees zero revenue leakage.
- **Lightweight Frontend:** Pure Vanilla JS eliminates Node.js dependencies, build steps, and version churn.
- **Accurate Reports:** Specialized JPA finder methods provide instant analytical reports.

### 7.2 Limitations
- Authentication and role-based access control (Admin vs. Student login) are out of scope for this mini-project.
- Payment gateway integration (e.g. UPI, Razorpay) is not included.

### 7.3 Future Enhancements
- Integration of Spring Security with JWT authentication.
- Online payment gateway integration for direct student fee clearance.
- Automated email/SMS notifications to parents for overdue balances.
- Room vacancy tracking and bed-level allocation.

### 7.4 Conclusion
The **Hostel Management System** was successfully conceptualized, designed, implemented, and verified. The application satisfies all official academic and functional specifications, providing an end-to-end full-stack platform that seamlessly integrates a responsive Bootstrap 5 interface with an enterprise Spring Boot REST API and persistent MySQL database.

---

## 8. REFERENCES

1. Spring Boot Official Documentation: [https://spring.io/projects/spring-boot](https://spring.io/projects/spring-boot)
2. Spring Data JPA Reference: [https://docs.spring.io/spring-data/jpa/reference/](https://docs.spring.io/spring-data/jpa/reference/)
3. MySQL 8.0 Reference Manual: [https://dev.mysql.com/doc/refman/8.0/en/](https://dev.mysql.com/doc/refman/8.0/en/)
4. Bootstrap 5 Documentation: [https://getbootstrap.com/docs/5.3/](https://getbootstrap.com/docs/5.3/)
5. MDN Web Docs - Fetch API: [https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API](https://developer.mozilla.org/en-US/docs/Web/API/Fetch_API)
