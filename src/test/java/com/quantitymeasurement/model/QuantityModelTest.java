/*
 * Class Name  : QuantityModelTest
 * Description : Tests QuantityModel validation, base unit conversion,
 *               and measurement category detection.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.model;

import com.quantitymeasurement.LengthUnit;
import com.quantitymeasurement.TemperatureUnit;
import com.quantitymeasurement.VolumeUnit;
import com.quantitymeasurement.WeightUnit;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class QuantityModelTest {

    // Verifies constructor rejects a null measurement unit.
    @Test
    void testConstructorValidation() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new QuantityModel<>(10.0, null)
        );
        assertEquals("Measurement unit cannot be null", ex.getMessage());
    }

    // Verifies getters, base unit conversions, and measurement type across unit categories.
    @Test
    void testGettersAndBaseConversion() {
        QuantityModel<LengthUnit> lengthModel = new QuantityModel<>(24.0, LengthUnit.INCHES);
        assertEquals(24.0, lengthModel.getValue());
        assertEquals(LengthUnit.INCHES, lengthModel.getUnit());
        assertEquals(2.0, lengthModel.getBaseValue(), 1e-6);
        assertEquals("LengthUnit", lengthModel.getMeasurementType());
        assertTrue(lengthModel.toString().contains("INCHES"));

        QuantityModel<WeightUnit> weightModel = new QuantityModel<>(500.0, WeightUnit.GRAM);
        assertEquals(0.5, weightModel.getBaseValue(), 1e-6);
        assertEquals("WeightUnit", weightModel.getMeasurementType());

        QuantityModel<VolumeUnit> volumeModel = new QuantityModel<>(1000.0, VolumeUnit.MILLILITRE);
        assertEquals(1.0, volumeModel.getBaseValue(), 1e-6);
        assertEquals("VolumeUnit", volumeModel.getMeasurementType());

        QuantityModel<TemperatureUnit> tempModel = new QuantityModel<>(0.0, TemperatureUnit.CELSIUS);
        assertEquals(273.15, tempModel.getBaseValue(), 1e-6);
        assertEquals("TemperatureUnit", tempModel.getMeasurementType());
    }
}
