package com.example.hostel.service;

import com.example.hostel.dto.HostelStudentDTO;
import com.example.hostel.dto.PendingFeesReportDTO;
import com.example.hostel.entity.HostelStudent;
import com.example.hostel.exception.InvalidDataException;
import com.example.hostel.exception.ResourceNotFoundException;
import com.example.hostel.repository.HostelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for managing hostel residents, room allocation,
 * and fee calculations.
 */
@Service
@Transactional
public class HostelServiceImpl implements HostelService {

    private final HostelRepository hostelRepository;

    public HostelServiceImpl(HostelRepository hostelRepository) {
        this.hostelRepository = hostelRepository;
    }

    @Override
    public HostelStudentDTO addStudent(HostelStudentDTO studentDTO) {
        // Business Rule: Validate monetary values
        validateFees(studentDTO.getTotalFees(), studentDTO.getFeesPaid());

        // Business Rule: PendingFees must be calculated on backend (PendingFees = TotalFees - FeesPaid)
        BigDecimal pendingFees = studentDTO.getTotalFees().subtract(studentDTO.getFeesPaid());

        HostelStudent student = toEntity(studentDTO);
        student.setPendingFees(pendingFees);

        HostelStudent savedStudent = hostelRepository.save(student);
        return toDTO(savedStudent);
    }

    @Override
    @Transactional(readOnly = true)
    public List<HostelStudentDTO> getAllStudents() {
        return hostelRepository.findAll().stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public HostelStudentDTO getStudentById(Integer id) {
        HostelStudent student = hostelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hostel Student", "StudentID", id));
        return toDTO(student);
    }

    @Override
    public HostelStudentDTO updateStudent(Integer id, HostelStudentDTO studentDTO) {
        HostelStudent existing = hostelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hostel Student", "StudentID", id));

        // Business Rule: Validate monetary values
        validateFees(studentDTO.getTotalFees(), studentDTO.getFeesPaid());

        // Business Rule: Recalculate pending fees
        BigDecimal pendingFees = studentDTO.getTotalFees().subtract(studentDTO.getFeesPaid());

        existing.setStudentName(studentDTO.getStudentName().trim());
        existing.setRoomNumber(studentDTO.getRoomNumber().trim());
        existing.setAdmissionDate(studentDTO.getAdmissionDate());
        existing.setTotalFees(studentDTO.getTotalFees());
        existing.setFeesPaid(studentDTO.getFeesPaid());
        existing.setPendingFees(pendingFees);

        HostelStudent updated = hostelRepository.save(existing);
        return toDTO(updated);
    }

    @Override
    public void deleteStudent(Integer id) {
        if (!hostelRepository.existsById(id)) {
            throw new ResourceNotFoundException("Hostel Student", "StudentID", id);
        }
        hostelRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public PendingFeesReportDTO getPendingFeesReport() {
        // Retrieve students whose PendingFees is greater than zero using required query method
        List<HostelStudent> studentsWithPendingFees = hostelRepository.findByPendingFeesGreaterThan(BigDecimal.ZERO);

        List<HostelStudentDTO> dtos = studentsWithPendingFees.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        // Calculate total pending fee amount across returned students from actual database results
        BigDecimal totalPendingAmount = studentsWithPendingFees.stream()
                .map(HostelStudent::getPendingFees)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new PendingFeesReportDTO(dtos, totalPendingAmount, dtos.size());
    }

    @Override
    @Transactional(readOnly = true)
    public List<HostelStudentDTO> getStudentsByRoom(String roomNumber) {
        if (roomNumber == null || roomNumber.trim().isEmpty()) {
            throw new InvalidDataException("Room number must not be empty.");
        }

        List<HostelStudent> occupants = hostelRepository.findByRoomNumber(roomNumber.trim());
        return occupants.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<HostelStudentDTO> getStudentsByAdmissionDateRange(LocalDate start, LocalDate end) {
        if (start == null || end == null) {
            throw new InvalidDataException("Both start and end dates must be provided.");
        }
        if (start.isAfter(end)) {
            throw new InvalidDataException("Start date cannot be after end date.");
        }

        List<HostelStudent> students = hostelRepository.findByAdmissionDateBetween(start, end);
        return students.stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    // Helper: Validate fee business rules
    private void validateFees(BigDecimal totalFees, BigDecimal feesPaid) {
        if (totalFees == null || totalFees.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidDataException("Total fees must be non-negative.");
        }
        if (feesPaid == null || feesPaid.compareTo(BigDecimal.ZERO) < 0) {
            throw new InvalidDataException("Fees paid must be non-negative.");
        }
        if (feesPaid.compareTo(totalFees) > 0) {
            throw new InvalidDataException("Fees paid (" + feesPaid + ") cannot exceed total fees (" + totalFees + ").");
        }
    }

    // Conversion: Entity -> DTO
    private HostelStudentDTO toDTO(HostelStudent entity) {
        if (entity == null) return null;
        return new HostelStudentDTO(
                entity.getStudentId(),
                entity.getStudentName(),
                entity.getRoomNumber(),
                entity.getAdmissionDate(),
                entity.getTotalFees(),
                entity.getFeesPaid(),
                entity.getPendingFees()
        );
    }

    // Conversion: DTO -> Entity
    private HostelStudent toEntity(HostelStudentDTO dto) {
        if (dto == null) return null;
        HostelStudent entity = new HostelStudent();
        entity.setStudentId(dto.getStudentId());
        entity.setStudentName(dto.getStudentName() != null ? dto.getStudentName().trim() : null);
        entity.setRoomNumber(dto.getRoomNumber() != null ? dto.getRoomNumber().trim() : null);
        entity.setAdmissionDate(dto.getAdmissionDate());
        entity.setTotalFees(dto.getTotalFees());
        entity.setFeesPaid(dto.getFeesPaid());
        entity.setPendingFees(dto.getPendingFees());
        return entity;
    }
}
