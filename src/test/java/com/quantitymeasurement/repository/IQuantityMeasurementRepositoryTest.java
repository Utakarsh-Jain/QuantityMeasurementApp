/*
 * Class Name  : IQuantityMeasurementRepositoryTest
 * Description : Tests the IQuantityMeasurementRepository contract operations
 *               using an isolated cache repository instance.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IQuantityMeasurementRepositoryTest {

    private Path tempFile;
    private IQuantityMeasurementRepository repository;

    // Sets up a temporary isolated repository file before each test.
    @BeforeEach
    void setUp() throws Exception {
        tempFile = Files.createTempFile("repo-contract-", ".dat");
        Files.deleteIfExists(tempFile);
        repository = QuantityMeasurementCacheRepository.createForTesting(tempFile.toString());
        repository.clear();
    }

    // Cleans up the temporary repository file after each test.
    @AfterEach
    void tearDown() throws Exception {
        if (repository != null) {
            repository.clear();
        }
        if (tempFile != null) {
            Files.deleteIfExists(tempFile);
        }
    }

    // Verifies save, findAll, findById, and clear contract methods.
    @Test
    void testRepositoryContractSaveFindAndClear() {
        QuantityMeasurementEntity first = new QuantityMeasurementEntity(1.0, "FEET", "CONVERSION", 12.0, "INCHES");
        QuantityMeasurementEntity second = new QuantityMeasurementEntity(2.0, "KILOGRAM", "CONVERSION", 2000.0, "GRAM");

        repository.save(first);
        repository.save(second);

        List<QuantityMeasurementEntity> all = repository.findAll();
        assertEquals(2, all.size());

        QuantityMeasurementEntity found = repository.findById(first.getId());
        assertNotNull(found);
        assertEquals(first.getId(), found.getId());
        assertNull(repository.findById("non-existent-id"));

        repository.clear();
        assertTrue(repository.findAll().isEmpty());
    }
}
