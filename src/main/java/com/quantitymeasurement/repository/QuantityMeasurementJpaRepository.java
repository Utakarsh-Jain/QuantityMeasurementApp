/*
 * Interface Name : QuantityMeasurementJpaRepository
 * Description    : Spring Data JPA repository for QuantityMeasurementEntity records.
 * Author         : Utakarsh Jain
 * Date           : 19/11/2026
 */
package com.quantitymeasurement.repository;

import com.quantitymeasurement.entity.QuantityMeasurementEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuantityMeasurementJpaRepository
        extends JpaRepository<QuantityMeasurementEntity, String> {
}