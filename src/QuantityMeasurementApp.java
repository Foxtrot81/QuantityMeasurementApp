package com.apps.quantitymeasurement;

import java.util.Objects;

/**
 * UC8: Refactored Design for Scalability.
 * This version separates Unit Responsibilities (Math) from Quantity Responsibilities (Logic).
 */
public class QuantityMeasurementApp {

    // --- STEP 1: Standalone-style Enum ---
    // Responsible for knowing conversion factors and performing raw math.
    public enum LengthUnit {
        FEET(1.0),
        INCHES(1.0 / 12.0),
        YARDS(3.0),
        CENTIMETERS(1.0 / 30.48); // 1 foot = 30.48 cm

        private final double factorToBase;

        LengthUnit(double factorToBase) {
            this.factorToBase = factorToBase;
        }

        /**
         * Converts a value from this unit to the base unit (Feet).
         */
        public double convertToBaseUnit(double value) {
            return value * this.factorToBase;
        }

        /**
         * Converts a value from the base unit (Feet) back to this unit.
         */
        public double convertFromBaseUnit(double baseValue) {
            return baseValue / this.factorToBase;
        }
    }

    // --- STEP 2: Simplified Quantity Class ---
    // Responsible for domain logic like equality and addition via Delegation.
    public static class QuantityLength {
        private final double value;
        private final LengthUnit unit;

        public QuantityLength(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be a finite number.");
            }
            this.value = value;
            this.unit = Objects.requireNonNull(unit, "Unit cannot be null.");
        }

        /**
         * Logic: Delegate math to the Unit enum.
         */
        public QuantityLength convertTo(LengthUnit targetUnit) {
            double baseValue = this.unit.convertToBaseUnit(this.value);
            double targetValue = targetUnit.convertFromBaseUnit(baseValue);
            return new QuantityLength(targetValue, targetUnit);
        }

        /**
         * Arithmetic: Normalize to base, sum, and convert to target unit.
         */
        public QuantityLength add(QuantityLength other, LengthUnit targetUnit) {
            double sumInBase = this.unit.convertToBaseUnit(this.value) +
                    other.unit.convertToBaseUnit(other.value);
            double finalValue = targetUnit.convertFromBaseUnit(sumInBase);
            return new QuantityLength(finalValue, targetUnit);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            QuantityLength that = (QuantityLength) o;

            // Compare based on the physical length (base unit value)
            return Math.abs(this.unit.convertToBaseUnit(this.value) -
                    that.unit.convertToBaseUnit(that.value)) < 0.01;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value, unit);
        }

        @Override
        public String toString() {
            return String.format("%.3f %s", value, unit);
        }
    }

    // --- MAIN DEMONSTRATION ---
    public static void main(String[] args) {
        System.out.println("--- UC8: Standalone Responsibility Refactor ---");

        // 1. Equality Check (Reflexive & Cross-unit)
        QuantityLength f1 = new QuantityLength(1.0, LengthUnit.FEET);
        QuantityLength i12 = new QuantityLength(12.0, LengthUnit.INCHES);
        System.out.println("1.0 Feet equals 12.0 Inches: " + f1.equals(i12));

        // 2. Explicit Conversion
        QuantityLength yard = new QuantityLength(1.0, LengthUnit.YARDS);
        System.out.println("1.0 Yard converted to Inches: " + yard.convertTo(LengthUnit.INCHES));

        // 3. Addition with Target Unit
        QuantityLength cm = new QuantityLength(30.48, LengthUnit.CENTIMETERS);
        QuantityLength result = f1.add(cm, LengthUnit.FEET); // 1ft + 30.48cm (which is 1ft)
        System.out.println("1.0 Feet + 30.48 Centimeters (in Feet): " + result);
    }
}