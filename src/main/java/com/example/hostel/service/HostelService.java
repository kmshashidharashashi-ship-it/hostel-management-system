package com.example.hostel.service;

import com.example.hostel.dto.HostelStudentDTO;
import com.example.hostel.dto.PendingFeesReportDTO;

import java.time.LocalDate;
import java.util.List;

/**
 * Service interface defining business logic for the Hostel Management System.
 */
public interface HostelService {

    /**
     * Adds a new student, automatically calculating pending fees.
     *
     * @param studentDTO data for the new student
     * @return persisted student DTO
     */
    HostelStudentDTO addStudent(HostelStudentDTO studentDTO);

    /**
     * Retrieves all hostel students.
     *
     * @return list of student DTOs
     */
    List<HostelStudentDTO> getAllStudents();

    /**
     * Retrieves a student by their unique StudentID.
     *
     * @param id Student ID
     * @return found student DTO
     * @throws com.example.hostel.exception.ResourceNotFoundException if not found
     */
    HostelStudentDTO getStudentById(Integer id);

    /**
     * Updates an existing student record and recalculates pending fees.
     *
     * @param id Student ID
     * @param studentDTO updated data
     * @return updated student DTO
     * @throws com.example.hostel.exception.ResourceNotFoundException if not found
     */
    HostelStudentDTO updateStudent(Integer id, HostelStudentDTO studentDTO);

    /**
     * Deletes a student record by ID.
     *
     * @param id Student ID
     * @throws com.example.hostel.exception.ResourceNotFoundException if not found
     */
    void deleteStudent(Integer id);

    /**
     * Generates report of all students with pending fees greater than zero,
     * along with the total pending fee amount calculated from the database.
     *
     * @return report DTO with list of students and aggregated pending amount
     */
    PendingFeesReportDTO getPendingFeesReport();

    /**
     * Generates report of students occupying a specific room number.
     *
     * @param roomNumber room identifier
     * @return list of students in the room
     */
    List<HostelStudentDTO> getStudentsByRoom(String roomNumber);

    /**
     * Generates report of students admitted within a specified date range.
     *
     * @param start start of admission date range
     * @param end end of admission date range
     * @return list of students admitted between start and end dates
     */
    List<HostelStudentDTO> getStudentsByAdmissionDateRange(LocalDate start, LocalDate end);
}
