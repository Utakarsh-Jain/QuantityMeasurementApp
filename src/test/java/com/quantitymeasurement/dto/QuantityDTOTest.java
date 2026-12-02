/*
 * Class Name  : QuantityDTOTest
 * Description : Tests QuantityDTO constructors, mutators, unit type resolution,
 *               and Jakarta Bean Validation rules.
 * Author      : Utakarsh Jain
 * Date        : 02/12/2026
 */
package com.quantitymeasurement.dto;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class QuantityDTOTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    // Initializes the Jakarta Bean Validator once for all tests.
    @BeforeAll
    static void initValidator() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    // Closes the ValidatorFactory after tests complete.
    @AfterAll
    static void closeValidator() {
        if (validatorFactory != null) {
            validatorFactory.close();
        }
    }

    // Verifies no-arg, two-arg, and three-arg constructors populate fields properly.
    @Test
    void testConstructorsAndGetters() {
        QuantityDTO empty = new QuantityDTO();
        assertNull(empty.getUnit());
        assertNull(empty.getMeasurementType());

        QuantityDTO twoArg = new QuantityDTO(5.0, "FEET");
        assertEquals(5.0, twoArg.getValue());
        assertEquals("FEET", twoArg.getUnit());
        assertEquals("LengthUnit", twoArg.getMeasurementType());

        QuantityDTO threeArg = new QuantityDTO(10.0, "WeightUnit", "KILOGRAM");
        assertEquals(10.0, threeArg.getValue());
        assertEquals("WeightUnit", threeArg.getMeasurementType());
        assertEquals("KILOGRAM", threeArg.getUnit());
    }

    // Verifies setters update measurementType and clear it on blank/null units.
    @Test
    void testSettersAndToString() {
        QuantityDTO dto = new QuantityDTO();
        dto.setValue(2.5);
        dto.setUnit("LITRE");

        assertEquals(2.5, dto.getValue());
        assertEquals("LITRE", dto.getUnit());
        assertEquals("VolumeUnit", dto.getMeasurementType());
        assertTrue(dto.toString().contains("LITRE"));
        assertTrue(dto.toString().contains("VolumeUnit"));

        dto.setUnit("  ");
        assertNull(dto.getMeasurementType());

        dto.setUnit(null);
        assertNull(dto.getMeasurementType());

        dto.setMeasurementType("CustomType");
        assertEquals("CustomType", dto.getMeasurementType());
    }

    // Verifies invalid unit names fail eagerly when constructing or setting unit.
    @Test
    void testSetUnit_InvalidUnitThrows() {
        QuantityDTO dto = new QuantityDTO();
        assertThrows(IllegalArgumentException.class, () -> dto.setUnit("INVALID_UNIT"));
        assertThrows(IllegalArgumentException.class, () -> new QuantityDTO(1.0, "INVALID_UNIT"));
    }

    // Verifies @NotBlank unit and @AssertTrue finite value validation constraints.
    @Test
    void testBeanValidation() {
        QuantityDTO valid = new QuantityDTO(12.0, "INCHES");
        assertTrue(validator.validate(valid).isEmpty());
        assertTrue(valid.isValueFinite());

        QuantityDTO blankUnit = new QuantityDTO();
        blankUnit.setValue(10.0);
        blankUnit.setUnit("");
        Set<ConstraintViolation<QuantityDTO>> blankViolations = validator.validate(blankUnit);
        assertFalse(blankViolations.isEmpty());

        QuantityDTO infiniteValue = new QuantityDTO(Double.POSITIVE_INFINITY, "FEET");
        assertFalse(infiniteValue.isValueFinite());
        Set<ConstraintViolation<QuantityDTO>> finiteViolations = validator.validate(infiniteValue);
        assertFalse(finiteViolations.isEmpty());
    }
}
