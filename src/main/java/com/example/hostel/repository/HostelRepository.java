package com.example.hostel.repository;

import com.example.hostel.entity.HostelStudent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * Spring Data JPA Repository for HostelStudent entity.
 * Provides standard CRUD and specified custom finder methods for reports.
 */
@Repository
public interface HostelRepository extends JpaRepository<HostelStudent, Integer> {

    /**
     * Finds students with pending fees greater than the specified amount (e.g. BigDecimal.ZERO).
     * Used for Pending Fees Report.
     *
     * @param amount Minimum threshold for pending fees
     * @return List of matching HostelStudent entities
     */
    List<HostelStudent> findByPendingFeesGreaterThan(BigDecimal amount);

    /**
     * Finds students occupying a specific room number.
     * Used for Room Occupants Report.
     *
     * @param roomNumber The room number identifier (e.g. A101, B202)
     * @return List of matching HostelStudent entities
     */
    List<HostelStudent> findByRoomNumber(String roomNumber);

    /**
     * Finds students whose admission date falls within the specified range (inclusive).
     * Used for Admission Date-Range Report.
     *
     * @param start Beginning date of range
     * @param end Ending date of range
     * @return List of matching HostelStudent entities
     */
    List<HostelStudent> findByAdmissionDateBetween(LocalDate start, LocalDate end);
}
