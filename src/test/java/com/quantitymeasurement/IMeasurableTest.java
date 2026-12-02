/*
 * Class Name  : IMeasurableTest
 * Description : Tests static unit lookup, measurement type resolution,
 *               and default arithmetic support methods on IMeasurable.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IMeasurableTest {

    // Verifies case-insensitive and trimmed unit resolution across all categories.
    @Test
    void testGetUnit_ResolvesAllCategoriesCaseInsensitively() {
        assertEquals(LengthUnit.FEET, IMeasurable.getUnit("feet"));
        assertEquals(LengthUnit.INCHES, IMeasurable.getUnit("  INCHES  "));
        assertEquals(WeightUnit.KILOGRAM, IMeasurable.getUnit("kilogram"));
        assertEquals(VolumeUnit.LITRE, IMeasurable.getUnit("Litre"));
        assertEquals(TemperatureUnit.CELSIUS, IMeasurable.getUnit("celsius"));
    }

    // Verifies measurement type class name resolution for each unit category.
    @Test
    void testGetMeasurementType_ReturnsExpectedClassName() {
        assertEquals("LengthUnit", IMeasurable.getMeasurementType("FEET"));
        assertEquals("WeightUnit", IMeasurable.getMeasurementType("GRAM"));
        assertEquals("VolumeUnit", IMeasurable.getMeasurementType("GALLON"));
        assertEquals("TemperatureUnit", IMeasurable.getMeasurementType("KELVIN"));
    }

    // Verifies invalid, blank, and null unit names throw IllegalArgumentException.
    @Test
    void testGetUnit_ThrowsForNullBlankOrUnsupported() {
        assertThrows(IllegalArgumentException.class, () -> IMeasurable.getUnit(null));
        assertThrows(IllegalArgumentException.class, () -> IMeasurable.getUnit("   "));
        assertThrows(IllegalArgumentException.class, () -> IMeasurable.getUnit("UNKNOWN_UNIT"));
    }

    // Verifies default arithmetic support and operation validation on a custom unit.
    @Test
    void testDefaultMethods_OnCustomImplementation() {
        IMeasurable customUnit = new IMeasurable() {
            @Override
            public double getConversionFactor() {
                return 2.0;
            }

            @Override
            public double convertToBaseUnit(double value) {
                return value * 2.0;
            }

            @Override
            public double convertFromBaseUnit(double baseValue) {
                return baseValue / 2.0;
            }

            @Override
            public String getUnitName() {
                return "CUSTOM";
            }
        };

        assertTrue(customUnit.supportsArithmetic());
        assertTrue(customUnit.supportsAddition());
        assertTrue(customUnit.supportsSubtraction());
        assertTrue(customUnit.supportsDivision());
        assertDoesNotThrow(() -> customUnit.validateOperationSupport("ADD"));
    }
}
