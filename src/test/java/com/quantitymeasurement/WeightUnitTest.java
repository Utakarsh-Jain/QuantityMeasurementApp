/*
 * Class Name  : WeightUnitTest
 * Description : Tests conversion factors, base unit conversions,
 *               and arithmetic support for WeightUnit values.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WeightUnitTest {

    // Verifies conversion factors and unit names for all weight units.
    @Test
    void testConversionFactorsAndUnitNames() {
        assertEquals(1.0, WeightUnit.KILOGRAM.getConversionFactor());
        assertEquals(0.001, WeightUnit.GRAM.getConversionFactor(), 1e-9);
        assertEquals(0.453592, WeightUnit.POUND.getConversionFactor(), 1e-9);

        assertEquals("KILOGRAM", WeightUnit.KILOGRAM.getUnitName());
        assertEquals("GRAM", WeightUnit.GRAM.getUnitName());
        assertEquals("POUND", WeightUnit.POUND.getUnitName());
    }

    // Verifies conversion to and from the base unit (KILOGRAM).
    @Test
    void testConvertToAndFromBaseUnit() {
        assertEquals(1.0, WeightUnit.GRAM.convertToBaseUnit(1000.0), 1e-6);
        assertEquals(1000.0, WeightUnit.GRAM.convertFromBaseUnit(1.0), 1e-6);

        assertEquals(0.453592, WeightUnit.POUND.convertToBaseUnit(1.0), 1e-6);
        assertEquals(1.0, WeightUnit.POUND.convertFromBaseUnit(0.453592), 1e-6);
    }

    // Verifies all weight units support arithmetic operations.
    @Test
    void testSupportsArithmetic() {
        for (WeightUnit unit : WeightUnit.values()) {
            assertTrue(unit.supportsArithmetic());
        }
    }
}
