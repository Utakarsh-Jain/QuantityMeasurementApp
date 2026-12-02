/*
 * Class Name  : TemperatureUnitTest
 * Description : Tests temperature conversions and ensures arithmetic
 *               operations are rejected for TemperatureUnit.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TemperatureUnitTest {

    // Verifies conversion factors and unit names for all temperature units.
    @Test
    void testConversionFactorsAndUnitNames() {
        assertEquals(1.0, TemperatureUnit.CELSIUS.getConversionFactor());
        assertEquals(5.0 / 9.0, TemperatureUnit.FAHRENHEIT.getConversionFactor(), 1e-9);
        assertEquals(1.0, TemperatureUnit.KELVIN.getConversionFactor());

        assertEquals("CELSIUS", TemperatureUnit.CELSIUS.getUnitName());
        assertEquals("FAHRENHEIT", TemperatureUnit.FAHRENHEIT.getUnitName());
        assertEquals("KELVIN", TemperatureUnit.KELVIN.getUnitName());
    }

    // Verifies temperature conversions to and from Kelvin base unit.
    @Test
    void testConvertToAndFromBaseUnit_Kelvin() {
        assertEquals(273.15, TemperatureUnit.CELSIUS.convertToBaseUnit(0.0), 1e-6);
        assertEquals(0.0, TemperatureUnit.CELSIUS.convertFromBaseUnit(273.15), 1e-6);

        assertEquals(273.15, TemperatureUnit.FAHRENHEIT.convertToBaseUnit(32.0), 1e-6);
        assertEquals(32.0, TemperatureUnit.FAHRENHEIT.convertFromBaseUnit(273.15), 1e-6);

        assertEquals(373.15, TemperatureUnit.FAHRENHEIT.convertToBaseUnit(212.0), 1e-6);
        assertEquals(212.0, TemperatureUnit.FAHRENHEIT.convertFromBaseUnit(373.15), 1e-6);

        assertEquals(300.0, TemperatureUnit.KELVIN.convertToBaseUnit(300.0), 1e-6);
        assertEquals(300.0, TemperatureUnit.KELVIN.convertFromBaseUnit(300.0), 1e-6);
    }

    // Verifies temperature units disallow arithmetic operations.
    @Test
    void testArithmeticNotSupported() {
        for (TemperatureUnit unit : TemperatureUnit.values()) {
            assertFalse(unit.supportsArithmetic());
            UnsupportedOperationException ex = assertThrows(
                    UnsupportedOperationException.class,
                    () -> unit.validateOperationSupport("ADD")
            );
            assertTrue(ex.getMessage().contains("add"));
        }
    }
}
