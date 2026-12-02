
/*
 * Class Name  : VolumeUnit
 * Description : Defines volume units and their conversion factors.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement;

public enum VolumeUnit implements IMeasurable {

    LITRE(1.0),
    MILLILITRE(0.001),
    GALLON(3.78541);

    private final double conversionFactor;

    VolumeUnit(double conversionFactor) {
        this.conversionFactor = conversionFactor;
    }

    // Returns the conversion factor relative to LITRE.
    @Override
    public double getConversionFactor() {
        return conversionFactor;
    }

    // Converts a volume value from this unit to LITRE.
    @Override
    public double convertToBaseUnit(double value) {
        return value * conversionFactor;
    }

    // Converts a base value in LITRE into this unit.
    @Override
    public double convertFromBaseUnit(double baseValue) {
        return baseValue / conversionFactor;
    }

    // Returns the enum constant name for this volume unit.
    @Override
    public String getUnitName() {
        return name();
    }
}
