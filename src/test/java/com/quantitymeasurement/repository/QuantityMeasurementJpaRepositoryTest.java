/*
 * Class Name  : QuantityMeasurementJpaRepositoryTest
 * Description : Tests Spring Data JPA CRUD operations on QuantityMeasurementEntity.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class QuantityMeasurementJpaRepositoryTest {

    @Autowired
    private QuantityMeasurementJpaRepository repository;

    // Clears existing records before each test.
    @BeforeEach
    void setUp() {
        repository.deleteAll();
    }

    // Verifies saving and retrieving an entity by ID.
    @Test
    void shouldSaveAndFindMeasurement() {
        QuantityMeasurementEntity entity =
                new QuantityMeasurementEntity(10.0, "FEET");

        QuantityMeasurementEntity saved = repository.save(entity);

        assertNotNull(saved.getId());
        assertTrue(repository.findById(saved.getId()).isPresent());
    }

    // Verifies retrieving all persisted measurement entities.
    @Test
    void shouldFindAllMeasurements() {
        repository.save(new QuantityMeasurementEntity(10.0, "FEET"));
        repository.save(new QuantityMeasurementEntity(20.0, "INCHES"));

        assertEquals(2, repository.findAll().size());
    }

    // Verifies deleting all persisted measurement entities.
    @Test
    void shouldDeleteAllMeasurements() {
        repository.save(new QuantityMeasurementEntity(10.0, "FEET"));

        repository.deleteAll();

        assertTrue(repository.findAll().isEmpty());
    }
}