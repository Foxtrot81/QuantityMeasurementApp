package com.apps.quantitymeasurement;

import java.util.Objects;
import java.util.function.BinaryOperator;

/**
 * UC13: Optimized Quantity Engine
 * Centralizes validation, normalization, and math to eliminate code duplication.
 */
public class Quantity<U extends IMeasurable> {
    private final double value;
    private final U unit;

    public Quantity(double value, U unit) {
        validateValue(value);
        this.value = value;
        this.unit = Objects.requireNonNull(unit, "Unit cannot be null");
    }

    // --- Public API: Addition ---
    public Quantity<U> add(Quantity<U> other) { return add(other, this.unit); }
    public Quantity<U> add(Quantity<U> other, U target) {
        return new Quantity<>(calculate(other, Double::sum) / target.getConversionFactor(), target);
    }

    // --- Public API: Subtraction ---
    public Quantity<U> subtract(Quantity<U> other) { return subtract(other, this.unit); }
    public Quantity<U> subtract(Quantity<U> other, U target) {
        return new Quantity<>(calculate(other, (a, b) -> a - b) / target.getConversionFactor(), target);
    }

    // --- Public API: Division (Dimensionless Ratio) ---
    public double divide(Quantity<U> other) {
        double divisorBase = other.unit.convertToBaseUnit(other.value);
        if (divisorBase == 0) throw new ArithmeticException("Division by zero quantity");
        return calculate(other, (a, b) -> a / b);
    }

    // --- Centralized Helper: The "Engine" ---
    // Encapsulates all validation and base-unit normalization logic
    private double calculate(Quantity<U> other, BinaryOperator<Double> operation) {
        Objects.requireNonNull(other, "Operand cannot be null");
        if (this.unit.getClass() != other.unit.getClass()) {
            throw new IllegalArgumentException("Incompatible measurement categories");
        }
        validateValue(other.value);

        double base1 = this.unit.convertToBaseUnit(this.value);
        double base2 = other.unit.convertToBaseUnit(other.value);

        return operation.apply(base1, base2);
    }

    private void validateValue(double val) {
        if (!Double.isFinite(val)) throw new IllegalArgumentException("Value must be finite");
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Quantity<?> that = (Quantity<?>) o;
        if (this.unit.getClass() != that.unit.getClass()) return false;

        return Math.abs(this.unit.convertToBaseUnit(this.value) -
                ((IMeasurable)that.unit).convertToBaseUnit(that.value)) < 0.01;
    }

    @Override
    public String toString() {
        return String.format("%.2f %s", value, unit.getUnitName());
    }

    // --- Main Orchestration Demo ---
    public static void main(String[] args) {
        Quantity<LengthUnit> length1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> length2 = new Quantity<>(6.0, LengthUnit.INCHES);

        System.out.println("Add: " + length1.add(length2, LengthUnit.INCHES));       // 18.00 INCHES
        System.out.println("Subtract: " + length1.subtract(length2, LengthUnit.FEET)); // 0.50 FEET
        System.out.println("Divide Ratio: " + length1.divide(length2));                // 2.0
    }
}