
/*
 * Class Name  : WeightUnit
 * Description : Defines weight units and their conversions.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement;

public enum WeightUnit implements IMeasurable {

    KILOGRAM(1.0),
    GRAM(0.001),
    POUND(0.453592);

    private final double conversionFactor;

    WeightUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    // Returns the conversion factor relative to KILOGRAM.
    @Override
    public double getConversionFactor() {
        return conversionFactor;
    }

    // Converts a weight value from this unit to KILOGRAM.
    @Override
    public double convertToBaseUnit(double value) {
        return value * conversionFactor;
    }

    // Converts a base value in KILOGRAM into this unit.
    @Override
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / conversionFactor;
    }

    // Returns the enum constant name for this weight unit.
    @Override
    public String getUnitName() {
        return name();
    }
}
