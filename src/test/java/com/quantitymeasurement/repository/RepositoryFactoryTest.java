
/*
 * Class Name  : RepositoryFactoryTest
 * Description : Tests repository selection using RepositoryFactory.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement.repository;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryFactoryTest {

    // Verifies CACHE type selects the singleton QuantityMeasurementCacheRepository.
    @Test
    void testCacheRepositorySelection() {

        IQuantityMeasurementRepository repository =
                RepositoryFactory.createRepository("CACHE", null);

        assertNotNull(repository);
        assertInstanceOf(
                QuantityMeasurementCacheRepository.class, repository);

        assertSame(
                QuantityMeasurementCacheRepository.getInstance(),
                repository);
    }

    // Verifies repository type matching trims whitespace and ignores case.
    @Test
    void testCacheSelectionIsCaseInsensitive() {

        IQuantityMeasurementRepository repository =
                RepositoryFactory.createRepository(" cache ", null);

        assertSame(
                QuantityMeasurementCacheRepository.getInstance(),
                repository);
    }

    // Verifies DATABASE type constructs QuantityMeasurementDatabaseRepository.
    @Test
    void testDatabaseRepositorySelection() {

        DriverManagerDataSource dataSource =
                new DriverManagerDataSource();

        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl(
                "jdbc:h2:mem:factory_test;DB_CLOSE_DELAY=-1");
        dataSource.setUsername("sa");
        dataSource.setPassword("");

        IQuantityMeasurementRepository repository =
                RepositoryFactory.createRepository(
                        "DATABASE", dataSource);

        assertNotNull(repository);
        assertInstanceOf(
                QuantityMeasurementDatabaseRepository.class,
                repository);
    }

    // Verifies null repository type throws IllegalArgumentException.
    @Test
    void testNullRepositoryType() {

        assertThrows(
                IllegalArgumentException.class,
                () -> RepositoryFactory.createRepository(null, null));
    }

    // Verifies blank repository type throws IllegalArgumentException.
    @Test
    void testEmptyRepositoryType() {

        assertThrows(
                IllegalArgumentException.class,
                () -> RepositoryFactory.createRepository(" ", null));
    }

    // Verifies unknown repository type throws IllegalArgumentException.
    @Test
    void testUnsupportedRepositoryType() {

        assertThrows(
                IllegalArgumentException.class,
                () -> RepositoryFactory.createRepository("INVALID", null));
    }

    // Verifies DATABASE selection rejects a null DataSource.
    @Test
    void testDatabaseSelectionWithNullDataSource() {

        assertThrows(
                NullPointerException.class,
                () -> RepositoryFactory.createRepository(
                        "DATABASE", null));
    }
}
