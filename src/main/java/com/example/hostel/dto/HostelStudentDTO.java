package com.example.hostel.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Data Transfer Object for transferring student information between
 * the REST Controller and the client/frontend.
 */
public class HostelStudentDTO {

    private Integer studentId;

    @NotBlank(message = "Student name is required and cannot be blank.")
    @Size(max = 100, message = "Student name cannot exceed 100 characters.")
    private String studentName;

    @NotBlank(message = "Room number is required.")
    @Size(max = 10, message = "Room number cannot exceed 10 characters.")
    @Pattern(regexp = "^[A-Za-z0-9\\-]+$", message = "Room number must be valid alphanumeric text (e.g., A101, B202, G01, 101).")
    private String roomNumber;

    @NotNull(message = "Admission date is required.")
    @PastOrPresent(message = "Admission date cannot be in the future.")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate admissionDate;

    @NotNull(message = "Total fees is required.")
    @DecimalMin(value = "0.00", inclusive = true, message = "Total fees must be non-negative.")
    private BigDecimal totalFees;

    @NotNull(message = "Fees paid is required.")
    @DecimalMin(value = "0.00", inclusive = true, message = "Fees paid must be non-negative.")
    private BigDecimal feesPaid;

    // Automatically calculated by backend: totalFees - feesPaid
    private BigDecimal pendingFees;

    public HostelStudentDTO() {
    }

    public HostelStudentDTO(Integer studentId, String studentName, String roomNumber,
                            LocalDate admissionDate, BigDecimal totalFees, BigDecimal feesPaid, BigDecimal pendingFees) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.roomNumber = roomNumber;
        this.admissionDate = admissionDate;
        this.totalFees = totalFees;
        this.feesPaid = feesPaid;
        this.pendingFees = pendingFees;
    }

    public HostelStudentDTO(String studentName, String roomNumber, LocalDate admissionDate,
                            BigDecimal totalFees, BigDecimal feesPaid) {
        this.studentName = studentName;
        this.roomNumber = roomNumber;
        this.admissionDate = admissionDate;
        this.totalFees = totalFees;
        this.feesPaid = feesPaid;
    }

    // Getters and Setters
    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(String roomNumber) {
        this.roomNumber = roomNumber;
    }

    public LocalDate getAdmissionDate() {
        return admissionDate;
    }

    public void setAdmissionDate(LocalDate admissionDate) {
        this.admissionDate = admissionDate;
    }

    public BigDecimal getTotalFees() {
        return totalFees;
    }

    public void setTotalFees(BigDecimal totalFees) {
        this.totalFees = totalFees;
    }

    public BigDecimal getFeesPaid() {
        return feesPaid;
    }

    public void setFeesPaid(BigDecimal feesPaid) {
        this.feesPaid = feesPaid;
    }

    public BigDecimal getPendingFees() {
        return pendingFees;
    }

    public void setPendingFees(BigDecimal pendingFees) {
        this.pendingFees = pendingFees;
    }

    @Override
    public String toString() {
        return "HostelStudentDTO{" +
                "studentId=" + studentId +
                ", studentName='" + studentName + '\'' +
                ", roomNumber='" + roomNumber + '\'' +
                ", admissionDate=" + admissionDate +
                ", totalFees=" + totalFees +
                ", feesPaid=" + feesPaid +
                ", pendingFees=" + pendingFees +
                '}';
    }
}
