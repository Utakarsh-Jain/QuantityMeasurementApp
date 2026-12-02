
/*
 * Class Name  : LengthUnit
 * Description : Defines length units and their conversions.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement;

public enum LengthUnit implements IMeasurable {

    FEET(1.0),
    INCHES(1.0 / 12.0),
    YARDS(3.0),
    CENTIMETERS(0.393701 / 12.0);

    private final double conversionFactor;

    LengthUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    // Returns the conversion factor relative to FEET.
    @Override
    public double getConversionFactor() {
        return conversionFactor;
    }

    // Converts a length value from this unit to FEET.
    @Override
    public double convertToBaseUnit(double value) {
        return value * conversionFactor;
    }

    // Converts a base value in FEET into this unit.
    @Override
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / conversionFactor;
    }

    // Returns the enum constant name for this length unit.
    @Override
    public String getUnitName() {
        return name();
    }
}
