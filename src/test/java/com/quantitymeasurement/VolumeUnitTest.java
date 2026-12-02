/*
 * Class Name  : VolumeUnitTest
 * Description : Tests conversion factors, base unit conversions,
 *               and arithmetic support for VolumeUnit values.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class VolumeUnitTest {

    // Verifies conversion factors and unit names for all volume units.
    @Test
    void testConversionFactorsAndUnitNames() {
        assertEquals(1.0, VolumeUnit.LITRE.getConversionFactor());
        assertEquals(0.001, VolumeUnit.MILLILITRE.getConversionFactor(), 1e-9);
        assertEquals(3.78541, VolumeUnit.GALLON.getConversionFactor(), 1e-9);

        assertEquals("LITRE", VolumeUnit.LITRE.getUnitName());
        assertEquals("MILLILITRE", VolumeUnit.MILLILITRE.getUnitName());
        assertEquals("GALLON", VolumeUnit.GALLON.getUnitName());
    }

    // Verifies conversion to and from the base unit (LITRE).
    @Test
    void testConvertToAndFromBaseUnit() {
        assertEquals(1.0, VolumeUnit.MILLILITRE.convertToBaseUnit(1000.0), 1e-6);
        assertEquals(1000.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(1.0), 1e-6);

        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1.0), 1e-6);
        assertEquals(1.0, VolumeUnit.GALLON.convertFromBaseUnit(3.78541), 1e-6);
    }

    // Verifies all volume units support arithmetic operations.
    @Test
    void testSupportsArithmetic() {
        for (VolumeUnit unit : VolumeUnit.values()) {
            assertTrue(unit.supportsArithmetic());
        }
    }
}
