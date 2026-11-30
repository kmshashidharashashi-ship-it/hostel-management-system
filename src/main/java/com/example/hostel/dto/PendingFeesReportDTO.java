package com.example.hostel.dto;

import java.math.BigDecimal;
import java.util.List;

/**
 * DTO for the Pending Fees Report.
 * Contains the list of students with outstanding fees and the aggregated total pending fee amount.
 */
public class PendingFeesReportDTO {

    private List<HostelStudentDTO> students;
    private BigDecimal totalPendingFees;
    private int totalStudentsWithPendingFees;

    public PendingFeesReportDTO() {
    }

    public PendingFeesReportDTO(List<HostelStudentDTO> students, BigDecimal totalPendingFees, int totalStudentsWithPendingFees) {
        this.students = students;
        this.totalPendingFees = totalPendingFees;
        this.totalStudentsWithPendingFees = totalStudentsWithPendingFees;
    }

    public List<HostelStudentDTO> getStudents() {
        return students;
    }

    public void setStudents(List<HostelStudentDTO> students) {
        this.students = students;
    }

    public BigDecimal getTotalPendingFees() {
        return totalPendingFees;
    }

    public void setTotalPendingFees(BigDecimal totalPendingFees) {
        this.totalPendingFees = totalPendingFees;
    }

    public int getTotalStudentsWithPendingFees() {
        return totalStudentsWithPendingFees;
    }

    public void setTotalStudentsWithPendingFees(int totalStudentsWithPendingFees) {
        this.totalStudentsWithPendingFees = totalStudentsWithPendingFees;
    }
}
