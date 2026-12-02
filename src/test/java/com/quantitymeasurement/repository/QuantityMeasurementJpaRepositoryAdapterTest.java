/*
 * Class Name  : QuantityMeasurementJpaRepositoryAdapterTest
 * Description : Tests adaptation of QuantityMeasurementJpaRepository to IQuantityMeasurementRepository.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.junit.jupiter.api.Test;

import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementJpaRepositoryAdapterTest {

    // Verifies save, findAll, findById (including missing ID -> null), and clear adapter behavior.
    @Test
    void testAdaptsJpaRepositoryMethods() {
        Map<String, QuantityMeasurementEntity> storage = new LinkedHashMap<>();

        QuantityMeasurementJpaRepository jpaRepository = (QuantityMeasurementJpaRepository) Proxy.newProxyInstance(
                QuantityMeasurementJpaRepository.class.getClassLoader(),
                new Class<?>[]{QuantityMeasurementJpaRepository.class},
                (proxy, method, args) -> switch (method.getName()) {
                    case "save" -> {
                        QuantityMeasurementEntity e = (QuantityMeasurementEntity) args[0];
                        storage.put(e.getId(), e);
                        yield e;
                    }
                    case "findAll" -> new ArrayList<>(storage.values());
                    case "findById" -> Optional.ofNullable(storage.get((String) args[0]));
                    case "deleteAll" -> {
                        storage.clear();
                        yield null;
                    }
                    default -> null;
                }
        );

        QuantityMeasurementJpaRepositoryAdapter adapter =
                new QuantityMeasurementJpaRepositoryAdapter(jpaRepository);

        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(5.0, "FEET");
        adapter.save(entity);

        List<QuantityMeasurementEntity> all = adapter.findAll();
        assertEquals(1, all.size());
        assertSame(entity, all.get(0));

        assertSame(entity, adapter.findById(entity.getId()));
        assertNull(adapter.findById("missing"));

        adapter.clear();
        assertTrue(adapter.findAll().isEmpty());
    }
}
