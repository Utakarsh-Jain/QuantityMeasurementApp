/*
 * Class Name  : QuantityWeightTest
 * Description : Tests QuantityWeight construction, equality, unit conversion,
 *               and addition operations.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityWeightTest {

    // Verifies constructor rejects non-finite values and null units.
    @Test
    void testConstructorValidation() {
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(Double.NaN, WeightUnit.KILOGRAM));
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(Double.NEGATIVE_INFINITY, WeightUnit.GRAM));
        assertThrows(IllegalArgumentException.class, () -> new QuantityWeight(1.0, null));
    }

    // Verifies value, unit getters, and formatted string representation.
    @Test
    void testGettersAndToString() {
        QuantityWeight weight = new QuantityWeight(2.5, WeightUnit.KILOGRAM);
        assertEquals(2.5, weight.getValue());
        assertEquals(WeightUnit.KILOGRAM, weight.getUnit());
        assertEquals("2.5 KILOGRAM", weight.toString());
    }

    // Verifies value-based equality across equivalent weight units and hashCode consistency.
    @Test
    void testEqualityAndHashCode() {
        QuantityWeight oneKg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight thousandGrams = new QuantityWeight(1000.0, WeightUnit.GRAM);
        QuantityWeight twoKg = new QuantityWeight(2.0, WeightUnit.KILOGRAM);

        assertEquals(oneKg, oneKg);
        assertEquals(oneKg, thousandGrams);
        assertEquals(oneKg.hashCode(), thousandGrams.hashCode());
        assertNotEquals(oneKg, twoKg);
        assertNotEquals(oneKg, null);
        assertNotEquals(oneKg, "1.0 KILOGRAM");
    }

    // Verifies conversion to a target weight unit and null target unit rejection.
    @Test
    void testConvertTo() {
        QuantityWeight converted = new QuantityWeight(2.0, WeightUnit.KILOGRAM).convertTo(WeightUnit.GRAM);
        assertEquals(2000.0, converted.getValue(), 1e-6);
        assertEquals(WeightUnit.GRAM, converted.getUnit());

        assertThrows(NullPointerException.class, () -> converted.convertTo(null));
    }

    // Verifies all addition overloads and null argument checks.
    @Test
    void testAddOverloadsAndValidation() {
        QuantityWeight oneKg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight thousandGrams = new QuantityWeight(1000.0, WeightUnit.GRAM);

        QuantityWeight sumInstance = oneKg.add(thousandGrams);
        assertEquals(2.0, sumInstance.getValue(), 1e-6);
        assertEquals(WeightUnit.KILOGRAM, sumInstance.getUnit());

        QuantityWeight sumTarget = oneKg.add(thousandGrams, WeightUnit.GRAM);
        assertEquals(2000.0, sumTarget.getValue(), 1e-6);
        assertEquals(WeightUnit.GRAM, sumTarget.getUnit());

        QuantityWeight staticTwoArg = QuantityWeight.add(oneKg, thousandGrams);
        assertEquals(2.0, staticTwoArg.getValue(), 1e-6);
        assertEquals(WeightUnit.KILOGRAM, staticTwoArg.getUnit());

        QuantityWeight staticThreeArg = QuantityWeight.add(oneKg, thousandGrams, WeightUnit.GRAM);
        assertEquals(2000.0, staticThreeArg.getValue(), 1e-6);
        assertEquals(WeightUnit.GRAM, staticThreeArg.getUnit());

        assertThrows(IllegalArgumentException.class, () -> QuantityWeight.add(null, thousandGrams));
        assertThrows(IllegalArgumentException.class, () -> QuantityWeight.add(null, thousandGrams, WeightUnit.KILOGRAM));
        assertThrows(IllegalArgumentException.class, () -> QuantityWeight.add(oneKg, null, WeightUnit.KILOGRAM));
        assertThrows(IllegalArgumentException.class, () -> QuantityWeight.add(oneKg, thousandGrams, null));
    }
}
