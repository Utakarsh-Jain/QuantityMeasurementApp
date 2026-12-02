
/*
 * Class Name  : QuantityTest
 * Description : Tests generic quantity operations across
 *               length and weight measurement categories.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityTest {

    // Verifies LengthUnit implements IMeasurable conversion and naming methods.
    @Test
    void testIMeasurable_LengthUnitImplementation() {
        IMeasurable unit = LengthUnit.FEET;

        assertEquals(1.0, unit.getConversionFactor());
        assertEquals(2.0, unit.convertToBaseUnit(2.0));
        assertEquals(2.0, unit.convertFromBaseUnit(2.0));
        assertEquals("FEET", unit.getUnitName());
    }

    // Verifies WeightUnit implements IMeasurable conversion and naming methods.
    @Test
    void testIMeasurable_WeightUnitImplementation() {
        IMeasurable unit = WeightUnit.KILOGRAM;

        assertEquals(1.0, unit.getConversionFactor());
        assertEquals(2.0, unit.convertToBaseUnit(2.0));
        assertEquals(2.0, unit.convertFromBaseUnit(2.0));
        assertEquals("KILOGRAM", unit.getUnitName());
    }

    // Verifies equal lengths in feet and inches compare equal and share hashCode.
    @Test
    void testGenericQuantity_LengthEquality() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        assertEquals(feet, inches);
        assertEquals(feet.hashCode(), inches.hashCode());
    }

    // Verifies equal weights in kilograms and grams compare equal and share hashCode.
    @Test
    void testGenericQuantity_WeightEquality() {
        Quantity<WeightUnit> kg =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> grams =
                new Quantity<>(1000.0, WeightUnit.GRAM);

        assertEquals(kg, grams);
        assertEquals(kg.hashCode(), grams.hashCode());
    }

    // Verifies quantities from different categories are never equal.
    @Test
    void testCrossCategoryPrevention() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<WeightUnit> kg =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        assertNotEquals(feet, kg);
    }

    // Verifies converting feet to inches yields 12 inches.
    @Test
    void testLengthConversion() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> result =
                feet.convertTo(LengthUnit.INCHES);

        assertEquals(12.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies converting kilograms to grams yields 1000 grams.
    @Test
    void testWeightConversion() {
        Quantity<WeightUnit> kg =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> result =
                kg.convertTo(WeightUnit.GRAM);

        assertEquals(1000.0, result.getValue(), 0.000001);
        assertEquals(WeightUnit.GRAM, result.getUnit());
    }

    // Verifies adding feet and inches into feet yields 2 feet.
    @Test
    void testLengthAddition() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result =
                feet.add(inches, LengthUnit.FEET);

        assertEquals(2.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies adding kilograms and grams into kilograms yields 2 kilograms.
    @Test
    void testWeightAddition() {
        Quantity<WeightUnit> kg =
                new Quantity<>(1.0, WeightUnit.KILOGRAM);

        Quantity<WeightUnit> grams =
                new Quantity<>(1000.0, WeightUnit.GRAM);

        Quantity<WeightUnit> result =
                kg.add(grams, WeightUnit.KILOGRAM);

        assertEquals(2.0, result.getValue(), 0.000001);
        assertEquals(WeightUnit.KILOGRAM, result.getUnit());
    }

    // Verifies two-arg addition defaults to the receiver's unit.
    @Test
    void testAddition_DefaultTargetUnit() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        Quantity<LengthUnit> result = feet.add(inches);

        assertEquals(2.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies constructor rejects a null unit.
    @Test
    void testConstructor_NullUnit() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(1.0, null));
    }

    // Verifies constructor rejects NaN values.
    @Test
    void testConstructor_NaNValue() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(Double.NaN, LengthUnit.FEET));
    }

    // Verifies constructor rejects infinite values.
    @Test
    void testConstructor_InfiniteValue() {
        assertThrows(IllegalArgumentException.class,
                () -> new Quantity<>(Double.POSITIVE_INFINITY,
                        WeightUnit.KILOGRAM));
    }

    // Verifies convertTo rejects a null target unit.
    @Test
    void testConversion_NullTargetUnit() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        assertThrows(NullPointerException.class,
                () -> feet.convertTo(null));
    }

    // Verifies add rejects a null operand.
    @Test
    void testAddition_NullQuantity() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        assertThrows(NullPointerException.class,
                () -> feet.add(null));
    }

    // Verifies convertTo returns a new Quantity without mutating the original.
    @Test
    void testImmutability() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                feet.convertTo(LengthUnit.INCHES);

        assertEquals(1.0, feet.getValue());
        assertEquals(12.0, inches.getValue());
        assertNotSame(feet, inches);
    }

    // Verifies QuantityMeasurementApp generic demonstration helper methods.
    @Test
    void testDemonstrationMethods() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        Quantity<LengthUnit> inches =
                new Quantity<>(12.0, LengthUnit.INCHES);

        assertTrue(QuantityMeasurementApp.demonstrateEquality(feet, inches));

        assertEquals(12.0,
                QuantityMeasurementApp.demonstrateConversion(
                        feet, LengthUnit.INCHES).getValue(), 0.000001);

        assertEquals(2.0,
                QuantityMeasurementApp.demonstrateAddition(
                        feet, inches, LengthUnit.FEET).getValue(), 0.000001);
    }

    // Verifies Quantity.toString formatting.
    @Test
    void testToString() {
        Quantity<LengthUnit> feet =
                new Quantity<>(1.0, LengthUnit.FEET);

        assertEquals("Quantity(1.0, FEET)", feet.toString());
    }


    // Verifies conversion factors for LITRE, MILLILITRE, and GALLON.
    @Test
    void testVolumeUnitConversionFactors() {
        assertEquals(1.0, VolumeUnit.LITRE.getConversionFactor());
        assertEquals(0.001, VolumeUnit.MILLILITRE.getConversionFactor());
        assertEquals(3.78541, VolumeUnit.GALLON.getConversionFactor());
    }

    // Verifies base unit conversions to and from LITRE for all volume units.
    @Test
    void testVolumeUnitBaseConversions() {
        assertEquals(5.0, VolumeUnit.LITRE.convertToBaseUnit(5.0), 0.000001);
        assertEquals(1.0, VolumeUnit.MILLILITRE.convertToBaseUnit(1000.0), 0.000001);
        assertEquals(3.78541, VolumeUnit.GALLON.convertToBaseUnit(1.0), 0.000001);

        assertEquals(2.0, VolumeUnit.LITRE.convertFromBaseUnit(2.0), 0.000001);
        assertEquals(1000.0, VolumeUnit.MILLILITRE.convertFromBaseUnit(1.0), 0.000001);
        assertEquals(1.0, VolumeUnit.GALLON.convertFromBaseUnit(3.78541), 0.000001);
    }

    // Verifies symmetric equality between 1 litre and 1000 millilitres.
    @Test
    void testVolumeEquality() {
        Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> millilitre = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

        assertEquals(litre, millilitre);
        assertEquals(millilitre, litre);
    }

    // Verifies conversions among litre, millilitre, and gallon.
    @Test
    void testVolumeConversion() {
        Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);

        assertEquals(
                1000.0,
                litre.convertTo(VolumeUnit.MILLILITRE).getValue(),
                0.000001
        );

        assertEquals(
                3.78541,
                new Quantity<>(1.0, VolumeUnit.GALLON)
                        .convertTo(VolumeUnit.LITRE).getValue(),
                0.000001
        );

        assertEquals(
                1.0,
                new Quantity<>(3.78541, VolumeUnit.LITRE)
                        .convertTo(VolumeUnit.GALLON).getValue(),
                0.000001
        );
    }

    // Verifies addition across volume units.
    @Test
    void testVolumeAddition() {
        Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> millilitre = new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

        assertEquals(2.0, litre.add(millilitre).getValue(), 0.000001);
        assertEquals(2000.0,
                litre.add(millilitre, VolumeUnit.MILLILITRE).getValue(),
                0.000001);
        assertEquals(2.0,
                new Quantity<>(3.78541, VolumeUnit.LITRE)
                        .add(new Quantity<>(1.0, VolumeUnit.GALLON),
                                VolumeUnit.GALLON).getValue(),
                0.000001);
    }

    // Verifies volume quantities are not equal to length or weight quantities.
    @Test
    void testVolumeCategoryIsolation() {
        Quantity<VolumeUnit> litre = new Quantity<>(1.0, VolumeUnit.LITRE);

        assertNotEquals(litre, new Quantity<>(1.0, LengthUnit.FEET));
        assertNotEquals(litre, new Quantity<>(1.0, WeightUnit.KILOGRAM));
    }

    // Verifies zero, negative, and large values for volume conversion and addition.
    @Test
    void testVolumeEdgeCases() {
        Quantity<VolumeUnit> zero = new Quantity<>(0.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> negative = new Quantity<>(-1.0, VolumeUnit.LITRE);

        assertEquals(0.0,
                zero.convertTo(VolumeUnit.MILLILITRE).getValue(), 0.000001);

        assertEquals(-1000.0,
                negative.convertTo(VolumeUnit.MILLILITRE).getValue(), 0.000001);

        assertEquals(2_000_000.0,
                new Quantity<>(1_000_000.0, VolumeUnit.LITRE)
                        .add(new Quantity<>(1_000_000.0, VolumeUnit.LITRE))
                        .getValue(), 0.000001);
    }

    // Verifies round-trip conversion preserves volume precision.
    @Test
    void testVolumeRoundTripConversion() {
        Quantity<VolumeUnit> original =
                new Quantity<>(1.5, VolumeUnit.LITRE);

        double convertedBack = original
                .convertTo(VolumeUnit.MILLILITRE)
                .convertTo(VolumeUnit.LITRE)
                .getValue();

        assertEquals(1.5, convertedBack, 0.000001);
    }

    // Verifies adding zero volume leaves the original value unchanged.
    @Test
    void testVolumeAdditionWithZero() {
        Quantity<VolumeUnit> result =
                new Quantity<>(5.0, VolumeUnit.LITRE)
                        .add(new Quantity<>(0.0, VolumeUnit.MILLILITRE));

        assertEquals(5.0, result.getValue(), 0.000001);
    }

    // Verifies adding a negative volume subtracts appropriately.
    @Test
    void testVolumeAdditionWithNegativeValue() {
        Quantity<VolumeUnit> result =
                new Quantity<>(5.0, VolumeUnit.LITRE)
                        .add(new Quantity<>(-2000.0, VolumeUnit.MILLILITRE));

        assertEquals(3.0, result.getValue(), 0.000001);
    }

    // Verifies volume conversion and addition leave the original Quantity unchanged.
    @Test
    void testVolumeImmutability() {
        Quantity<VolumeUnit> original =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> converted =
                original.convertTo(VolumeUnit.MILLILITRE);

        Quantity<VolumeUnit> added =
                original.add(new Quantity<>(1.0, VolumeUnit.LITRE));

        assertEquals(1.0, original.getValue());
        assertEquals(1000.0, converted.getValue(), 0.000001);
        assertEquals(2.0, added.getValue(), 0.000001);
    }

    // Verifies equal volume quantities produce identical hash codes.
    @Test
    void testVolumeHashCodeConsistency() {
        Quantity<VolumeUnit> first =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> second =
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

        assertEquals(first, second);
        assertEquals(first.hashCode(), second.hashCode());
    }

    // Verifies generic demonstration helpers work with VolumeUnit.
    @Test
    void testVolumeGenericDemonstrationMethods() {
        Quantity<VolumeUnit> litre =
                new Quantity<>(1.0, VolumeUnit.LITRE);

        Quantity<VolumeUnit> millilitre =
                new Quantity<>(1000.0, VolumeUnit.MILLILITRE);

        assertTrue(QuantityMeasurementApp.demonstrateEquality(litre, millilitre));

        assertEquals(1000.0,
                QuantityMeasurementApp.demonstrateConversion(
                        litre, VolumeUnit.MILLILITRE).getValue(),
                0.000001);

        assertEquals(2.0,
                QuantityMeasurementApp.demonstrateAddition(
                        litre, millilitre, VolumeUnit.LITRE).getValue(),
                0.000001);
    }
    // Verifies subtraction between quantities sharing the same unit.
    @Test
    void testSubtractionSameUnit() {
        Quantity<LengthUnit> result =
                new Quantity<>(10.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(4.0, LengthUnit.FEET));

        assertEquals(6.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.FEET, result.getUnit());
    }

    // Verifies subtraction across different units in the same category.
    @Test
    void testSubtractionDifferentUnits() {
        Quantity<LengthUnit> result =
                new Quantity<>(1.0, LengthUnit.FEET)
                        .subtract(new Quantity<>(6.0, LengthUnit.INCHES));

        assertEquals(0.5, result.getValue(), 0.000001);
    }

    // Verifies subtraction converts the difference to an explicit target unit.
    @Test
    void testSubtractionWithExplicitTargetUnit() {
        Quantity<LengthUnit> result =
                new Quantity<>(1.0, LengthUnit.FEET)
                        .subtract(
                                new Quantity<>(6.0, LengthUnit.INCHES),
                                LengthUnit.INCHES
                        );

        assertEquals(6.0, result.getValue(), 0.000001);
        assertEquals(LengthUnit.INCHES, result.getUnit());
    }

    // Verifies subtraction produces negative values when subtrahend exceeds minuend.
    @Test
    void testSubtractionNegativeResult() {
        Quantity<WeightUnit> result =
                new Quantity<>(2.0, WeightUnit.KILOGRAM)
                        .subtract(new Quantity<>(5.0, WeightUnit.KILOGRAM));

        assertEquals(-3.0, result.getValue(), 0.000001);
    }

    // Verifies subtracting equivalent quantities yields zero.
    @Test
    void testSubtractionZeroResult() {
        Quantity<VolumeUnit> result =
                new Quantity<>(1.0, VolumeUnit.LITRE)
                        .subtract(new Quantity<>(1000.0, VolumeUnit.MILLILITRE));

        assertEquals(0.0, result.getValue(), 0.000001);
    }

    // Verifies subtraction preserves small decimal precision.
    @Test
    void testSubtractionPreservesSmallPrecision() {
        Quantity<VolumeUnit> result =
                new Quantity<>(0.001, VolumeUnit.LITRE)
                        .subtract(new Quantity<>(0.0005, VolumeUnit.LITRE));

        assertEquals(0.0005, result.getValue(), 0.000000001);
    }

    // Verifies subtract rejects a null operand.
    @Test
    void testSubtractionNullOther() {
        Quantity<LengthUnit> quantity =
                new Quantity<>(10.0, LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> quantity.subtract(null)
        );
    }

    // Verifies subtract rejects a null target unit.
    @Test
    void testSubtractionNullTargetUnit() {
        Quantity<LengthUnit> quantity =
                new Quantity<>(10.0, LengthUnit.FEET);

        assertThrows(
                IllegalArgumentException.class,
                () -> quantity.subtract(
                        new Quantity<>(2.0, LengthUnit.FEET),
                        null
                )
        );
    }

    // Verifies subtract rejects operands from different measurement categories.
    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    void testSubtractionCrossCategory() {
        Quantity length = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity weight = new Quantity<>(5.0, WeightUnit.KILOGRAM);

        assertThrows(
                IllegalArgumentException.class,
                () -> length.subtract(weight)
        );
    }

    // Verifies subtraction does not mutate either operand.
    @Test
    void testSubtractionDoesNotModifyOriginalQuantities() {
        Quantity<LengthUnit> first =
                new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> second =
                new Quantity<>(4.0, LengthUnit.FEET);

        first.subtract(second);

        assertEquals(10.0, first.getValue());
        assertEquals(4.0, second.getValue());
    }
    // Verifies division between quantities sharing the same unit.
    @Test
    void testDivisionSameUnit() {
        double result =
                new Quantity<>(10.0, LengthUnit.FEET)
                        .divide(new Quantity<>(2.0, LengthUnit.FEET));

        assertEquals(5.0, result, 0.000001);
    }

    // Verifies division across different units in the same category.
    @Test
    void testDivisionDifferentUnits() {
        double result =
                new Quantity<>(1.0, LengthUnit.FEET)
                        .divide(new Quantity<>(6.0, LengthUnit.INCHES));

        assertEquals(2.0, result, 0.000001);
    }

    // Verifies dividing equivalent quantities returns a ratio of 1.0.
    @Test
    void testDivisionRatioOne() {
        double result =
                new Quantity<>(1.0, WeightUnit.KILOGRAM)
                        .divide(new Quantity<>(1000.0, WeightUnit.GRAM));

        assertEquals(1.0, result, 0.000001);
    }

    // Verifies dividing a smaller quantity by a larger one returns a fractional ratio.
    @Test
    void testDivisionRatioLessThanOne() {
        double result =
                new Quantity<>(2.0, VolumeUnit.LITRE)
                        .divide(new Quantity<>(4.0, VolumeUnit.LITRE));

        assertEquals(0.5, result, 0.000001);
    }

    // Verifies division handles negative operand values correctly.
    @Test
    void testDivisionNegativeValues() {
        double result =
                new Quantity<>(-10.0, LengthUnit.FEET)
                        .divide(new Quantity<>(2.0, LengthUnit.FEET));

        assertEquals(-5.0, result, 0.000001);
    }

    // Verifies division by zero throws ArithmeticException.
    @Test
    void testDivisionByZero() {
        Quantity<LengthUnit> quantity =
                new Quantity<>(10.0, LengthUnit.FEET);

        assertThrows(
                ArithmeticException.class,
                () -> quantity.divide(new Quantity<>(0.0, LengthUnit.INCHES))
        );
    }

    // Verifies divide rejects a null operand.
    @Test
    void testDivisionNullOther() {
        Quantity<WeightUnit> quantity =
                new Quantity<>(10.0, WeightUnit.KILOGRAM);

        assertThrows(
                IllegalArgumentException.class,
                () -> quantity.divide(null)
        );
    }

    // Verifies divide rejects operands from different measurement categories.
    @Test
    @SuppressWarnings({"rawtypes", "unchecked"})
    void testDivisionCrossCategory() {
        Quantity length = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity weight = new Quantity<>(5.0, WeightUnit.KILOGRAM);

        assertThrows(
                IllegalArgumentException.class,
                () -> length.divide(weight)
        );
    }

    // Verifies division does not mutate either operand.
    @Test
    void testDivisionDoesNotModifyOriginalQuantities() {
        Quantity<VolumeUnit> first =
                new Quantity<>(10.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> second =
                new Quantity<>(2.0, VolumeUnit.LITRE);

        first.divide(second);

        assertEquals(10.0, first.getValue());
        assertEquals(2.0, second.getValue());
    }

    // Verifies conversion factors for CELSIUS, FAHRENHEIT, and KELVIN.
    @Test
    void testTemperatureUnitConversionFactors() {
        assertEquals(1.0, TemperatureUnit.CELSIUS.getConversionFactor());
        assertEquals(5.0 / 9.0, TemperatureUnit.FAHRENHEIT.getConversionFactor());
        assertEquals(1.0, TemperatureUnit.KELVIN.getConversionFactor());
    }

    // Verifies converting 100 Celsius to 212 Fahrenheit.
    @Test
    void testCelsiusToFahrenheit() {
        Quantity<TemperatureUnit> celsius =
                new Quantity<>(100.0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> result =
                celsius.convertTo(TemperatureUnit.FAHRENHEIT);

        assertEquals(212.0, result.getValue(), 0.000001);
    }

    // Verifies converting 32 Fahrenheit to 0 Celsius.
    @Test
    void testFahrenheitToCelsius() {
        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> result =
                fahrenheit.convertTo(TemperatureUnit.CELSIUS);

        assertEquals(0.0, result.getValue(), 0.000001);
    }

    // Verifies converting 0 Celsius to 273.15 Kelvin.
    @Test
    void testCelsiusToKelvin() {
        Quantity<TemperatureUnit> celsius =
                new Quantity<>(0.0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> result =
                celsius.convertTo(TemperatureUnit.KELVIN);

        assertEquals(273.15, result.getValue(), 0.000001);
    }

    // Verifies converting 273.15 Kelvin to 0 Celsius.
    @Test
    void testKelvinToCelsius() {
        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(273.15, TemperatureUnit.KELVIN);

        Quantity<TemperatureUnit> result =
                kelvin.convertTo(TemperatureUnit.CELSIUS);

        assertEquals(0.0, result.getValue(), 0.000001);
    }

    // Verifies converting 32 Fahrenheit to 273.15 Kelvin.
    @Test
    void testFahrenheitToKelvin() {
        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> result =
                fahrenheit.convertTo(TemperatureUnit.KELVIN);

        assertEquals(273.15, result.getValue(), 0.000001);
    }

    // Verifies converting 273.15 Kelvin to 32 Fahrenheit.
    @Test
    void testKelvinToFahrenheit() {
        Quantity<TemperatureUnit> kelvin =
                new Quantity<>(273.15, TemperatureUnit.KELVIN);

        Quantity<TemperatureUnit> result =
                kelvin.convertTo(TemperatureUnit.FAHRENHEIT);

        assertEquals(32.0, result.getValue(), 0.000001);
    }

    // Verifies equality between 0 Celsius and 32 Fahrenheit.
    @Test
    void testTemperatureEqualityAcrossUnits() {
        Quantity<TemperatureUnit> celsius =
                new Quantity<>(0.0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> fahrenheit =
                new Quantity<>(32.0, TemperatureUnit.FAHRENHEIT);

        assertEquals(celsius, fahrenheit);
    }

    // Verifies add, subtract, and divide throw UnsupportedOperationException for temperature.
    @Test
    void testTemperatureArithmeticNotSupported() {
        Quantity<TemperatureUnit> first =
                new Quantity<>(25.0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(10.0, TemperatureUnit.CELSIUS);

        assertThrows(UnsupportedOperationException.class,
                () -> first.add(second));

        assertThrows(UnsupportedOperationException.class,
                () -> first.subtract(second));

        assertThrows(UnsupportedOperationException.class,
                () -> first.divide(second));
    }

    // Verifies temperature arithmetic exception message mentions Temperature.
    @Test
    void testTemperatureArithmeticExceptionMessage() {
        Quantity<TemperatureUnit> first =
                new Quantity<>(25.0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> second =
                new Quantity<>(10.0, TemperatureUnit.CELSIUS);

        UnsupportedOperationException exception =
                assertThrows(UnsupportedOperationException.class,
                        () -> first.add(second));

        assertTrue(exception.getMessage().contains("Temperature"));
    }

    // Verifies supportsArithmetic returns false for temperature and true for other units.
    @Test
    void testTemperatureArithmeticCapability() {
        assertFalse(TemperatureUnit.CELSIUS.supportsArithmetic());
        assertFalse(TemperatureUnit.FAHRENHEIT.supportsArithmetic());
        assertFalse(TemperatureUnit.KELVIN.supportsArithmetic());

        assertTrue(LengthUnit.FEET.supportsArithmetic());
        assertTrue(WeightUnit.KILOGRAM.supportsArithmetic());
        assertTrue(VolumeUnit.LITRE.supportsArithmetic());
    }

    // Verifies temperature quantities are never equal to non-temperature quantities.
    @Test
    void testTemperatureCrossCategoryEquality() {
        Quantity<TemperatureUnit> temperature =
                new Quantity<>(1.0, TemperatureUnit.CELSIUS);

        Quantity<LengthUnit> length =
                new Quantity<>(1.0, LengthUnit.FEET);

        assertNotEquals(temperature, length);
    }

    // Verifies round-trip Celsius-Fahrenheit-Celsius conversion preserves original value.
    @Test
    void testTemperatureConversionRoundTrip() {
        Quantity<TemperatureUnit> original =
                new Quantity<>(100.0, TemperatureUnit.CELSIUS);

        Quantity<TemperatureUnit> fahrenheit =
                original.convertTo(TemperatureUnit.FAHRENHEIT);

        Quantity<TemperatureUnit> convertedBack =
                fahrenheit.convertTo(TemperatureUnit.CELSIUS);

        assertEquals(original.getValue(), convertedBack.getValue(), 0.000001);
    }

}
