package com.example.hostel.controller;

import com.example.hostel.dto.HostelStudentDTO;
import com.example.hostel.dto.PendingFeesReportDTO;
import com.example.hostel.exception.GlobalExceptionHandler;
import com.example.hostel.exception.ResourceNotFoundException;
import com.example.hostel.service.HostelService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

/**
 * Controller-layer integration tests verifying REST endpoints, status codes,
 * and JSON responses.
 */
@WebMvcTest(HostelController.class)
@Import(GlobalExceptionHandler.class)
public class HostelControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private HostelService hostelService;

    @Autowired
    private ObjectMapper objectMapper;

    private HostelStudentDTO sampleDTO;

    @BeforeEach
    void setUp() {
        sampleDTO = new HostelStudentDTO(1, "Rahul Kumar", "A101",
                LocalDate.of(2026, 6, 15), new BigDecimal("50000.00"),
                new BigDecimal("30000.00"), new BigDecimal("20000.00"));
    }

    @Test
    @DisplayName("POST /api/v1/hostel-students should return 201 Created")
    void testAddStudent_Success() throws Exception {
        when(hostelService.addStudent(any(HostelStudentDTO.class))).thenReturn(sampleDTO);

        mockMvc.perform(post("/api/v1/hostel-students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.studentName").value("Rahul Kumar"))
                .andExpect(jsonPath("$.roomNumber").value("A101"))
                .andExpect(jsonPath("$.pendingFees").value(20000.00));
    }

    @Test
    @DisplayName("POST /api/v1/hostel-students with blank name should return 400 Bad Request")
    void testAddStudent_BlankName_ReturnsBadRequest() throws Exception {
        sampleDTO.setStudentName(""); // Invalid blank name

        mockMvc.perform(post("/api/v1/hostel-students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDTO)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.validationErrors.studentName").exists());
    }

    @Test
    @DisplayName("GET /api/v1/hostel-students should return 200 OK and list")
    void testGetAllStudents_Success() throws Exception {
        when(hostelService.getAllStudents()).thenReturn(List.of(sampleDTO));

        mockMvc.perform(get("/api/v1/hostel-students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].studentName").value("Rahul Kumar"));
    }

    @Test
    @DisplayName("GET /api/v1/hostel-students/{id} should return 200 OK when found")
    void testGetStudentById_Found() throws Exception {
        when(hostelService.getStudentById(1)).thenReturn(sampleDTO);

        mockMvc.perform(get("/api/v1/hostel-students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentId").value(1))
                .andExpect(jsonPath("$.studentName").value("Rahul Kumar"));
    }

    @Test
    @DisplayName("GET /api/v1/hostel-students/{id} should return 404 Not Found when missing")
    void testGetStudentById_NotFound() throws Exception {
        when(hostelService.getStudentById(999)).thenThrow(new ResourceNotFoundException("Hostel Student", "StudentID", 999));

        mockMvc.perform(get("/api/v1/hostel-students/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    @DisplayName("PUT /api/v1/hostel-students/{id} should return 200 OK")
    void testUpdateStudent_Success() throws Exception {
        when(hostelService.updateStudent(eq(1), any(HostelStudentDTO.class))).thenReturn(sampleDTO);

        mockMvc.perform(put("/api/v1/hostel-students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(sampleDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.studentName").value("Rahul Kumar"));
    }

    @Test
    @DisplayName("DELETE /api/v1/hostel-students/{id} should return 204 No Content")
    void testDeleteStudent_Success() throws Exception {
        doNothing().when(hostelService).deleteStudent(1);

        mockMvc.perform(delete("/api/v1/hostel-students/1"))
                .andExpect(status().isNoContent())
                .andExpect(content().string(""));
    }

    @Test
    @DisplayName("DELETE /api/v1/hostel-students/{id} should return 404 if student does not exist")
    void testDeleteStudent_NotFound() throws Exception {
        doThrow(new ResourceNotFoundException("Hostel Student", "StudentID", 999))
                .when(hostelService).deleteStudent(999);

        mockMvc.perform(delete("/api/v1/hostel-students/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status").value(404));
    }

    @Test
    @DisplayName("GET /api/v1/hostel-students/reports/pending-fees should return 200 OK with total pending fees")
    void testGetPendingFeesReport() throws Exception {
        PendingFeesReportDTO report = new PendingFeesReportDTO(List.of(sampleDTO), new BigDecimal("20000.00"), 1);
        when(hostelService.getPendingFeesReport()).thenReturn(report);

        mockMvc.perform(get("/api/v1/hostel-students/reports/pending-fees"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.totalStudentsWithPendingFees").value(1))
                .andExpect(jsonPath("$.totalPendingFees").value(20000.00))
                .andExpect(jsonPath("$.students[0].studentName").value("Rahul Kumar"));
    }

    @Test
    @DisplayName("GET /api/v1/hostel-students/reports/room?roomNo=A101 should return 200 OK")
    void testGetStudentsByRoom() throws Exception {
        when(hostelService.getStudentsByRoom("A101")).thenReturn(List.of(sampleDTO));

        mockMvc.perform(get("/api/v1/hostel-students/reports/room").param("roomNo", "A101"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].roomNumber").value("A101"));
    }

    @Test
    @DisplayName("GET /api/v1/hostel-students/reports/admissions should return 200 OK")
    void testGetStudentsByAdmissionDateRange() throws Exception {
        LocalDate start = LocalDate.of(2026, 1, 1);
        LocalDate end = LocalDate.of(2026, 12, 31);
        when(hostelService.getStudentsByAdmissionDateRange(start, end)).thenReturn(List.of(sampleDTO));

        mockMvc.perform(get("/api/v1/hostel-students/reports/admissions")
                        .param("start", "2026-01-01")
                        .param("end", "2026-12-31"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(1));
    }
}
