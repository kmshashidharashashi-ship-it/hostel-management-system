package com.example.hostel.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

/**
 * Entity class representing a resident student in the hostel.
 * Maps to the 'HostelStudents' table in MySQL.
 */
@Entity
@Table(name = "HostelStudents")
public class HostelStudent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "StudentID")
    private Integer studentId;

    @NotBlank(message = "Student name is required")
    @Size(max = 100, message = "Student name cannot exceed 100 characters")
    @Column(name = "StudentName", nullable = false, length = 100)
    private String studentName;

    @NotBlank(message = "Room number is required")
    @Size(max = 10, message = "Room number cannot exceed 10 characters")
    @Column(name = "RoomNumber", nullable = false, length = 10)
    private String roomNumber;

    @NotNull(message = "Admission date is required")
    @PastOrPresent(message = "Admission date cannot be in the future")
    @Column(name = "AdmissionDate", nullable = false)
    private LocalDate admissionDate;

    @NotNull(message = "Total fees is required")
    @DecimalMin(value = "0.00", inclusive = true, message = "Total fees must be non-negative")
    @Column(name = "TotalFees", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalFees;

    @NotNull(message = "Fees paid is required")
    @DecimalMin(value = "0.00", inclusive = true, message = "Fees paid must be non-negative")
    @Column(name = "FeesPaid", nullable = false, precision = 10, scale = 2)
    private BigDecimal feesPaid;

    @NotNull(message = "Pending fees is required")
    @DecimalMin(value = "0.00", inclusive = true, message = "Pending fees must be non-negative")
    @Column(name = "PendingFees", nullable = false, precision = 10, scale = 2)
    private BigDecimal pendingFees;

    // Default No-Arg Constructor (required by JPA)
    public HostelStudent() {
    }

    // All-Args Constructor (excluding generated ID)
    public HostelStudent(String studentName, String roomNumber, LocalDate admissionDate,
                         BigDecimal totalFees, BigDecimal feesPaid, BigDecimal pendingFees) {
        this.studentName = studentName;
        this.roomNumber = roomNumber;
        this.admissionDate = admissionDate;
        this.totalFees = totalFees;
        this.feesPaid = feesPaid;
        this.pendingFees = pendingFees;
    }

    // Full Constructor including ID
    public HostelStudent(Integer studentId, String studentName, String roomNumber,
                         LocalDate admissionDate, BigDecimal totalFees, BigDecimal feesPaid, BigDecimal pendingFees) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.roomNumber = roomNumber;
        this.admissionDate = admissionDate;
        this.totalFees = totalFees;
        this.feesPaid = feesPaid;
        this.pendingFees = pendingFees;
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
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HostelStudent that = (HostelStudent) o;
        return Objects.equals(studentId, that.studentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    @Override
    public String toString() {
        return "HostelStudent{" +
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
