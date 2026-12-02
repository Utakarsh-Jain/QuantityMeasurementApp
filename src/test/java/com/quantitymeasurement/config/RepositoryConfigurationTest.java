/*
 * Class Name  : RepositoryConfigurationTest
 * Description : Tests Spring repository and service bean creation in RepositoryConfiguration.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.config;

import com.quantitymeasurement.repository.IQuantityMeasurementRepository;
import com.quantitymeasurement.repository.QuantityMeasurementCacheRepository;
import com.quantitymeasurement.repository.QuantityMeasurementDatabaseRepository;
import com.quantitymeasurement.repository.QuantityMeasurementJpaRepository;
import com.quantitymeasurement.repository.QuantityMeasurementJpaRepositoryAdapter;
import com.quantitymeasurement.service.IQuantityMeasurementService;
import com.quantitymeasurement.service.QuantityMeasurementServiceImpl;
import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.lang.reflect.Proxy;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class RepositoryConfigurationTest {

    private final RepositoryConfiguration configuration = new RepositoryConfiguration();

    // Creates an isolated in-memory H2 DataSource for JDBC repository tests.
    private DataSource createH2DataSource() {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl("jdbc:h2:mem:" + UUID.randomUUID() + ";MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1");
        dataSource.setUsername("sa");
        dataSource.setPassword("");
        return dataSource;
    }

    // Creates a lightweight proxy stub for QuantityMeasurementJpaRepository.
    private QuantityMeasurementJpaRepository stubJpaRepository() {
        return (QuantityMeasurementJpaRepository) Proxy.newProxyInstance(
                QuantityMeasurementJpaRepository.class.getClassLoader(),
                new Class<?>[]{QuantityMeasurementJpaRepository.class},
                (proxy, method, args) -> null
        );
    }

    // Creates a lightweight proxy stub for IQuantityMeasurementRepository.
    private IQuantityMeasurementRepository stubRepository() {
        return (IQuantityMeasurementRepository) Proxy.newProxyInstance(
                IQuantityMeasurementRepository.class.getClassLoader(),
                new Class<?>[]{IQuantityMeasurementRepository.class},
                (proxy, method, args) -> null
        );
    }

    // Verifies JPA repository type produces QuantityMeasurementJpaRepositoryAdapter.
    @Test
    void testCreatesJpaRepositoryAdapterByDefault() {
        DataSource dataSource = createH2DataSource();
        QuantityMeasurementJpaRepository jpaRepository = stubJpaRepository();

        IQuantityMeasurementRepository repository =
                configuration.quantityMeasurementRepository(dataSource, jpaRepository, "  jpa ");

        assertInstanceOf(QuantityMeasurementJpaRepositoryAdapter.class, repository);
    }

    // Verifies CACHE repository type produces QuantityMeasurementCacheRepository.
    @Test
    void testCreatesCacheRepository() {
        DataSource dataSource = createH2DataSource();
        QuantityMeasurementJpaRepository jpaRepository = stubJpaRepository();

        IQuantityMeasurementRepository repository =
                configuration.quantityMeasurementRepository(dataSource, jpaRepository, "CACHE");

        assertInstanceOf(QuantityMeasurementCacheRepository.class, repository);
    }

    // Verifies DATABASE repository type produces QuantityMeasurementDatabaseRepository.
    @Test
    void testCreatesDatabaseRepository() {
        DataSource dataSource = createH2DataSource();
        QuantityMeasurementJpaRepository jpaRepository = stubJpaRepository();

        IQuantityMeasurementRepository repository =
                configuration.quantityMeasurementRepository(dataSource, jpaRepository, "DATABASE");

        assertInstanceOf(QuantityMeasurementDatabaseRepository.class, repository);
    }

    // Verifies unsupported repository types throw IllegalArgumentException.
    @Test
    void testThrowsForUnsupportedRepositoryType() {
        DataSource dataSource = createH2DataSource();
        QuantityMeasurementJpaRepository jpaRepository = stubJpaRepository();

        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> configuration.quantityMeasurementRepository(dataSource, jpaRepository, "REDIS")
        );

        assertTrue(ex.getMessage().contains("Unsupported repository type"));
    }

    // Verifies service bean factory wraps the configured repository.
    @Test
    void testCreatesQuantityMeasurementService() {
        IQuantityMeasurementRepository repository = stubRepository();
        IQuantityMeasurementService service = configuration.quantityMeasurementService(repository);

        assertInstanceOf(QuantityMeasurementServiceImpl.class, service);
    }
}
