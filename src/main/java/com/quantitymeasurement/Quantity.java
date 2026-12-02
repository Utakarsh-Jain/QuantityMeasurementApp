
/*
 * Class Name  : Quantity
 * Description : Generic measurement class supporting arithmetic operations.
 * Author      : Utakarsh Jain
 * Date        : 19/11/2026
 */
package com.quantitymeasurement;

import java.util.Objects;
import java.util.function.DoubleBinaryOperator;

public class Quantity<U extends IMeasurable> {

    private final double value;
    private final U unit;

    private enum ArithmeticOperation {
        ADD((a, b) -> a + b),
        SUBTRACT((a, b) -> a - b),
        DIVIDE((a, b) -> {
            if (b == 0.0) {
                throw new ArithmeticException("Division by zero is not allowed");
            }
            return a / b;
        });

        private final DoubleBinaryOperator operator;

        ArithmeticOperation(DoubleBinaryOperator operator) {
            this.operator = operator;
        }

        private double compute(double a, double b) {
            return operator.applyAsDouble(a, b);
        }
    }

    // Constructs a validated finite quantity with a non-null unit.
    public Quantity(double value, U unit) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("Measurement must be finite");
        }
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        this.value = value;
        this.unit = unit;
    }

    // Returns the numeric value in the current unit.
    public double getValue() {
        return value;
    }

    // Returns the measurement unit.
    public U getUnit() {
        return unit;
    }

    // Converts the quantity value into the category base unit.
    private double convertToBaseUnit() {
        return unit.convertToBaseUnit(value);
    }

    // Validates operand nullability, category compatibility, and finite values.
    private void validateArithmeticOperands(
            Quantity<U> other, U targetUnit, boolean targetUnitRequired) {

        if (other == null) {
            throw new IllegalArgumentException("Other quantity cannot be null");
        }

        if (targetUnitRequired && targetUnit == null) {
            throw new IllegalArgumentException("Target unit cannot be null");
        }

        if (unit.getClass() != other.unit.getClass()
                || (targetUnitRequired
                && unit.getClass() != targetUnit.getClass())) {
            throw new IllegalArgumentException("Incompatible measurement categories");
        }

        if (!Double.isFinite(value) || !Double.isFinite(other.value)) {
            throw new IllegalArgumentException("Measurement must be finite");
        }
    }
    // Executes an arithmetic operation after converting both operands to the base unit.
    private double performBaseArithmetic(
            Quantity<U> other,
            ArithmeticOperation operation,
            U targetUnit,
            boolean targetUnitRequired) {

        validateArithmeticOperands(other, targetUnit, targetUnitRequired);

        unit.validateOperationSupport(operation.name());

        double firstBaseValue = convertToBaseUnit();
        double secondBaseValue = other.convertToBaseUnit();

        if (!Double.isFinite(firstBaseValue)
                || !Double.isFinite(secondBaseValue)) {
            throw new ArithmeticException("Base unit conversion result is out of range");
        }

        double result = operation.compute(firstBaseValue, secondBaseValue);

        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Arithmetic result is out of range");
        }

        return result;
    }

    // Converts a base-unit result back into the requested target unit.
    private Quantity<U> createResult(double baseValue, U targetUnit) {
        double result = targetUnit.convertFromBaseUnit(baseValue);

        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Converted result is out of range");
        }

        return new Quantity<>(result, targetUnit);
    }

    // Adds another quantity and returns the result in this quantity's unit.
    public Quantity<U> add(Quantity<U> other) {
        return add(other, this.unit);
    }


    // Adds another quantity and converts the sum to the specified target unit.
    public Quantity<U> add(Quantity<U> other, U targetUnit) {
        Objects.requireNonNull(other, "Other quantity cannot be null");

        double result = performBaseArithmetic(
                other, ArithmeticOperation.ADD, targetUnit, true);

        return createResult(result, targetUnit);
    }


    // Subtracts another quantity and returns the result in this quantity's unit.
    public Quantity<U> subtract(Quantity<U> other) {
        return subtract(other, this.unit);
    }

    // Subtracts another quantity and converts the difference to the specified target unit.
    public Quantity<U> subtract(Quantity<U> other, U targetUnit) {
        double result = performBaseArithmetic(
                other, ArithmeticOperation.SUBTRACT, targetUnit, true);
        return createResult(result, targetUnit);
    }

    // Divides this quantity by another quantity in base units and returns the ratio.
    public double divide(Quantity<U> other) {
        return performBaseArithmetic(
                other, ArithmeticOperation.DIVIDE, null, false);
    }

    // Converts this quantity to an equivalent quantity in the target unit.
    public Quantity<U> convertTo(U targetUnit) {
        Objects.requireNonNull(targetUnit, "Target unit cannot be null");

        if (unit.getClass() != targetUnit.getClass()) {
            throw new IllegalArgumentException("Incompatible measurement categories");
        }

        return createResult(convertToBaseUnit(), targetUnit);
    }
    // Compares two quantities by category and base-unit value.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Quantity<?> quantity = (Quantity<?>) obj;

        if (unit.getClass() != quantity.unit.getClass()) return false;

        return Double.compare(
                this.convertToBaseUnit(),
                quantity.unit.convertToBaseUnit(quantity.value)
        ) == 0;
    }
    //getting the hashcode
    @Override
    public int hashCode() {
        return Objects.hash(unit.getClass(), convertToBaseUnit());
    }

    // Returns a readable string representation of value and unit.
    @Override
    public String toString() {
        return "Quantity(" + value + ", " + unit.getUnitName() + ")";
    }
}
