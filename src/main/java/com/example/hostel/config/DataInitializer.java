package com.example.hostel.config;

import com.example.hostel.entity.HostelStudent;
import com.example.hostel.repository.HostelRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * Initializes MySQL database with realistic sample student records
 * on application startup if the table is currently empty and initialization is enabled.
 */
@Component
public class DataInitializer implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(DataInitializer.class);

    private final HostelRepository hostelRepository;

    @Value("${app.init-sample-data:true}")
    private boolean initSampleData;

    public DataInitializer(HostelRepository hostelRepository) {
        this.hostelRepository = hostelRepository;
    }

    @Override
    public void run(String... args) {
        if (!initSampleData) {
            logger.info("Sample data initialization is disabled via 'app.init-sample-data=false'.");
            return;
        }

        long existingCount = hostelRepository.count();
        if (existingCount > 0) {
            logger.info("Database already contains {} hostel student records. Skipping sample data initialization.", existingCount);
            return;
        }

        logger.info("Database is empty. Seeding 12 realistic hostel student records...");

        List<HostelStudent> sampleStudents = Arrays.asList(
                // Room A101 (2 roommates: 1 partially paid, 1 fully paid)
                new HostelStudent("Rahul Kumar", "A101", LocalDate.of(2026, 6, 15),
                        new BigDecimal("50000.00"), new BigDecimal("30000.00"), new BigDecimal("20000.00")),
                new HostelStudent("Ananya Sharma", "A101", LocalDate.of(2026, 6, 16),
                        new BigDecimal("50000.00"), new BigDecimal("50000.00"), new BigDecimal("0.00")),

                // Room B202 (2 roommates: 1 unpaid, 1 partially paid)
                new HostelStudent("Vikramaditya Rao", "B202", LocalDate.of(2026, 7, 1),
                        new BigDecimal("65000.00"), new BigDecimal("0.00"), new BigDecimal("65000.00")),
                new HostelStudent("Pooja Hegde", "B202", LocalDate.of(2026, 7, 3),
                        new BigDecimal("65000.00"), new BigDecimal("45000.00"), new BigDecimal("20000.00")),

                // Room G01 (Ground Floor: 1 fully paid)
                new HostelStudent("Mohammed Zeeshan", "G01", LocalDate.of(2026, 6, 20),
                        new BigDecimal("45000.00"), new BigDecimal("45000.00"), new BigDecimal("0.00")),

                // Room 101 (Numeric room: 2 roommates: 1 partially paid, 1 fully paid)
                new HostelStudent("Sneha Patel", "101", LocalDate.of(2026, 8, 10),
                        new BigDecimal("55000.00"), new BigDecimal("25000.00"), new BigDecimal("30000.00")),
                new HostelStudent("Aditya Verma", "101", LocalDate.of(2026, 8, 12),
                        new BigDecimal("55000.00"), new BigDecimal("55000.00"), new BigDecimal("0.00")),

                // Room C303 (1 partially paid)
                new HostelStudent("Kavya Natarajan", "C303", LocalDate.of(2026, 6, 25),
                        new BigDecimal("60000.00"), new BigDecimal("35000.00"), new BigDecimal("25000.00")),

                // Room D404 (1 fully paid)
                new HostelStudent("Rohan Deshmukh", "D404", LocalDate.of(2026, 7, 15),
                        new BigDecimal("50000.00"), new BigDecimal("50000.00"), new BigDecimal("0.00")),

                // Room E505 (1 unpaid)
                new HostelStudent("Meera Nambiar", "E505", LocalDate.of(2026, 8, 1),
                        new BigDecimal("70000.00"), new BigDecimal("0.00"), new BigDecimal("70000.00")),

                // Room G02 (Ground floor: 1 partially paid)
                new HostelStudent("Siddharth Joshi", "G02", LocalDate.of(2026, 9, 5),
                        new BigDecimal("48000.00"), new BigDecimal("24000.00"), new BigDecimal("24000.00")),

                // Room B203 (1 fully paid)
                new HostelStudent("Tanvi Kulkarni", "B203", LocalDate.of(2026, 9, 10),
                        new BigDecimal("52000.00"), new BigDecimal("52000.00"), new BigDecimal("0.00"))
        );

        hostelRepository.saveAll(sampleStudents);
        logger.info("Successfully seeded {} sample student records into MySQL database.", sampleStudents.size());
    }
}
