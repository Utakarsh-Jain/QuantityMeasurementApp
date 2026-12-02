/*
 * Class Name  : JpaQuantityMeasurementStore
 * Description : Component wrapper delegating persistence operations to the JPA repository.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class JpaQuantityMeasurementStore {

    private final QuantityMeasurementJpaRepository jpaRepository;

    // Injects the Spring Data JPA repository.
    public JpaQuantityMeasurementStore(
            QuantityMeasurementJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    // Saves a measurement entity.
    public QuantityMeasurementEntity save(QuantityMeasurementEntity entity) {
        return jpaRepository.save(entity);
    }

    // Retrieves all measurement entities.
    public List<QuantityMeasurementEntity> findAll() {
        return jpaRepository.findAll();
    }

    // Finds a measurement entity by its unique ID.
    public Optional<QuantityMeasurementEntity> findById(String id) {
        return jpaRepository.findById(id);
    }

    // Deletes all measurement entities.
    public void deleteAll() {
        jpaRepository.deleteAll();
    }
}