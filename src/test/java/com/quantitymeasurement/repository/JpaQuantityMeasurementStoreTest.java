/*
 * Class Name  : JpaQuantityMeasurementStoreTest
 * Description : Tests JpaQuantityMeasurementStore delegation to QuantityMeasurementJpaRepository.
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

class JpaQuantityMeasurementStoreTest {

    // Verifies save, findAll, findById, and deleteAll delegate properly to the JPA repository.
    @Test
    void testDelegatesAllOperationsToJpaRepository() {
        Map<String, QuantityMeasurementEntity> storage = new LinkedHashMap<>();
        List<String> invokedMethods = new ArrayList<>();

        QuantityMeasurementJpaRepository jpaRepository = (QuantityMeasurementJpaRepository) Proxy.newProxyInstance(
                QuantityMeasurementJpaRepository.class.getClassLoader(),
                new Class<?>[]{QuantityMeasurementJpaRepository.class},
                (proxy, method, args) -> {
                    invokedMethods.add(method.getName());
                    return switch (method.getName()) {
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
                    };
                }
        );

        JpaQuantityMeasurementStore store = new JpaQuantityMeasurementStore(jpaRepository);
        QuantityMeasurementEntity entity = new QuantityMeasurementEntity(3.0, "FEET");

        QuantityMeasurementEntity saved = store.save(entity);
        assertSame(entity, saved);
        assertTrue(invokedMethods.contains("save"));

        List<QuantityMeasurementEntity> all = store.findAll();
        assertEquals(1, all.size());
        assertSame(entity, all.get(0));
        assertTrue(invokedMethods.contains("findAll"));

        Optional<QuantityMeasurementEntity> found = store.findById(entity.getId());
        assertTrue(found.isPresent());
        assertSame(entity, found.get());
        assertTrue(store.findById("missing").isEmpty());

        store.deleteAll();
        assertTrue(invokedMethods.contains("deleteAll"));
        assertTrue(store.findAll().isEmpty());
    }
}
