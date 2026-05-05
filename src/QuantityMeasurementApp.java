package com.apps.quantitymeasurement;

import java.util.Objects;

/**
 * UC6: Addition of Two Length Units
 * Implements cross-unit arithmetic while maintaining immutability.
 */
public class QuantityMeasurementApp {

    public enum LengthUnit {
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),
        CENTIMETERS(0.393701);

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return this.conversionFactor;
        }
    }

    public static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be finite");
            }
            this.value = value;
            this.unit = Objects.requireNonNull(unit, "Unit cannot be null");
        }

        /**
         * Instance method: Adds another Length to the current one.
         * The result is expressed in the unit of the first operand (this).
         */
        public Length add(Length other) {
            Objects.requireNonNull(other, "Operand cannot be null");
            double sumInBaseUnit = (this.value * this.unit.getConversionFactor()) +
                    (other.value * other.unit.getConversionFactor());

            double finalValue = sumInBaseUnit / this.unit.getConversionFactor();
            return new Length(finalValue, this.unit);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Length length = (Length) o;
            return Math.abs((this.value * this.unit.conversionFactor) -
                    (length.value * length.unit.conversionFactor)) < 0.01;
        }

        @Override
        public String toString() {
            return String.format("%.2f %s", value, unit);
        }
    }

    // --- STATIC API METHODS ---

    public static Length add(Length l1, Length l2) {
        return l1.add(l2);
    }

    public static void demonstrateAddition(double v1, LengthUnit u1, double v2, LengthUnit u2) {
        Length l1 = new Length(v1, u1);
        Length l2 = new Length(v2, u2);
        Length result = l1.add(l2);
        System.out.println("Input: " + l1 + " + " + l2 + " | Output: " + result);
    }

    public static void main(String[] args) {
        System.out.println("--- UC6: Length Addition Demo ---");
        demonstrateAddition(1.0, LengthUnit.FEET, 12.0, LengthUnit.INCHES); // Result: 2.0 Feet
        demonstrateAddition(12.0, LengthUnit.INCHES, 1.0, LengthUnit.FEET); // Result: 24.0 Inches
        demonstrateAddition(1.0, LengthUnit.YARDS, 3.0, LengthUnit.FEET);   // Result: 2.0 Yards
    }
}