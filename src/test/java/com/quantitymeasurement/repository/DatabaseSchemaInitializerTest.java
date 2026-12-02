/*
 * Class Name  : DatabaseSchemaInitializerTest
 * Description : Tests schema creation, idempotency, and SQL error wrapping
 *               in DatabaseSchemaInitializer.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.repository;

import org.junit.jupiter.api.Test;
import org.springframework.jdbc.datasource.DriverManagerDataSource;

import javax.sql.DataSource;
import java.lang.reflect.Proxy;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class DatabaseSchemaInitializerTest {

    // Verifies null DataSource is rejected on construction.
    @Test
    void testConstructorRejectsNullDataSource() {
        assertThrows(NullPointerException.class, () -> new DatabaseSchemaInitializer(null));
    }

    // Verifies initializeSchema creates the table and succeeds when invoked repeatedly.
    @Test
    void testInitializeSchemaCreatesTableAndIsIdempotent() throws Exception {
        DriverManagerDataSource dataSource = new DriverManagerDataSource();
        dataSource.setDriverClassName("org.h2.Driver");
        dataSource.setUrl("jdbc:h2:mem:" + UUID.randomUUID() + ";MODE=MySQL;DATABASE_TO_LOWER=TRUE;DB_CLOSE_DELAY=-1");
        dataSource.setUsername("sa");
        dataSource.setPassword("");

        DatabaseSchemaInitializer initializer = new DatabaseSchemaInitializer(dataSource);
        initializer.initializeSchema();
        initializer.initializeSchema();

        try (Connection connection = dataSource.getConnection();
             ResultSet tables = connection.getMetaData().getTables(null, null, "quantity_measurements", null)) {
            assertTrue(tables.next());
        }
    }

    // Verifies SQLException during schema setup is wrapped in IllegalStateException.
    @Test
    void testInitializeSchemaWrapsSqlException() {
        DataSource failingDataSource = (DataSource) Proxy.newProxyInstance(
                DataSource.class.getClassLoader(),
                new Class<?>[]{DataSource.class},
                (proxy, method, args) -> {
                    if ("getConnection".equals(method.getName())) {
                        throw new SQLException("Connection failed");
                    }
                    return null;
                }
        );

        DatabaseSchemaInitializer initializer = new DatabaseSchemaInitializer(failingDataSource);

        IllegalStateException ex = assertThrows(
                IllegalStateException.class,
                initializer::initializeSchema
        );
        assertTrue(ex.getMessage().contains("Unable to initialize measurement database schema"));
        assertInstanceOf(SQLException.class, ex.getCause());
    }
}
