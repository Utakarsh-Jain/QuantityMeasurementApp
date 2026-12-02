/*
 * Class Name  : QuantityLengthTest
 * Description : Tests QuantityLength construction, equality, unit conversion,
 *               and addition operations.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityLengthTest {

    // Verifies constructor rejects non-finite values and null units.
    @Test
    void testConstructorValidation() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(Double.NaN, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> new QuantityLength(Double.POSITIVE_INFINITY, LengthUnit.FEET));
        assertThrows(NullPointerException.class, () -> new QuantityLength(1.0, null));
    }

    // Verifies value, unit getters, and formatted string representation.
    @Test
    void testGettersAndToString() {
        QuantityLength length = new QuantityLength(5.0, LengthUnit.FEET);
        assertEquals(5.0, length.getValue());
        assertEquals(LengthUnit.FEET, length.getUnit());
        assertEquals("5.0 FEET", length.toString());
    }

    // Verifies value-based equality across equivalent length units and hashCode consistency.
    @Test
    void testEqualityAndHashCode() {
        QuantityLength oneFoot = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength twelveInches = new QuantityLength(12.0, LengthUnit.INCHES);
        QuantityLength twoFeet = new QuantityLength(2.0, LengthUnit.FEET);

        assertEquals(oneFoot, oneFoot);
        assertEquals(oneFoot, twelveInches);
        assertEquals(oneFoot.hashCode(), twelveInches.hashCode());
        assertNotEquals(oneFoot, twoFeet);
        assertNotEquals(oneFoot, null);
        assertNotEquals(oneFoot, "1.0 FEET");
    }

    // Verifies static and instance length unit conversions and invalid input handling.
    @Test
    void testConvertAndConvertTo() {
        assertEquals(12.0, QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCHES), 1e-6);
        assertEquals(3.0, QuantityLength.convert(1.0, LengthUnit.YARDS, LengthUnit.FEET), 1e-6);

        QuantityLength converted = new QuantityLength(2.0, LengthUnit.FEET).convertTo(LengthUnit.INCHES);
        assertEquals(24.0, converted.getValue(), 1e-6);
        assertEquals(LengthUnit.INCHES, converted.getUnit());

        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.convert(Double.NaN, LengthUnit.FEET, LengthUnit.INCHES));
        assertThrows(NullPointerException.class,
                () -> QuantityLength.convert(1.0, null, LengthUnit.INCHES));
        assertThrows(NullPointerException.class,
                () -> QuantityLength.convert(1.0, LengthUnit.FEET, null));
    }

    // Verifies all addition overloads and null argument checks.
    @Test
    void testAddOverloadsAndValidation() {
        QuantityLength oneFoot = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength twelveInches = new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength sumSameUnit = oneFoot.add(twelveInches);
        assertEquals(2.0, sumSameUnit.getValue(), 1e-6);
        assertEquals(LengthUnit.FEET, sumSameUnit.getUnit());

        QuantityLength sumTargetUnit = oneFoot.add(twelveInches, LengthUnit.INCHES);
        assertEquals(24.0, sumTargetUnit.getValue(), 1e-6);
        assertEquals(LengthUnit.INCHES, sumTargetUnit.getUnit());

        QuantityLength staticObjSum = QuantityLength.add(oneFoot, twelveInches, LengthUnit.YARDS);
        assertEquals(2.0 / 3.0, staticObjSum.getValue(), 1e-6);
        assertEquals(LengthUnit.YARDS, staticObjSum.getUnit());

        QuantityLength staticRawSum = QuantityLength.add(1.0, LengthUnit.FEET, 12.0, LengthUnit.INCHES, LengthUnit.FEET);
        assertEquals(2.0, staticRawSum.getValue(), 1e-6);
        assertEquals(LengthUnit.FEET, staticRawSum.getUnit());

        assertThrows(IllegalArgumentException.class, () -> QuantityLength.add(null, twelveInches, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.add(oneFoot, null, LengthUnit.FEET));
        assertThrows(IllegalArgumentException.class, () -> QuantityLength.add(oneFoot, twelveInches, null));
    }
}
