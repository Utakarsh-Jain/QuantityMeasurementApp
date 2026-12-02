/*
 * Class Name  : QuantityMeasurementExceptionTest
 * Description : Tests constructors and inheritance of QuantityMeasurementException.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementExceptionTest {

    // Verifies single-argument message constructor and RuntimeException hierarchy.
    @Test
    void testMessageConstructor() {
        QuantityMeasurementException exception =
                new QuantityMeasurementException("Incompatible units");

        assertEquals("Incompatible units", exception.getMessage());
        assertNull(exception.getCause());
        assertInstanceOf(RuntimeException.class, exception);
    }

    // Verifies two-argument message and cause constructor preserves root cause.
    @Test
    void testMessageAndCauseConstructor() {
        Throwable cause = new IllegalArgumentException("Root cause");
        QuantityMeasurementException exception =
                new QuantityMeasurementException("Conversion failed", cause);

        assertEquals("Conversion failed", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
