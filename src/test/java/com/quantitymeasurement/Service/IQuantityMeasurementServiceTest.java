/*
 * Class Name  : IQuantityMeasurementServiceTest
 * Description : Tests the IQuantityMeasurementService contract operations
 *               using an in-memory repository stub.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.service;

import com.quantitymeasurement.dto.QuantityDTO;
import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import com.quantitymeasurement.repository.IQuantityMeasurementRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class IQuantityMeasurementServiceTest {

    private IQuantityMeasurementService service;

    // Initializes the service implementation with an in-memory repository before each test.
    @BeforeEach
    void setUp() {
        IQuantityMeasurementRepository inMemoryRepo = new IQuantityMeasurementRepository() {
            private final List<QuantityMeasurementEntity> records = new ArrayList<>();

            @Override
            public void save(QuantityMeasurementEntity entity) {
                records.add(entity);
            }

            @Override
            public List<QuantityMeasurementEntity> findAll() {
                return new ArrayList<>(records);
            }

            @Override
            public QuantityMeasurementEntity findById(String id) {
                return records.stream()
                        .filter(e -> e.getId().equals(id))
                        .findFirst()
                        .orElse(null);
            }

            @Override
            public void clear() {
                records.clear();
            }
        };

        service = new QuantityMeasurementServiceImpl(inMemoryRepo);
    }

    // Verifies convert, compare, calculate, getAllMeasurements, and getMeasurementById methods.
    @Test
    void testServiceContractOperations() {
        QuantityMeasurementEntity converted =
                service.convert(new QuantityDTO(2.0, "FEET"), "INCHES");
        assertEquals(24.0, converted.getResult(), 1e-6);
        assertEquals("INCHES", converted.getResultUnit());

        QuantityMeasurementEntity compared =
                service.compare(new QuantityDTO(1.0, "FEET"), new QuantityDTO(12.0, "INCHES"));
        assertEquals(1.0, compared.getResult(), 1e-6);

        QuantityMeasurementEntity added =
                service.calculate(new QuantityDTO(1.0, "FEET"), new QuantityDTO(12.0, "INCHES"), "ADD");
        assertEquals(2.0, added.getResult(), 1e-6);

        List<QuantityMeasurementEntity> history = service.getAllMeasurements();
        assertEquals(3, history.size());

        QuantityMeasurementEntity byId = service.getMeasurementById(converted.getId());
        assertNotNull(byId);
        assertEquals(converted.getId(), byId.getId());
    }
}
