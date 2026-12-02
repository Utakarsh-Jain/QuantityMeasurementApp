
/*
 * Class Name  : IMeasurable
 * Description : Defines the common contract for measurement units.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement;

public interface IMeasurable {

    SupportsArithmetic DEFAULT_ARITHMETIC_SUPPORT = () -> true;

    // Returns the unit's multiplier relative to the category base unit.
    double getConversionFactor();

    // Converts a value in this unit to the category base unit.
    double convertToBaseUnit(double value);

    // Converts a base-unit value into this unit.
    double convertFromBaseUnit(double baseValue);

    // Returns the canonical uppercase unit name.
    String getUnitName();

    // Indicates whether arithmetic operations are supported by this unit.
    default boolean supportsArithmetic() {
        return DEFAULT_ARITHMETIC_SUPPORT.isSupported();
    }

    default boolean supportsAddition() {
        return supportsArithmetic();
    }

    default boolean supportsSubtraction() {
        return supportsArithmetic();
    }

    default boolean supportsDivision() {
        return supportsArithmetic();
    }

    default void validateOperationSupport(String operation) {
        // Supported by default.
    }
    // Resolves the measurement category class name for a given unit name.
    static String getMeasurementType(String unitName) {
        return getUnit(unitName).getClass().getSimpleName();
    }

    // Resolves an IMeasurable enum constant across all supported measurement categories.
    static IMeasurable getUnit(String unitName) {
        if (unitName == null || unitName.isBlank()) {
            throw new IllegalArgumentException("Unit name cannot be null or empty");
        }

        String normalizedName = unitName.trim().toUpperCase();

        try {
            return LengthUnit.valueOf(normalizedName);
        } catch (IllegalArgumentException ignored) {
        }

        try {
            return WeightUnit.valueOf(normalizedName);
        } catch (IllegalArgumentException ignored) {
        }

        try {
            return VolumeUnit.valueOf(normalizedName);
        } catch (IllegalArgumentException ignored) {
        }

        try {
            return TemperatureUnit.valueOf(normalizedName);
        } catch (IllegalArgumentException ignored) {
        }

        throw new IllegalArgumentException("Unsupported measurement unit: " + unitName);
    }
}
