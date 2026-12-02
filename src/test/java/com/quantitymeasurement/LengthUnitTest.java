/*
 * Class Name  : LengthUnitTest
 * Description : Tests conversion factors, base unit conversions,
 *               and arithmetic support for LengthUnit values.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LengthUnitTest {

    // Verifies conversion factors and unit names for all length units.
    @Test
    void testConversionFactorsAndUnitNames() {
        assertEquals(1.0, LengthUnit.FEET.getConversionFactor());
        assertEquals(1.0 / 12.0, LengthUnit.INCHES.getConversionFactor(), 1e-9);
        assertEquals(3.0, LengthUnit.YARDS.getConversionFactor());
        assertEquals(0.393701 / 12.0, LengthUnit.CENTIMETERS.getConversionFactor(), 1e-9);

        assertEquals("FEET", LengthUnit.FEET.getUnitName());
        assertEquals("INCHES", LengthUnit.INCHES.getUnitName());
        assertEquals("YARDS", LengthUnit.YARDS.getUnitName());
        assertEquals("CENTIMETERS", LengthUnit.CENTIMETERS.getUnitName());
    }

    // Verifies conversion to and from the base unit (FEET).
    @Test
    void testConvertToAndFromBaseUnit() {
        assertEquals(1.0, LengthUnit.INCHES.convertToBaseUnit(12.0), 1e-6);
        assertEquals(12.0, LengthUnit.INCHES.convertFromBaseUnit(1.0), 1e-6);

        assertEquals(6.0, LengthUnit.YARDS.convertToBaseUnit(2.0), 1e-6);
        assertEquals(2.0, LengthUnit.YARDS.convertFromBaseUnit(6.0), 1e-6);

        double base = LengthUnit.CENTIMETERS.convertToBaseUnit(30.48);
        assertEquals(1.0, base, 1e-4);
        assertEquals(30.48, LengthUnit.CENTIMETERS.convertFromBaseUnit(base), 1e-6);
    }

    // Verifies all length units support arithmetic operations.
    @Test
    void testSupportsArithmetic() {
        for (LengthUnit unit : LengthUnit.values()) {
            assertTrue(unit.supportsArithmetic());
        }
    }
}
