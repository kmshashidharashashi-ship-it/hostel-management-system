package com.example.hostel.controller;

import com.example.hostel.dto.HostelStudentDTO;
import com.example.hostel.dto.PendingFeesReportDTO;
import com.example.hostel.service.HostelService;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

/**
 * REST Controller exposing endpoints for Hostel Student Management
 * and analytical reports.
 * Base Resource URI: /api/v1/hostel-students
 */
@RestController
@RequestMapping("/api/v1/hostel-students")
@CrossOrigin(origins = "*") // Allows local development and cross-origin tools like Postman / local HTML
public class HostelController {

    private final HostelService hostelService;

    public HostelController(HostelService hostelService) {
        this.hostelService = hostelService;
    }

    /**
     * Endpoint A: Add Hostel Student
     * HTTP Method: POST
     * Path: /api/v1/hostel-students
     * Status: 201 Created
     */
    @PostMapping
    public ResponseEntity<HostelStudentDTO> addStudent(@Valid @RequestBody HostelStudentDTO studentDTO) {
        HostelStudentDTO createdStudent = hostelService.addStudent(studentDTO);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
    }

    /**
     * Endpoint B: Display All Hostel Students
     * HTTP Method: GET
     * Path: /api/v1/hostel-students
     * Status: 200 OK
     */
    @GetMapping
    public ResponseEntity<List<HostelStudentDTO>> getAllStudents() {
        List<HostelStudentDTO> students = hostelService.getAllStudents();
        return ResponseEntity.ok(students);
    }

    /**
     * Endpoint C: Retrieve Hostel Student by ID
     * HTTP Method: GET
     * Path: /api/v1/hostel-students/{id}
     * Status: 200 OK
     */
    @GetMapping("/{id}")
    public ResponseEntity<HostelStudentDTO> getStudentById(@PathVariable("id") Integer id) {
        HostelStudentDTO student = hostelService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    /**
     * Endpoint D: Update Hostel Student
     * HTTP Method: PUT
     * Path: /api/v1/hostel-students/{id}
     * Status: 200 OK
     */
    @PutMapping("/{id}")
    public ResponseEntity<HostelStudentDTO> updateStudent(
            @PathVariable("id") Integer id,
            @Valid @RequestBody HostelStudentDTO studentDTO) {
        HostelStudentDTO updatedStudent = hostelService.updateStudent(id, studentDTO);
        return ResponseEntity.ok(updatedStudent);
    }

    /**
     * Endpoint E: Delete Hostel Student
     * HTTP Method: DELETE
     * Path: /api/v1/hostel-students/{id}
     * Status: 204 No Content
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable("id") Integer id) {
        hostelService.deleteStudent(id);
        return ResponseEntity.noContent().build();
    }

    /**
     * Endpoint F: Pending Fees Report
     * HTTP Method: GET
     * Path: /api/v1/hostel-students/reports/pending-fees
     * Status: 200 OK
     */
    @GetMapping("/reports/pending-fees")
    public ResponseEntity<PendingFeesReportDTO> getPendingFeesReport() {
        PendingFeesReportDTO report = hostelService.getPendingFeesReport();
        return ResponseEntity.ok(report);
    }

    /**
     * Endpoint G: Room Occupants Report
     * HTTP Method: GET
     * Path: /api/v1/hostel-students/reports/room?roomNo=A101
     * Status: 200 OK
     */
    @GetMapping("/reports/room")
    public ResponseEntity<List<HostelStudentDTO>> getStudentsByRoom(
            @RequestParam("roomNo") String roomNo) {
        List<HostelStudentDTO> occupants = hostelService.getStudentsByRoom(roomNo);
        return ResponseEntity.ok(occupants);
    }

    /**
     * Endpoint H: Admission Date-Range Report
     * HTTP Method: GET
     * Path: /api/v1/hostel-students/reports/admissions?start=2026-01-01&end=2026-12-31
     * Status: 200 OK
     */
    @GetMapping("/reports/admissions")
    public ResponseEntity<List<HostelStudentDTO>> getStudentsByAdmissionDateRange(
            @RequestParam("start") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam("end") @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end) {
        List<HostelStudentDTO> students = hostelService.getStudentsByAdmissionDateRange(start, end);
        return ResponseEntity.ok(students);
    }
}
