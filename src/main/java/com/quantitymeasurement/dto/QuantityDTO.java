
/*
 * Class Name  : QuantityDTO
 * Description : Transfers measurement data between application layers.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement.dto;

import com.quantitymeasurement.IMeasurable;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;

public class QuantityDTO {

    private double value;

    @NotBlank(message = "Measurement unit cannot be empty")
    private String unit;

    private String measurementType;

    // Default constructor for JSON/XML deserialization.
    public QuantityDTO() {
    }

    // Initializes a DTO and automatically resolves its measurementType from unit.
    public QuantityDTO(double value, String unit) {
        this.value = value;
        this.unit = unit;
        this.measurementType = IMeasurable.getMeasurementType(unit);
    }

    // Initializes a DTO with explicit value, measurementType, and unit.
    public QuantityDTO(double value, String measurementType, String unit) {
        this.value = value;
        this.measurementType = measurementType;
        this.unit = unit;
    }

    // Returns the numeric measurement value.
    public double getValue() {
        return value;
    }

    // Sets the numeric measurement value.
    public void setValue(double value) {
        this.value = value;
    }

    // Bean Validation check ensuring the numeric value is finite.
    @AssertTrue(message = "Measurement value must be finite")
    public boolean isValueFinite() {
        return Double.isFinite(value);
    }

    // Returns the unit name.
    public String getUnit() {
        return unit;
    }

    // Sets the unit name and updates measurementType accordingly.
    public void setUnit(String unit) {
        this.unit = unit;

        if (unit == null || unit.isBlank()) {
            this.measurementType = null;
            return;
        }

        this.measurementType = IMeasurable.getMeasurementType(unit);
    }

    // Returns the resolved measurement category name.
    public String getMeasurementType() {
        return measurementType;
    }

    // Sets the measurement category name.
    public void setMeasurementType(String measurementType) {
        this.measurementType = measurementType;
    }

    // Returns a string representation of the DTO.
    @Override
    public String toString() {
        return "QuantityDTO{" +
                "value=" + value +
                ", unit='" + unit + '\'' +
                ", measurementType='" + measurementType + '\'' +
                '}';
    }
}
