
/*
 * Class Name  : QuantityMeasurementJpaRepositoryAdapter
 * Description : Adapts Spring Data JPA to the existing repository contract.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import java.util.List;

public class QuantityMeasurementJpaRepositoryAdapter
        implements IQuantityMeasurementRepository {

    private final QuantityMeasurementJpaRepository jpaRepository;

    // Injects the underlying Spring Data JPA repository.
    public QuantityMeasurementJpaRepositoryAdapter(
            QuantityMeasurementJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    // Persists a measurement entity via JPA.
    @Override
    public void save(QuantityMeasurementEntity entity) {
        jpaRepository.save(entity);
    }

    // Retrieves all measurement entities from JPA storage.
    @Override
    public List<QuantityMeasurementEntity> findAll() {
        return jpaRepository.findAll();
    }

    // Finds a measurement entity by ID, returning null if absent.
    @Override
    public QuantityMeasurementEntity findById(String id) {
        return jpaRepository.findById(id).orElse(null);
    }

    // Deletes all measurement entities from JPA storage.
    @Override
    public void clear() {
        jpaRepository.deleteAll();
    }
}
