
/*
 * Class Name  : QuantityMeasurementAppTest
 * Description : Unit tests for UC1, UC2 and UC3.
 * Author      : Utkarsh Jain
 * Date        : 18/11/2026
 */

package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityMeasurementAppTest {

    // UC1 and UC2 backward compatibility

    // Verifies equal feet values match.
    @Test
    void testFeetEquality_SameValue() {
        assertTrue(QuantityMeasurementApp.areFeetEqual(1.0, 1.0));
    }

    // Verifies unequal feet values do not match.
    @Test
    void testFeetEquality_DifferentValue() {
        assertFalse(QuantityMeasurementApp.areFeetEqual(1.0, 2.0));
    }

    // Verifies equal inches values match.
    @Test
    void testInchesEquality_SameValue() {
        assertTrue(QuantityMeasurementApp.areInchesEqual(1.0, 1.0));
    }

    // Verifies unequal inches values do not match.
    @Test
    void testInchesEquality_DifferentValue() {
        assertFalse(QuantityMeasurementApp.areInchesEqual(1.0, 2.0));
    }

    // Verifies 1 foot equals 12 inches.
    @Test
    void testFeetInchesEquality_EquivalentValues() {
        assertTrue(QuantityMeasurementApp.areFeetAndInchesEqual(1.0, 12.0));
    }

    // Verifies non-equivalent feet and inches values do not match.
    @Test
    void testFeetInchesEquality_DifferentValues() {
        assertFalse(QuantityMeasurementApp.areFeetAndInchesEqual(1.0, 10.0));
    }

    // Verifies Feet equality returns false when compared with null.
    @Test
    void testFeetEquality_NullComparison() {
        assertNotEquals(
                new QuantityMeasurementApp.Feet(1.0), null);
    }

    // Verifies Inches equality returns false when compared with null.
    @Test
    void testInchesEquality_NullComparison() {
        assertNotEquals(
                new QuantityMeasurementApp.Inches(1.0), null);
    }

    // UC3: Same-unit equality

    // Verifies equal QuantityLength values in feet match.
    @Test
    void testEquality_FeetToFeet_SameValue() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(1.0, LengthUnit.FEET);

        assertEquals(q1, q2);
    }

    // Verifies equal QuantityLength values in inches match.
    @Test
    void testEquality_InchToInch_SameValue() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.INCHES);
        QuantityLength q2 = new QuantityLength(1.0, LengthUnit.INCHES);

        assertEquals(q1, q2);
    }

    // Verifies different QuantityLength values in feet do not match.
    @Test
    void testEquality_FeetToFeet_DifferentValue() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(2.0, LengthUnit.FEET);

        assertNotEquals(q1, q2);
    }

    // Verifies different QuantityLength values in inches do not match.
    @Test
    void testEquality_InchToInch_DifferentValue() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.INCHES);
        QuantityLength q2 = new QuantityLength(2.0, LengthUnit.INCHES);

        assertNotEquals(q1, q2);
    }

    // UC3: Cross-unit equality

    // Verifies QuantityLength 1 foot equals 12 inches.
    @Test
    void testEquality_FeetToInches_EquivalentValue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    // Verifies QuantityLength 12 inches equals 1 foot.
    @Test
    void testEquality_InchesToFeet_EquivalentValue() {
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);

        assertEquals(inches, feet);
    }

    // Verifies non-equivalent feet and inches QuantityLength instances differ.
    @Test
    void testEquality_FeetToInches_DifferentValue() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(10.0, LengthUnit.INCHES);

        assertNotEquals(feet, inches);
    }

    // Verifies fractional feet and inches equality.
    @Test
    void testEquality_DecimalConversion() {
        QuantityLength feet = new QuantityLength(0.5, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(6.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    // UC3: Validation
    // Verifies invalid LengthUnit name throws IllegalArgumentException.
    @Test
    void testEquality_InvalidUnit() {
        assertThrows(NullPointerException.class, () ->
                new QuantityLength(1.0, null));
    }

    // Verifies null unit throws NullPointerException.
    @Test
    void testEquality_NullUnit() {
        assertThrows(NullPointerException.class, () ->
                new QuantityLength(1.0, null));
    }

    // Verifies NaN length value throws IllegalArgumentException.
    @Test
    void testEquality_NaNValue() {
        assertThrows(IllegalArgumentException.class, () ->
                new QuantityLength(Double.NaN, LengthUnit.FEET));
    }

    // Verifies infinite length value throws IllegalArgumentException.
    @Test
    void testEquality_InfiniteValue() {
        assertThrows(IllegalArgumentException.class, () ->
                new QuantityLength(Double.POSITIVE_INFINITY, LengthUnit.FEET));
    }

    // UC3: Equality contract

    // Verifies reflexivity of QuantityLength.equals.
    @Test
    void testEquality_SameReference() {
        QuantityLength quantity =
                new QuantityLength(1.0, LengthUnit.FEET);

        assertEquals(quantity, quantity);
    }

    // Verifies QuantityLength.equals returns false for null.
    @Test
    void testEquality_NullComparison() {
        QuantityLength quantity =
                new QuantityLength(1.0, LengthUnit.FEET);

        assertNotEquals(quantity, null);
    }

    // Verifies QuantityLength.equals returns false for unrelated types.
    @Test
    void testEquality_DifferentObjectType() {
        QuantityLength quantity =
                new QuantityLength(1.0, LengthUnit.FEET);

        assertNotEquals(quantity, "1.0");
    }

    // Verifies equivalent lengths produce equal hash codes.
    @Test
    void testEquality_HashCodeConsistency() {
        QuantityLength q1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength q2 = new QuantityLength(12.0, LengthUnit.INCHES);

        assertEquals(q1.hashCode(), q2.hashCode());
    }

    // Verifies symmetry of QuantityLength.equals across feet and inches.
    @Test
    void testEquality_Symmetry() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
        assertEquals(inches, feet);
    }

    // UC4: Yard equality

    // Verifies equal yard measurements match.
    @Test
    void testEquality_YardToYard_SameValue() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(1.0, LengthUnit.YARDS));
    }

    // Verifies unequal yard measurements do not match.
    @Test
    void testEquality_YardToYard_DifferentValue() {
        assertNotEquals(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(2.0, LengthUnit.YARDS));
    }

    // Verifies 1 yard equals 3 feet.
    @Test
    void testEquality_YardToFeet_EquivalentValue() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(3.0, LengthUnit.FEET));
    }

    // Verifies 3 feet equals 1 yard.
    @Test
    void testEquality_FeetToYard_EquivalentValue() {
        assertEquals(
                new QuantityLength(3.0, LengthUnit.FEET),
                new QuantityLength(1.0, LengthUnit.YARDS));
    }

    // Verifies 1 yard equals 36 inches.
    @Test
    void testEquality_YardToInches_EquivalentValue() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(36.0, LengthUnit.INCHES));
    }

    // Verifies 36 inches equals 1 yard.
    @Test
    void testEquality_InchesToYard_EquivalentValue() {
        assertEquals(
                new QuantityLength(36.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.YARDS));
    }

    // Verifies non-equivalent yard and feet values differ.
    @Test
    void testEquality_YardToFeet_NonEquivalentValue() {
        assertNotEquals(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(2.0, LengthUnit.FEET));
    }

    // UC4: Centimeter equality

    // Verifies equal centimeter measurements match.
    @Test
    void testEquality_CentimetersToCentimeters_SameValue() {
        assertEquals(
                new QuantityLength(2.0, LengthUnit.CENTIMETERS),
                new QuantityLength(2.0, LengthUnit.CENTIMETERS));
    }

    // Verifies unequal centimeter measurements differ.
    @Test
    void testEquality_CentimetersToCentimeters_DifferentValue() {
        assertNotEquals(
                new QuantityLength(2.0, LengthUnit.CENTIMETERS),
                new QuantityLength(3.0, LengthUnit.CENTIMETERS));
    }

    // Verifies centimeters equal equivalent inches.
    @Test
    void testEquality_CentimetersToInches_EquivalentValue() {
        assertEquals(
                new QuantityLength(1.0, LengthUnit.CENTIMETERS),
                new QuantityLength(0.393701, LengthUnit.INCHES));
    }

    // Verifies inches equal equivalent centimeters.
    @Test
    void testEquality_InchesToCentimeters_EquivalentValue() {
        assertEquals(
                new QuantityLength(0.393701, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.CENTIMETERS));
    }

    // Verifies non-equivalent centimeters and feet differ.
    @Test
    void testEquality_CentimetersToFeet_NonEquivalentValue() {
        assertNotEquals(
                new QuantityLength(1.0, LengthUnit.CENTIMETERS),
                new QuantityLength(1.0, LengthUnit.FEET));
    }

    // Verifies non-equivalent centimeters and yards differ.
    @Test
    void testEquality_CentimetersToYards_NonEquivalentValue() {
        assertNotEquals(
                new QuantityLength(1.0, LengthUnit.CENTIMETERS),
                new QuantityLength(1.0, LengthUnit.YARDS));
    }

    // UC4: Multi-unit equality

    // Verifies transitivity of equality across yards, feet, and inches.
    @Test
    void testEquality_MultiUnit_TransitiveProperty() {
        QuantityLength yard =
                new QuantityLength(1.0, LengthUnit.YARDS);

        QuantityLength feet =
                new QuantityLength(3.0, LengthUnit.FEET);

        QuantityLength inches =
                new QuantityLength(36.0, LengthUnit.INCHES);

        assertEquals(yard, feet);
        assertEquals(feet, inches);
        assertEquals(yard, inches);
    }

    // Verifies reflexivity for yard measurements.
    @Test
    void testEquality_YardSameReference() {
        QuantityLength yard =
                new QuantityLength(1.0, LengthUnit.YARDS);

        assertEquals(yard, yard);
    }

    // Verifies yard equals null returns false.
    @Test
    void testEquality_YardNullComparison() {
        QuantityLength yard =
                new QuantityLength(1.0, LengthUnit.YARDS);

        assertNotEquals(yard, null);
    }

    // Verifies reflexivity for centimeter measurements.
    @Test
    void testEquality_CentimetersSameReference() {
        QuantityLength cm =
                new QuantityLength(1.0, LengthUnit.CENTIMETERS);

        assertEquals(cm, cm);
    }

    // Verifies centimeter equals null returns false.
    @Test
    void testEquality_CentimetersNullComparison() {
        QuantityLength cm =
                new QuantityLength(1.0, LengthUnit.CENTIMETERS);

        assertNotEquals(cm, null);
    }

    // Verifies equivalent yard and feet measurements share hashCode.
    @Test
    void testEquality_YardHashCodeConsistency() {
        QuantityLength yard =
                new QuantityLength(1.0, LengthUnit.YARDS);

        QuantityLength feet =
                new QuantityLength(3.0, LengthUnit.FEET);

        assertEquals(yard.hashCode(), feet.hashCode());
    }

    // Verifies equivalent centimeter and inch measurements share hashCode.
    @Test
    void testEquality_CentimetersHashCodeConsistency() {
        QuantityLength cm =
                new QuantityLength(1.0, LengthUnit.CENTIMETERS);

        QuantityLength inches =
                new QuantityLength(0.393701, LengthUnit.INCHES);

        assertEquals(cm.hashCode(), inches.hashCode());
    }

    // UC5: Basic unit conversions

    // Verifies static conversion from feet to inches.
    @Test
    void testConversion_FeetToInches() {
        assertEquals(12.0,
                QuantityLength.convert(1.0, LengthUnit.FEET, LengthUnit.INCHES),
                1e-6);
    }

    // Verifies static conversion from inches to feet.
    @Test
    void testConversion_InchesToFeet() {
        assertEquals(2.0,
                QuantityLength.convert(24.0, LengthUnit.INCHES, LengthUnit.FEET),
                1e-6);
    }

    // Verifies static conversion from yards to inches.
    @Test
    void testConversion_YardsToInches() {
        assertEquals(36.0,
                QuantityLength.convert(1.0, LengthUnit.YARDS, LengthUnit.INCHES),
                1e-6);
    }

    // Verifies static conversion from inches to yards.
    @Test
    void testConversion_InchesToYards() {
        assertEquals(2.0,
                QuantityLength.convert(72.0, LengthUnit.INCHES, LengthUnit.YARDS),
                1e-6);
    }

    // Verifies static conversion from centimeters to inches.
    @Test
    void testConversion_CentimetersToInches() {
        assertEquals(1.0,
                QuantityLength.convert(2.54, LengthUnit.CENTIMETERS, LengthUnit.INCHES),
                1e-6);
    }

    // Verifies static conversion from feet to yards.
    @Test
    void testConversion_FeetToYards() {
        assertEquals(2.0,
                QuantityLength.convert(6.0, LengthUnit.FEET, LengthUnit.YARDS),
                1e-6);
    }

    // UC5: Same-unit conversion

    // Verifies converting to the same unit preserves the value.
    @Test
    void testConversion_SameUnit() {
        assertEquals(5.0,
                QuantityLength.convert(5.0, LengthUnit.FEET, LengthUnit.FEET),
                1e-6);
    }

    // UC5: Zero and negative values

    // Verifies converting zero yields zero.
    @Test
    void testConversion_ZeroValue() {
        assertEquals(0.0,
                QuantityLength.convert(0.0, LengthUnit.FEET, LengthUnit.INCHES),
                1e-6);
    }

    // Verifies converting negative values preserves sign.
    @Test
    void testConversion_NegativeValue() {
        assertEquals(-12.0,
                QuantityLength.convert(-1.0, LengthUnit.FEET, LengthUnit.INCHES),
                1e-6);
    }

    // UC5: Round-trip conversion

    // Verifies round-trip conversion preserves the original value.
    @Test
    void testConversion_RoundTrip_PreservesValue() {
        double original = 10.0;

        double converted = QuantityLength.convert(
                original, LengthUnit.FEET, LengthUnit.INCHES);

        double result = QuantityLength.convert(
                converted, LengthUnit.INCHES, LengthUnit.FEET);

        assertEquals(original, result, 1e-6);
    }

    // UC5: Instance conversion

    // Verifies instance convertTo method converts properly.
    @Test
    void testConversion_InstanceMethod() {
        QuantityLength feet =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength inches = feet.convertTo(LengthUnit.INCHES);

        assertEquals(12.0, inches.getValue(), 1e-6);
        assertEquals(LengthUnit.INCHES, inches.getUnit());
    }

    // Verifies instance convertTo leaves original QuantityLength unchanged.
    @Test
    void testConversion_InstanceDoesNotModifyOriginal() {
        QuantityLength original =
                new QuantityLength(1.0, LengthUnit.FEET);

        original.convertTo(LengthUnit.INCHES);

        assertEquals(1.0, original.getValue(), 1e-6);
        assertEquals(LengthUnit.FEET, original.getUnit());
    }

    // UC5: Invalid inputs

    // Verifies NaN throws IllegalArgumentException during conversion.
    @Test
    void testConversion_NaNValue() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.convert(
                        Double.NaN, LengthUnit.FEET, LengthUnit.INCHES));
    }

    // Verifies infinite values throw IllegalArgumentException during conversion.
    @Test
    void testConversion_InfiniteValue() {
        assertThrows(IllegalArgumentException.class, () ->
                QuantityLength.convert(
                        Double.POSITIVE_INFINITY,
                        LengthUnit.FEET,
                        LengthUnit.INCHES));
    }

    // Verifies null source unit throws NullPointerException.
    @Test
    void testConversion_NullSourceUnit() {
        assertThrows(NullPointerException.class, () ->
                QuantityLength.convert(
                        1.0, null, LengthUnit.INCHES));
    }

    // Verifies null target unit throws NullPointerException.
    @Test
    void testConversion_NullTargetUnit() {
        assertThrows(NullPointerException.class, () ->
                QuantityLength.convert(
                        1.0, LengthUnit.FEET, null));
    }

    // Verifies numeric overflow during conversion throws ArithmeticException.
    @Test
    void testConversion_Overflow() {
        assertThrows(ArithmeticException.class, () ->
                QuantityLength.convert(
                        Double.MAX_VALUE,
                        LengthUnit.FEET,
                        LengthUnit.INCHES));
    }

    // UC5: Method overloading

    // Verifies demonstrateLengthConversion overload with raw values.
    @Test
    void testConversion_DemonstrateMethodWithRawValues() {
        assertEquals(12.0,
                QuantityMeasurementApp.demonstrateLengthConversion(
                        1.0, LengthUnit.FEET, LengthUnit.INCHES),
                1e-6);
    }

    // Verifies demonstrateLengthConversion overload with QuantityLength object.
    @Test
    void testConversion_DemonstrateMethodWithObject() {
        QuantityLength feet =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength result =
                QuantityMeasurementApp.demonstrateLengthConversion(
                        feet, LengthUnit.INCHES);

        assertEquals(12.0, result.getValue(), 1e-6);
    }

    // Verifies demonstrateLengthComparison helper method.
    @Test
    void testConversion_DemonstrateLengthComparison() {
        assertTrue(
                QuantityMeasurementApp.demonstrateLengthComparison(
                        1.0, LengthUnit.YARDS,
                        3.0, LengthUnit.FEET));
    }

    // Verifies adding feet to feet sums values in feet.
    @Test
    void testAddition_SameUnit_FeetPlusFeet() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(2.0, LengthUnit.FEET),
                LengthUnit.FEET);

        assertEquals(3.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies adding inches to inches sums values in inches.
    @Test
    void testAddition_SameUnit_InchPlusInch() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(6.0, LengthUnit.INCHES),
                new QuantityLength(6.0, LengthUnit.INCHES),
                LengthUnit.INCHES);

        assertEquals(12.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies adding feet and inches into feet.
    @Test
    void testAddition_CrossUnit_FeetPlusInches() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES),
                LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies adding inches and feet into inches.
    @Test
    void testAddition_CrossUnit_InchesPlusFeet() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(12.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.FEET),
                LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies adding yards and feet into yards.
    @Test
    void testAddition_CrossUnit_YardsPlusFeet() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.YARDS),
                new QuantityLength(3.0, LengthUnit.FEET),
                LengthUnit.YARDS);

        assertEquals(2.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    // Verifies adding centimeters and inches.
    @Test
    void testAddition_CrossUnit_CentimetersPlusInches() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(2.54, LengthUnit.CENTIMETERS),
                new QuantityLength(1.0, LengthUnit.INCHES),
                LengthUnit.CENTIMETERS);

        assertEquals(5.08, result.getValue(), 1e-5);
        assertEquals(LengthUnit.CENTIMETERS, result.getUnit());
    }

    // Verifies length addition is commutative.
    @Test
    void testAddition_Commutativity() {
        QuantityLength first = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES),
                LengthUnit.FEET);

        QuantityLength second = QuantityLength.add(
                new QuantityLength(12.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.FEET),
                LengthUnit.FEET);

        assertEquals(first.getValue(), second.getValue(), 1e-9);
        assertEquals(first.getUnit(), second.getUnit());
    }

    // Verifies adding zero preserves the original length.
    @Test
    void testAddition_WithZero() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(5.0, LengthUnit.FEET),
                new QuantityLength(0.0, LengthUnit.INCHES),
                LengthUnit.FEET);

        assertEquals(5.0, result.getValue(), 1e-9);
    }

    // Verifies adding negative lengths handles signed arithmetic.
    @Test
    void testAddition_NegativeValues() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(5.0, LengthUnit.FEET),
                new QuantityLength(-2.0, LengthUnit.FEET),
                LengthUnit.FEET);

        assertEquals(3.0, result.getValue(), 1e-9);
    }

    // Verifies null second operand throws IllegalArgumentException.
    @Test
    void testAddition_NullSecondOperand() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class,
                () -> first.add(null));
    }

    // Verifies null first operand throws IllegalArgumentException.
    @Test
    void testAddition_NullFirstOperand() {
        QuantityLength second =
                new QuantityLength(2.0, LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        null, second, LengthUnit.FEET));
    }

    // Verifies null target unit throws IllegalArgumentException.
    @Test
    void testAddition_NullTargetUnit() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength second =
                new QuantityLength(2.0, LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(first, second, null));
    }

    // Verifies addition handles large double values cleanly.
    @Test
    void testAddition_LargeValues() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1e6, LengthUnit.FEET),
                new QuantityLength(1e6, LengthUnit.FEET),
                LengthUnit.FEET);

        assertEquals(2e6, result.getValue(), 1e-6);
    }

    // Verifies addition preserves precision for small values.
    @Test
    void testAddition_SmallValues() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(0.001, LengthUnit.FEET),
                new QuantityLength(0.002, LengthUnit.FEET),
                LengthUnit.FEET);

        assertEquals(0.003, result.getValue(), 1e-9);
    }

    // Verifies addition does not mutate original QuantityLength objects.
    @Test
    void testAddition_OriginalMeasurementsRemainUnchanged() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength second =
                new QuantityLength(12.0, LengthUnit.INCHES);

        first.add(second);

        assertEquals(1.0, first.getValue(), 1e-9);
        assertEquals(12.0, second.getValue(), 1e-9);
    }

    // Verifies instance add method uses the first operand's unit by default.
    @Test
    void testAddition_InstanceMethodUsesFirstOperandUnit() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength second =
                new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength result = first.add(second);

        assertEquals(2.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies addition overflow throws ArithmeticException.
    @Test
    void testAddition_Overflow() {
        QuantityLength first =
                new QuantityLength(Double.MAX_VALUE, LengthUnit.FEET);

        QuantityLength second =
                new QuantityLength(Double.MAX_VALUE, LengthUnit.FEET);

        assertThrows(ArithmeticException.class,
                () -> first.add(second));
    }

    // Verifies addition with explicit target unit FEET.
    @Test
    void testAddition_ExplicitTargetUnit_Feet() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES),
                LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies addition with explicit target unit INCHES.
    @Test
    void testAddition_ExplicitTargetUnit_Inches() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES),
                LengthUnit.INCHES);

        assertEquals(24.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies addition with explicit target unit YARDS.
    @Test
    void testAddition_ExplicitTargetUnit_Yards() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES),
                LengthUnit.YARDS);

        assertEquals(2.0 / 3.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    // Verifies addition with explicit target unit CENTIMETERS.
    @Test
    void testAddition_ExplicitTargetUnit_Centimeters() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.INCHES),
                LengthUnit.CENTIMETERS);

        assertEquals(5.08, result.getValue(), 1e-5);
        assertEquals(LengthUnit.CENTIMETERS, result.getUnit());
    }

    // Verifies explicit target unit matching the first operand's unit.
    @Test
    void testAddition_ExplicitTargetUnit_SameAsFirstOperand() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(2.0, LengthUnit.YARDS),
                new QuantityLength(3.0, LengthUnit.FEET),
                LengthUnit.YARDS);

        assertEquals(3.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    // Verifies explicit target unit matching the second operand's unit.
    @Test
    void testAddition_ExplicitTargetUnit_SameAsSecondOperand() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(2.0, LengthUnit.YARDS),
                new QuantityLength(3.0, LengthUnit.FEET),
                LengthUnit.FEET);

        assertEquals(9.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies addition commutativity with explicit target unit.
    @Test
    void testAddition_ExplicitTargetUnit_Commutativity() {
        QuantityLength first = QuantityLength.add(
                new QuantityLength(1.0, LengthUnit.FEET),
                new QuantityLength(12.0, LengthUnit.INCHES),
                LengthUnit.YARDS);

        QuantityLength second = QuantityLength.add(
                new QuantityLength(12.0, LengthUnit.INCHES),
                new QuantityLength(1.0, LengthUnit.FEET),
                LengthUnit.YARDS);

        assertEquals(first.getValue(), second.getValue(), 1e-9);
        assertEquals(first.getUnit(), second.getUnit());
    }

    // Verifies adding zero with an explicit target unit.
    @Test
    void testAddition_ExplicitTargetUnit_WithZero() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(5.0, LengthUnit.FEET),
                new QuantityLength(0.0, LengthUnit.INCHES),
                LengthUnit.YARDS);

        assertEquals(5.0 / 3.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    // Verifies adding negative lengths with an explicit target unit.
    @Test
    void testAddition_ExplicitTargetUnit_NegativeValues() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(5.0, LengthUnit.FEET),
                new QuantityLength(-2.0, LengthUnit.FEET),
                LengthUnit.INCHES);

        assertEquals(36.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies explicit null target unit throws IllegalArgumentException.
    @Test
    void testAddition_ExplicitTargetUnit_NullTargetUnit() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength second =
                new QuantityLength(12.0, LengthUnit.INCHES);

        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(first, second, null));
    }

    // Verifies adding large unit to small target unit scales accurately.
    @Test
    void testAddition_ExplicitTargetUnit_LargeToSmallScale() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(1000.0, LengthUnit.FEET),
                new QuantityLength(500.0, LengthUnit.FEET),
                LengthUnit.INCHES);

        assertEquals(18000.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies adding small unit to large target unit scales accurately.
    @Test
    void testAddition_ExplicitTargetUnit_SmallToLargeScale() {
        QuantityLength result = QuantityLength.add(
                new QuantityLength(12.0, LengthUnit.INCHES),
                new QuantityLength(12.0, LengthUnit.INCHES),
                LengthUnit.YARDS);

        assertEquals(2.0 / 3.0, result.getValue(), 1e-9);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    // Verifies explicit-target addition leaves original objects unchanged.
    @Test
    void testAddition_ExplicitTargetUnit_OriginalObjectsUnchanged() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength second =
                new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength.add(first, second, LengthUnit.YARDS);

        assertEquals(1.0, first.getValue(), 1e-9);
        assertEquals(LengthUnit.FEET, first.getUnit());

        assertEquals(12.0, second.getValue(), 1e-9);
        assertEquals(LengthUnit.INCHES, second.getUnit());
    }

    // Verifies explicit-target addition rejects null first operand.
    @Test
    void testAddition_ExplicitTargetUnit_NullFirstOperand() {
        QuantityLength second =
                new QuantityLength(12.0, LengthUnit.INCHES);

        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        null, second, LengthUnit.FEET));
    }

    // Verifies explicit-target addition rejects null second operand.
    @Test
    void testAddition_ExplicitTargetUnit_NullSecondOperand() {
        QuantityLength first =
                new QuantityLength(1.0, LengthUnit.FEET);

        assertThrows(IllegalArgumentException.class,
                () -> QuantityLength.add(
                        first, null, LengthUnit.FEET));
    }

    // Verifies FEET enum conversion factor.
    @Test
    void testLengthUnitEnum_FeetConstant() {
        assertEquals(1.0, LengthUnit.FEET.getConversionFactor());
    }

    // Verifies INCHES enum conversion factor.
    @Test
    void testLengthUnitEnum_InchesConstant() {
        assertEquals(1.0 / 12.0, LengthUnit.INCHES.getConversionFactor());
    }

    // Verifies YARDS enum conversion factor.
    @Test
    void testLengthUnitEnum_YardsConstant() {
        assertEquals(3.0, LengthUnit.YARDS.getConversionFactor());
    }

    // Verifies CENTIMETERS enum conversion factor.
    @Test
    void testLengthUnitEnum_CentimetersConstant() {
        assertEquals(
                0.393701 / 12.0,
                LengthUnit.CENTIMETERS.getConversionFactor()
        );
    }

    // Verifies LengthUnit.convertToBaseUnit converts to feet.
    @Test
    void testConvertToBaseUnit() {
        assertEquals(5.0, LengthUnit.FEET.convertToBaseUnit(5.0));
        assertEquals(1.0, LengthUnit.INCHES.convertToBaseUnit(12.0));
        assertEquals(3.0, LengthUnit.YARDS.convertToBaseUnit(1.0));
        assertEquals(1.0, LengthUnit.CENTIMETERS.convertToBaseUnit(30.48), 0.0001);
    }

    // Verifies LengthUnit.convertFromBaseUnit converts from feet.
    @Test
    void testConvertFromBaseUnit() {
        assertEquals(2.0, LengthUnit.FEET.convertFromBaseUnit(2.0));
        assertEquals(12.0, LengthUnit.INCHES.convertFromBaseUnit(1.0));
        assertEquals(1.0, LengthUnit.YARDS.convertFromBaseUnit(3.0));
        assertEquals(30.48, LengthUnit.CENTIMETERS.convertFromBaseUnit(1.0), 0.0001);
    }

    // Verifies refactored LengthUnit equality in QuantityLength.
    @Test
    void testRefactoredEquality() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
    }

    // Verifies refactored LengthUnit conversion in QuantityLength.
    @Test
    void testRefactoredConversion() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);

        QuantityLength result = feet.convertTo(LengthUnit.INCHES);

        assertEquals(12.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies refactored LengthUnit addition in QuantityLength.
    @Test
    void testRefactoredAddition() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength result = feet.add(inches, LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies refactored LengthUnit addition with target unit.
    @Test
    void testRefactoredAdditionWithTargetUnit() {
        QuantityLength feet = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength inches = new QuantityLength(12.0, LengthUnit.INCHES);

        QuantityLength result = feet.add(inches, LengthUnit.YARDS);

        assertEquals(2.0 / 3.0, result.getValue(), 0.0001);
        assertEquals(LengthUnit.YARDS, result.getUnit());
    }

    // Verifies converting centimeters to inches.
    @Test
    void testCentimetersToInches() {
        QuantityLength centimeters =
                new QuantityLength(2.54, LengthUnit.CENTIMETERS);

        QuantityLength result = centimeters.convertTo(LengthUnit.INCHES);

        assertEquals(1.0, result.getValue(), 0.0001);
    }

    // Verifies WeightUnit conversion factors.
    @Test
    void testWeightUnitConversionFactors() {
        assertEquals(1.0, WeightUnit.KILOGRAM.getConversionFactor());
        assertEquals(0.001, WeightUnit.GRAM.getConversionFactor());
        assertEquals(0.453592, WeightUnit.POUND.getConversionFactor());
    }

    // Verifies WeightUnit.convertToBaseUnit converts to kilograms.
    @Test
    void testWeightConvertToBaseUnit() {
        assertEquals(1.0, WeightUnit.KILOGRAM.convertToBaseUnit(1.0));
        assertEquals(1.0, WeightUnit.GRAM.convertToBaseUnit(1000.0));
        assertEquals(0.453592, WeightUnit.POUND.convertToBaseUnit(1.0));
    }

    // Verifies WeightUnit.convertFromBaseUnit converts from kilograms.
    @Test
    void testWeightConvertFromBaseUnit() {
        assertEquals(1.0, WeightUnit.KILOGRAM.convertFromBaseUnit(1.0));
        assertEquals(1000.0, WeightUnit.GRAM.convertFromBaseUnit(1.0));
        assertEquals(1.0 / 0.453592,
                WeightUnit.POUND.convertFromBaseUnit(1.0), 0.000001);
    }

    // Verifies same-unit weight equality.
    @Test
    void testWeightEquality_SameUnit() {
        assertEquals(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
        );
    }

    // Verifies kilogram to gram weight equality.
    @Test
    void testWeightEquality_KilogramToGram() {
        assertEquals(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(1000.0, WeightUnit.GRAM)
        );
    }

    // Verifies gram to kilogram weight equality.
    @Test
    void testWeightEquality_GramToKilogram() {
        assertEquals(
                new QuantityWeight(1000.0, WeightUnit.GRAM),
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
        );
    }

    // Verifies pound to gram weight equality.
    @Test
    void testWeightEquality_PoundToGram() {
        assertEquals(
                new QuantityWeight(1.0, WeightUnit.POUND),
                new QuantityWeight(453.592, WeightUnit.GRAM)
        );
    }

    // Verifies unequal weights compare as not equal.
    @Test
    void testWeightEquality_DifferentValues() {
        assertNotEquals(
                new QuantityWeight(1.0, WeightUnit.KILOGRAM),
                new QuantityWeight(2.0, WeightUnit.KILOGRAM)
        );
    }

    // Verifies weight equals null returns false.
    @Test
    void testWeightEquality_NullComparison() {
        QuantityWeight weight =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertNotEquals(null, weight);
    }

    // Verifies reflexivity of QuantityWeight.equals.
    @Test
    void testWeightEquality_SameReference() {
        QuantityWeight weight =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertEquals(weight, weight);
    }

    // Verifies QuantityWeight is never equal to QuantityLength.
    @Test
    void testWeightEquality_LengthIncompatibility() {
        QuantityWeight weight =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityLength length =
                new QuantityLength(1.0, LengthUnit.FEET);

        assertNotEquals(weight, length);
    }

    // Verifies equivalent weights share identical hash codes.
    @Test
    void testWeightEquality_HashCodeConsistency() {
        QuantityWeight kilogram =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        QuantityWeight gram =
                new QuantityWeight(1000.0, WeightUnit.GRAM);

        assertEquals(kilogram, gram);
        assertEquals(kilogram.hashCode(), gram.hashCode());
    }

    // Verifies converting kilograms to grams.
    @Test
    void testWeightConversion_KilogramToGram() {
        QuantityWeight result =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                        .convertTo(WeightUnit.GRAM);

        assertEquals(1000.0, result.getValue(), 0.000001);
        assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    // Verifies converting pounds to kilograms.
    @Test
    void testWeightConversion_PoundToKilogram() {
        QuantityWeight result =
                new QuantityWeight(2.0, WeightUnit.POUND)
                        .convertTo(WeightUnit.KILOGRAM);

        assertEquals(0.907184, result.getValue(), 0.000001);
    }

    // Verifies converting grams to pounds.
    @Test
    void testWeightConversion_GramToPound() {
        QuantityWeight result =
                new QuantityWeight(500.0, WeightUnit.GRAM)
                        .convertTo(WeightUnit.POUND);

        assertEquals(500.0 / 453.592, result.getValue(), 0.000001);
    }

    // Verifies round-trip weight conversion preserves value.
    @Test
    void testWeightConversion_RoundTrip() {
        QuantityWeight original =
                new QuantityWeight(1.5, WeightUnit.KILOGRAM);

        QuantityWeight result =
                original.convertTo(WeightUnit.GRAM)
                        .convertTo(WeightUnit.KILOGRAM);

        assertEquals(original.getValue(), result.getValue(), 0.000001);
    }

    // Verifies adding weights in the same unit.
    @Test
    void testWeightAddition_SameUnit() {
        QuantityWeight result =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                        .add(new QuantityWeight(2.0, WeightUnit.KILOGRAM));

        assertEquals(3.0, result.getValue(), 0.000001);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    // Verifies adding weights across different units.
    @Test
    void testWeightAddition_CrossUnit() {
        QuantityWeight result =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                        .add(new QuantityWeight(1000.0, WeightUnit.GRAM));

        assertEquals(2.0, result.getValue(), 0.000001);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    // Verifies adding weights with an explicit target unit.
    @Test
    void testWeightAddition_ExplicitTargetUnit() {
        QuantityWeight result =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM)
                        .add(
                                new QuantityWeight(1000.0, WeightUnit.GRAM),
                                WeightUnit.GRAM
                        );

        assertEquals(2000.0, result.getValue(), 0.000001);
        assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    // Verifies adding pounds and kilograms.
    @Test
    void testWeightAddition_PoundAndKilogram() {
        QuantityWeight result =
                new QuantityWeight(2.0, WeightUnit.POUND)
                        .add(new QuantityWeight(1.0, WeightUnit.KILOGRAM));

        assertEquals(
                2.0 + (1.0 / 0.453592),
                result.getValue(),
                0.000001
        );
        assertEquals(WeightUnit.POUND, result.getUnit());
    }

    // Verifies adding zero weight preserves value.
    @Test
    void testWeightAddition_Zero() {
        QuantityWeight result =
                new QuantityWeight(5.0, WeightUnit.KILOGRAM)
                        .add(new QuantityWeight(0.0, WeightUnit.GRAM));

        assertEquals(5.0, result.getValue(), 0.000001);
    }

    // Verifies adding negative weights works properly.
    @Test
    void testWeightAddition_NegativeValues() {
        QuantityWeight result =
                new QuantityWeight(5.0, WeightUnit.KILOGRAM)
                        .add(new QuantityWeight(-2000.0, WeightUnit.GRAM));

        assertEquals(3.0, result.getValue(), 0.000001);
    }

    // Verifies QuantityWeight constructor rejects null unit.
    @Test
    void testWeightConstructor_NullUnit() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new QuantityWeight(1.0, null)
        );
    }

    // Verifies QuantityWeight constructor rejects non-finite values.
    @Test
    void testWeightConstructor_InvalidValue() {
        assertThrows(
                IllegalArgumentException.class,
                () -> new QuantityWeight(Double.NaN, WeightUnit.KILOGRAM)
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new QuantityWeight(Double.POSITIVE_INFINITY, WeightUnit.KILOGRAM)
        );
    }

    // Verifies QuantityWeight.add rejects null operands.
    @Test
    void testWeightAddition_NullMeasurement() {
        QuantityWeight weight =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertThrows(
                IllegalArgumentException.class,
                () -> weight.add(null)
        );
    }

    // Verifies QuantityWeight.convertTo rejects null target unit.
    @Test
    void testWeightConversion_NullTargetUnit() {
        QuantityWeight weight =
                new QuantityWeight(1.0, WeightUnit.KILOGRAM);

        assertThrows(
                NullPointerException.class,
                () -> weight.convertTo(null)
        );
    }

}
