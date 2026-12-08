# Hostel Management System (Full-Stack Mini-Project)

A complete, production-grade, full-stack **Hostel Management System** developed with **Java 17**, **Spring Boot 3.x**, **Spring Data JPA**, **MySQL 8.x**, **HTML5**, **Bootstrap 5**, and **Vanilla JavaScript** (Fetch API).

Designed and structured specifically for Computer Science & Engineering (CSE) academic evaluation, faculty demonstrations, and college project submissions.

---

## 1. Project Overview & Features

### Core Capabilities
- **Four-Layer Backend Architecture:** REST Controller → Service → Spring Data JPA Repository → MySQL Database.
- **Persistent MySQL Database:** Manages residents in table `HostelStudents` with ACID transactional safety.
- **Automated Fee Calculation:** Backend automatically calculates:
  $$\text{PendingFees} = \text{TotalFees} - \text{FeesPaid}$$
  The system strictly validates monetary figures and never trusts client-supplied pending balances.
- **Complete RESTful CRUD Operations:**
  - Register new hostel residents (`POST`)
  - View all registered students in a responsive table (`GET`)
  - Retrieve individual student details by ID (`GET`)
  - Update student room, name, or fee payments (`PUT`)
  - Delete resident records with confirmation dialog (`DELETE`)
- **Three Analytical Reports (Spring Data JPA Finder Methods):**
  1. **Pending Fees Report:** `findByPendingFeesGreaterThan(BigDecimal.ZERO)` — retrieves students with outstanding dues and computes the aggregate outstanding sum.
  2. **Room Occupants Report:** `findByRoomNumber(String roomNumber)` — displays all residents sharing a specific room.
  3. **Admission Date-Range Report:** `findByAdmissionDateBetween(LocalDate start, LocalDate end)` — filters admissions within a selected date interval.
- **Modern Responsive Dashboard:**
  - Real-time KPI summary cards (Total Students, Rooms Occupied, Fees Collected, Pending Dues).
  - Live table search and filtering by Room Number and Payment Status.
  - Indian Rupee ($\text{₹}$) formatting across all monetary figures.
  - Zero heavy frontend frameworks (Pure HTML5, Bootstrap 5, and Vanilla JS Fetch API).

---

## 2. Technology Stack

| Component | Technology | Version | Description |
|-----------|------------|---------|-------------|
| **Backend Framework** | Spring Boot | 3.3.5 | Modern enterprise Java framework |
| **Language** | Java | 17 (or 21 LTS) | Modern LTS Java standard |
| **Data Access** | Spring Data JPA / Hibernate | 3.3.5 | ORM and persistent data repository |
| **Validation** | Jakarta Bean Validation | 3.0+ | Server-side input constraints |
| **Database** | MySQL | 8.0+ | Relational database engine |
| **JDBC Driver** | MySQL Connector/J | 8.3+ | Type 4 MySQL JDBC driver |
| **Frontend UI** | HTML5, CSS3, Bootstrap 5 | 5.3.3 | Responsive administrative dashboard |
| **Frontend Scripting** | Vanilla JavaScript (Fetch API) | ES6+ | Asynchronous client-server communication |
| **Icons** | Bootstrap Icons | 1.11.3 | UI iconography |
| **Build & Dependency Tool** | Apache Maven | 3.8+ | Dependency management and build lifecycle |
| **Testing** | JUnit 5 & Mockito | 5.10+ | Automated unit and integration testing |

---

## 3. Project Structure

```
hostel-management-system/
├── pom.xml                                   <- Maven project build file & dependencies
├── README.md                                 <- Complete setup, execution & guide
├── .gitignore                                <- Clean git ignore rules
├── database/
│   └── hostel_management.sql                 <- MySQL database & sample data script
├── docs/
│   ├── project-report.md                     <- Complete academic project report
│   ├── api-documentation.md                  <- Full REST API technical specification
│   ├── test-cases.md                         <- Formal test cases & execution plan
│   └── screenshots/                          <- Directory to store output snapshots
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/example/hostel/
│   │   │       ├── HostelManagementApplication.java  <- Spring Boot main starter
│   │   │       ├── controller/
│   │   │       │   └── HostelController.java         <- Layer 1: REST API Controller
│   │   │       ├── service/
│   │   │       │   ├── HostelService.java            <- Layer 2: Service Interface
│   │   │       │   └── HostelServiceImpl.java        <- Layer 2: Service Implementation
│   │   │       ├── repository/
│   │   │       │   └── HostelRepository.java         <- Layer 3: Spring Data JPA Repo
│   │   │       ├── entity/
│   │   │       │   └── HostelStudent.java            <- Layer 4: JPA Entity Model
│   │   │       ├── dto/
│   │   │       │   ├── HostelStudentDTO.java         <- Transfer DTO with Bean Validation
│   │   │       │   ├── PendingFeesReportDTO.java     <- Report Aggregation DTO
│   │   │       │   └── ErrorResponse.java            <- Standardized Error DTO
│   │   │       ├── exception/
│   │   │       │   ├── ResourceNotFoundException.java
│   │   │       │   ├── InvalidDataException.java
│   │   │       │   └── GlobalExceptionHandler.java   <- Centralized Exception Handler
│   │   │       └── config/
│   │   │           └── DataInitializer.java          <- Seeds 12 realistic records
│   │   └── resources/
│   │       ├── application.properties                <- MySQL configuration & flags
│   │       ├── application-test.properties           <- H2 in-memory test configuration
│   │       └── static/                               <- Pure Frontend (Zero Node.js)
│   │           ├── index.html                        <- Dashboard UI
│   │           ├── css/
│   │           │   └── style.css                     <- Custom dashboard styling
│   │           └── js/
│   │               └── app.js                        <- Pure Vanilla JS Fetch API
│   └── test/
│       └── java/
│           └── com/example/hostel/
│               ├── controller/
│               │   └── HostelControllerTest.java     <- WebMvc mock API tests
│               └── service/
│                   └── HostelServiceTest.java        <- Service & business logic tests
```

---

## 4. Prerequisites

Before running the project, ensure you have installed:
1. **Java Development Kit (JDK 17 or 21):**
   - Verify by running in terminal: `java -version`
2. **Apache Maven (3.8+):**
   - Verify by running: `mvn -version`
   - *(Note: Eclipse and IntelliJ include an embedded Maven runtime automatically).*
3. **MySQL Server (8.0+):**
   - Verify MySQL is running on port `3306`.
4. **IDE of your choice:**
   - Eclipse IDE for Enterprise Java and Web Developers / Spring Tool Suite (STS)
   - OR IntelliJ IDEA / VS Code.

---

## 5. MySQL Database Setup

### Step 5.1: Start MySQL Server
Make sure your MySQL service is started (via MySQL Workbench, Windows Services, or command line).

### Step 5.2: Create Database and Run Script
Open **MySQL Workbench** or MySQL Command Line Client and execute the provided SQL script:
```sql
SOURCE C:/Users/dell/.gemini/antigravity/scratch/hostel-management-system/database/hostel_management.sql;
```
*Alternatively, copy and paste the contents of `database/hostel_management.sql` directly into a MySQL Workbench query tab and execute it.*

The script will:
- Create the database `hostel_management`
- Create the table `HostelStudents` with all column constraints
- Insert 12 sample student records with diverse scenarios (paid, unpaid, partial, shared rooms)

### Step 5.3: Configure Database Credentials in `application.properties`
Open `src/main/resources/application.properties` and verify your MySQL credentials:
```properties
spring.datasource.url=${DB_URL:jdbc:mysql://localhost:3306/hostel_management?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC}
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD:your_mysql_password}
```
> **Security Tip:** If your MySQL `root` user has a password (e.g. `root123`), replace `${DB_PASSWORD:}` with your password or set the environment variable `DB_PASSWORD=root123`.

---

## 6. How to Run in Eclipse IDE / Spring Tool Suite (STS)

Follow these exact steps to import and run the project in **Eclipse / STS**:

1. **Launch Eclipse / STS.**
2. **Import the Project:**
   - Click **File** → **Import...**
   - In the Import wizard, expand **Maven** and select **Existing Maven Projects**. Click **Next**.
   - In **Root Directory**, browse to:
     `C:\Users\dell\.gemini\antigravity\scratch\hostel-management-system`
   - Ensure `pom.xml` is checked in the Projects list.
   - Click **Finish**. Eclipse will import the project and automatically download required dependencies.
3. **Set Java 17 Compatibility (if needed):**
   - Right-click the project folder `hostel-management-system` → **Properties**.
   - Navigate to **Java Build Path** → **Libraries** tab.
   - Verify that **JRE System Library [JavaSE-17]** (or 21) is selected.
   - Navigate to **Java Compiler** and ensure Compiler compliance level is set to `17`. Click **Apply and Close**.
4. **Update Maven Project:**
   - Right-click project → **Maven** → **Update Project...** (or press `Alt + F5`).
   - Check **Force Update of Snapshots/Releases** and click **OK**.
5. **Run the Application:**
   - In the Project Explorer, expand `src/main/java` → `com.example.hostel`.
   - Right-click `HostelManagementApplication.java`.
   - Select **Run As** → **Spring Boot App** *(or **Run As** → **Java Application**)*.
6. **Verify Startup:**
   - Observe the Eclipse **Console** view.
   - You will see the Spring Boot banner followed by:
     ```
     Started HostelManagementApplication in X.XXX seconds (process running for X.XXX)
     ```
   - Tomcat will initialize on port **8080**.

---

## 7. How to Run from Command Line / Terminal

You can also run the project directly from any terminal (PowerShell, Command Prompt, or Bash):

```bash
cd "C:\Users\dell\.gemini\antigravity\scratch\hostel-management-system"

# Run tests
mvn test

# Run the Spring Boot application
mvn spring-boot:run
```

---

## 8. Accessing the Application

Once Spring Boot has started:
- **Frontend Dashboard:** [http://localhost:8080/](http://localhost:8080/)
- **API Base URL:** [http://localhost:8080/api/v1/hostel-students](http://localhost:8080/api/v1/hostel-students)

Open your web browser and navigate to `http://localhost:8080/`. You will see the complete, interactive Hostel Management System dashboard.

---

## 9. REST API Endpoints Overview

| Method | Endpoint | Description | Status Code |
|--------|----------|-------------|-------------|
| `POST` | `/api/v1/hostel-students` | Register a new hostel resident | `201 Created` |
| `GET` | `/api/v1/hostel-students` | Retrieve all hostel residents | `200 OK` |
| `GET` | `/api/v1/hostel-students/{id}` | Retrieve single student by ID | `200 OK` / `404` |
| `PUT` | `/api/v1/hostel-students/{id}` | Update existing student record | `200 OK` / `404` |
| `DELETE` | `/api/v1/hostel-students/{id}` | Delete student record | `204 No Content` / `404` |
| `GET` | `/api/v1/hostel-students/reports/pending-fees` | Students with pending fees & total balance | `200 OK` |
| `GET` | `/api/v1/hostel-students/reports/room?roomNo=A101` | Room occupants report | `200 OK` |
| `GET` | `/api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31` | Admissions in date range | `200 OK` |

Detailed sample payloads, cURL commands, and JSON schemas are available in [docs/api-documentation.md](file:///C:/Users/dell/.gemini/antigravity/scratch/hostel-management-system/docs/api-documentation.md).

---

## 10. Automated Testing

The project includes unit and integration tests using **JUnit 5** and **Mockito**:
- `HostelServiceTest.java`: Tests fee calculations, validations, room assignments, date ranges, and missing entity handling.
- `HostelControllerTest.java`: Tests Spring MockMvc endpoints, JSON parsing, validation errors, and HTTP response codes.

To execute tests:
```bash
mvn test
```

---

## 11. Screenshot Capturing Checklist

The official project submission requires capturing verifiable snapshots. Store your screenshots in the `docs/screenshots/` folder:

1. **Dashboard Overview:** Full browser window showing summary metric cards.
2. **Registration Form:** Form filled with sample student details showing real-time pending fees calculation.
3. **Student Records Table:** Table view with badges, search bar, and action buttons.
4. **Successful Registration:** Pop-up green toast message after adding a student.
5. **Edit Student:** Form in warning yellow "Editing Mode" with populated fields.
6. **Delete Confirmation Dialog:** Bootstrap modal confirming deletion of a student.
7. **Pending Fees Report:** Report tab displaying students with balance and outstanding fee banner.
8. **Room Occupants Report:** Report displaying all occupants of Room A101.
9. **Admission Date Range Report:** Report displaying students admitted in a specific month.
10. **MySQL Workbench Table:** Query `SELECT * FROM HostelStudents;` executed in Workbench.
11. **Postman API Call:** Postman showing a successful `GET /api/v1/hostel-students` request.
12. **Spring Boot Console in Eclipse:** Eclipse Console displaying application running on port 8080.

---

## 12. Troubleshooting & Common Issues

| Issue | Cause | Solution |
|-------|-------|----------|
| `CommunicationsException: Communications link failure` | MySQL Server is not running or port 3306 is blocked | Start MySQL service via Windows Services or MySQL Notifier. |
| `Access denied for user 'root'@'localhost'` | MySQL password mismatch | Update `spring.datasource.password` in `application.properties` with your actual MySQL password. |
| `Table 'hostel_management.hostelstudents' doesn't exist` | Database not initialized | Run the `database/hostel_management.sql` script in MySQL Workbench or let Hibernate create it with `ddl-auto=update`. |
| Port 8080 already in use | Another application is running on port 8080 | Change `server.port=8081` in `application.properties` and access at `http://localhost:8081/`. |
| Compilation errors in Eclipse | Java compiler not set to 17 | Right-click project → **Properties** → **Java Compiler** → Set compliance to 17 → Run Maven Update (`Alt + F5`). |

---

## 13. College Faculty Evaluation Checklist

- [x] **Project Name:** Hostel Management System
- [x] **Four-Layer Backend:** REST Controller → Service Layer → JPA Repository → MySQL Database
- [x] **Frontend Placement:** Strictly located in `src/main/resources/static/`
- [x] **Frontend Tech:** HTML5, CSS3, Bootstrap 5, Vanilla JavaScript, Fetch API (No React/Node.js)
- [x] **Database Design:** MySQL 8.x database `hostel_management`, table `HostelStudents`
- [x] **Required Columns:** `StudentID`, `StudentName`, `RoomNumber`, `AdmissionDate`, `TotalFees`, `FeesPaid`, `PendingFees`
- [x] **Auto Calculation:** `PendingFees = TotalFees - FeesPaid` calculated securely on backend
- [x] **All 8 REST Endpoints:** Implemented exactly as per official specifications
- [x] **3 Reports:** Pending Fees, Room Occupants, Admission Date Range
- [x] **Spring Data JPA Queries:** `findByPendingFeesGreaterThan`, `findByRoomNumber`, `findByAdmissionDateBetween`
- [x] **Validation:** Jakarta Bean Validation on DTO + Client-side validation + Global Exception Handler
- [x] **Sample Data:** 12 diverse sample records seeded via `DataInitializer.java` and `hostel_management.sql`
- [x] **Documentation:** Comprehensive `project-report.md`, `api-documentation.md`, and `test-cases.md`
- [x] **Eclipse IDE Readiness:** Fully standard Maven structure, ready to import and run with 1 click.

- [ ] #output

- [ ] [home page 1](https://github.com/kmshashidharashashi-ship-it/hostel-management-system/blob/main/Screenshot%202026-12-01%20140427.png?raw=true)
- [ ] [student pending fees](https://github.com/kmshashidharashashi-ship-it/hostel-management-system/blob/main/Screenshot%202026-12-01%20140448.png?raw=true)
- [ ] [hstl std reports](https://github.com/kmshashidharashashi-ship-it/hostel-management-system/blob/main/Screenshot%202026-12-01%20140619.png?raw=true)
      
<img width="1920" height="1020" alt="Screenshot 2026-12-01 140448" src="https://github.com/user-attachments/assets/87249303-1672-4f7e-a1b3-1ecf664f2867" />
<img width="1920" height="1020" alt="Screenshot 2026-12-01 140619" src="https://github.com/user-attachments/assets/66fd3e7d-5632-4d34-8546-562b3269bfbc" />
<img width="1920" height="1020" alt="Screenshot 2026-12-01 140427" src="https://github.com/user-attachments/assets/1016f79f-0af4-413d-8d9a-4eba9c24ec3f" />
