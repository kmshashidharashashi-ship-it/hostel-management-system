package com.example.hostel.service;

import com.example.hostel.dto.HostelStudentDTO;
import com.example.hostel.dto.PendingFeesReportDTO;
import com.example.hostel.entity.HostelStudent;
import com.example.hostel.exception.InvalidDataException;
import com.example.hostel.exception.ResourceNotFoundException;
import com.example.hostel.repository.HostelRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

/**
 * Unit tests for HostelServiceImpl verifying business logic, calculations,
 * validations, and reports.
 */
@ExtendWith(MockitoExtension.class)
public class HostelServiceTest {

    @Mock
    private HostelRepository hostelRepository;

    @InjectMocks
    private HostelServiceImpl hostelService;

    private HostelStudent sampleStudent1;
    private HostelStudent sampleStudent2;
    private HostelStudentDTO sampleDTO;

    @BeforeEach
    void setUp() {
        sampleStudent1 = new HostelStudent(1, "Rahul Kumar", "A101", LocalDate.of(2026, 6, 15),
                new BigDecimal("50000.00"), new BigDecimal("30000.00"), new BigDecimal("20000.00"));

        sampleStudent2 = new HostelStudent(2, "Ananya Sharma", "A101", LocalDate.of(2026, 6, 16),
                new BigDecimal("50000.00"), new BigDecimal("50000.00"), new BigDecimal("0.00"));

        sampleDTO = new HostelStudentDTO("Rahul Kumar", "A101", LocalDate.of(2026, 6, 15),
                new BigDecimal("50000.00"), new BigDecimal("30000.00"));
    }

    @Test
    @DisplayName("Should successfully add student and auto-calculate pending fees")
    void testAddStudent_Success() {
        when(hostelRepository.save(any(HostelStudent.class))).thenReturn(sampleStudent1);

        HostelStudentDTO result = hostelService.addStudent(sampleDTO);

        assertNotNull(result);
        assertEquals("Rahul Kumar", result.getStudentName());
        assertEquals("A101", result.getRoomNumber());
        assertEquals(new BigDecimal("20000.00"), result.getPendingFees());
        verify(hostelRepository, times(1)).save(any(HostelStudent.class));
    }

    @Test
    @DisplayName("Should reject adding student when fees paid exceeds total fees")
    void testAddStudent_FeesPaidExceedsTotalFees_ThrowsException() {
        sampleDTO.setTotalFees(new BigDecimal("30000.00"));
        sampleDTO.setFeesPaid(new BigDecimal("50000.00"));

        InvalidDataException exception = assertThrows(InvalidDataException.class, () -> {
            hostelService.addStudent(sampleDTO);
        });

        assertTrue(exception.getMessage().contains("cannot exceed total fees"));
        verify(hostelRepository, never()).save(any(HostelStudent.class));
    }

    @Test
    @DisplayName("Should retrieve all hostel students")
    void testGetAllStudents() {
        when(hostelRepository.findAll()).thenReturn(Arrays.asList(sampleStudent1, sampleStudent2));

        List<HostelStudentDTO> students = hostelService.getAllStudents();

        assertEquals(2, students.size());
        assertEquals("Rahul Kumar", students.get(0).getStudentName());
        assertEquals("Ananya Sharma", students.get(1).getStudentName());
        verify(hostelRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should retrieve student by ID successfully")
    void testGetStudentById_Success() {
        when(hostelRepository.findById(1)).thenReturn(Optional.of(sampleStudent1));

        HostelStudentDTO result = hostelService.getStudentById(1);

        assertNotNull(result);
        assertEquals(1, result.getStudentId());
        assertEquals("Rahul Kumar", result.getStudentName());
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when student ID does not exist")
    void testGetStudentById_NotFound_ThrowsException() {
        when(hostelRepository.findById(999)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class, () -> {
            hostelService.getStudentById(999);
        });
    }

    @Test
    @DisplayName("Should update existing student and recalculate pending fees")
    void testUpdateStudent_Success() {
        when(hostelRepository.findById(1)).thenReturn(Optional.of(sampleStudent1));
        when(hostelRepository.save(any(HostelStudent.class))).thenReturn(sampleStudent1);

        HostelStudentDTO updateDTO = new HostelStudentDTO("Rahul Kumar Updated", "A102",
                LocalDate.of(2026, 6, 15), new BigDecimal("60000.00"), new BigDecimal("40000.00"));

        HostelStudentDTO result = hostelService.updateStudent(1, updateDTO);

        assertNotNull(result);
        verify(hostelRepository, times(1)).save(any(HostelStudent.class));
    }

    @Test
    @DisplayName("Should delete student when ID exists")
    void testDeleteStudent_Success() {
        when(hostelRepository.existsById(1)).thenReturn(true);
        doNothing().when(hostelRepository).deleteById(1);

        assertDoesNotThrow(() -> hostelService.deleteStudent(1));
        verify(hostelRepository, times(1)).deleteById(1);
    }

    @Test
    @DisplayName("Should throw ResourceNotFoundException when deleting nonexistent student")
    void testDeleteStudent_NotFound_ThrowsException() {
        when(hostelRepository.existsById(999)).thenReturn(false);

        assertThrows(ResourceNotFoundException.class, () -> {
            hostelService.deleteStudent(999);
        });
        verify(hostelRepository, never()).deleteById(anyInt());
    }

    @Test
    @DisplayName("Should generate pending fees report and calculate total pending amount correctly")
    void testGetPendingFeesReport() {
        when(hostelRepository.findByPendingFeesGreaterThan(BigDecimal.ZERO))
                .thenReturn(List.of(sampleStudent1));

        PendingFeesReportDTO report = hostelService.getPendingFeesReport();

        assertNotNull(report);
        assertEquals(1, report.getTotalStudentsWithPendingFees());
        assertEquals(new BigDecimal("20000.00"), report.getTotalPendingFees());
        assertEquals(1, report.getStudents().size());
        assertEquals("Rahul Kumar", report.getStudents().get(0).getStudentName());
        verify(hostelRepository, times(1)).findByPendingFeesGreaterThan(BigDecimal.ZERO);
    }

    @Test
    @DisplayName("Should retrieve multiple students in the same room")
    void testGetStudentsByRoom() {
        when(hostelRepository.findByRoomNumber("A101")).thenReturn(Arrays.asList(sampleStudent1, sampleStudent2));

        List<HostelStudentDTO> occupants = hostelService.getStudentsByRoom("A101");

        assertEquals(2, occupants.size());
        assertEquals("A101", occupants.get(0).getRoomNumber());
        assertEquals("A101", occupants.get(1).getRoomNumber());
        verify(hostelRepository, times(1)).findByRoomNumber("A101");
    }

    @Test
    @DisplayName("Should retrieve students by admission date range")
    void testGetStudentsByAdmissionDateRange() {
        LocalDate start = LocalDate.of(2026, 6, 1);
        LocalDate end = LocalDate.of(2026, 6, 30);
        when(hostelRepository.findByAdmissionDateBetween(start, end))
                .thenReturn(Arrays.asList(sampleStudent1, sampleStudent2));

        List<HostelStudentDTO> results = hostelService.getStudentsByAdmissionDateRange(start, end);

        assertEquals(2, results.size());
        verify(hostelRepository, times(1)).findByAdmissionDateBetween(start, end);
    }

    @Test
    @DisplayName("Should throw InvalidDataException if start date is after end date in report")
    void testGetStudentsByAdmissionDateRange_InvalidDates_ThrowsException() {
        LocalDate start = LocalDate.of(2026, 7, 1);
        LocalDate end = LocalDate.of(2026, 6, 1);

        InvalidDataException exception = assertThrows(InvalidDataException.class, () -> {
            hostelService.getStudentsByAdmissionDateRange(start, end);
        });

        assertTrue(exception.getMessage().contains("Start date cannot be after end date"));
    }
}
