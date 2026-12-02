/*
 * Class Name  : QuantityMeasurementDatabaseRepositoryTest
 * Description : Tests JDBC database repository operations.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementDatabaseRepositoryTest {

    private QuantityMeasurementDatabaseRepository repository;

    // Initializes a fresh in-memory H2 JDBC repository before each test.
    @BeforeEach
    void setUp() {
        DataSource dataSource = createTestDataSource();

        repository = new QuantityMeasurementDatabaseRepository(dataSource);
        repository.clear();
    }

    // Creates an isolated H2 DataSource with a unique database name.
    private DataSource createTestDataSource() {
        DriverManagerDataSource dataSource =
                new DriverManagerDataSource();

        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl(
                "jdbc:h2:mem:" + UUID.randomUUID()
                        + ";DB_CLOSE_DELAY=-1");
        dataSource.setUsername("sa");
        dataSource.setPassword("");

        return dataSource;
    }

    // Verifies saving a record and retrieving it by ID.
    @Test
    void testSaveAndFindById() {
        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(
                        10.0, "FEET", "CONVERT", 120.0, "INCHES");

        repository.save(entity);

        QuantityMeasurementEntity retrieved =
                repository.findById(entity.getId());

        assertNotNull(retrieved);
        assertEquals(entity.getId(), retrieved.getId());
        assertEquals(10.0, retrieved.getFirstValue());
        assertEquals("FEET", retrieved.getFirstUnit());
        assertEquals(120.0, retrieved.getResult());
        assertEquals("INCHES", retrieved.getResultUnit());
    }

    // Verifies findAll returns every saved measurement record.
    @Test
    void testFindAllReturnsSavedRecords() {
        QuantityMeasurementEntity first =
                new QuantityMeasurementEntity(
                        10.0, "FEET", "CONVERT", 120.0, "INCHES");

        QuantityMeasurementEntity second =
                new QuantityMeasurementEntity(
                        5.0, "KILOGRAMS", "CONVERT", 5000.0, "GRAMS");

        repository.save(first);
        repository.save(second);

        List<QuantityMeasurementEntity> records =
                repository.findAll();

        assertEquals(2, records.size());
    }

    // Verifies error records with null operand/result fields persist properly.
    @Test
    void testSaveAndRetrieveErrorRecord() {
        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(
                        10.0, "FEET", null, null,
                        "ADD", "Incompatible measurement units");

        repository.save(entity);

        QuantityMeasurementEntity retrieved =
                repository.findById(entity.getId());

        assertNotNull(retrieved);
        assertFalse(retrieved.isSuccessful());
        assertNull(retrieved.getSecondValue());
        assertEquals(
                "Incompatible measurement units",
                retrieved.getErrorMessage());
    }

    // Verifies looking up an unknown UUID returns null.
    @Test
    void testFindByIdReturnsNullForUnknownId() {
        assertNull(repository.findById(UUID.randomUUID().toString()));
    }

    // Verifies clear deletes all records from the table.
    @Test
    void testClearDeletesAllRecords() {
        repository.save(
                new QuantityMeasurementEntity(
                        10.0, "FEET", "CONVERT", 120.0, "INCHES"));

        repository.clear();

        assertTrue(repository.findAll().isEmpty());
    }

    // Verifies parameterized queries safely handle SQL-like characters in IDs.
    @Test
    void testFindByIdUsesParameterizedQuery() {
        String unusualId = "test' OR '1'='1";

        QuantityMeasurementEntity entity =
                QuantityMeasurementEntity.fromDatabase(
                        unusualId,
                        10.0, "FEET",
                        null, null,
                        "CONVERT",
                        120.0, "INCHES",
                        null);

        repository.save(entity);

        QuantityMeasurementEntity retrieved =
                repository.findById(unusualId);

        assertNotNull(retrieved);
        assertEquals(unusualId, retrieved.getId());

        assertNull(repository.findById("unknown-id"));
    }
}