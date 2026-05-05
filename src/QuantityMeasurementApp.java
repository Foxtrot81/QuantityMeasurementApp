package com.apps.quantitymeasurement;

import java.util.Objects;

/**
 * UC7: Addition with Target Unit Specification
 * Demonstrates Method Overloading and Private Utility methods for clean API design.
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
            if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid value");
            this.value = value;
            this.unit = Objects.requireNonNull(unit, "Unit cannot be null");
        }

        // --- UC6: Implicit addition (defaults to this.unit) ---
        public Length add(Length other) {
            return add(this, other, this.unit);
        }

        // --- UC7: Explicit addition (overloaded) ---
        public static Length add(Length l1, Length l2, LengthUnit targetUnit) {
            Objects.requireNonNull(l1, "First operand is null");
            Objects.requireNonNull(l2, "Second operand is null");
            Objects.requireNonNull(targetUnit, "Target unit is null");

            return performAddition(l1, l2, targetUnit);
        }

        /**
         * Private helper to centralize math and conversion.
         * Ensures consistency and follows DRY.
         */
        private static Length performAddition(Length l1, Length l2, LengthUnit target) {
            double sumInBaseUnit = (l1.value * l1.unit.getConversionFactor()) +
                    (l2.value * l2.unit.getConversionFactor());

            double resultValue = sumInBaseUnit / target.getConversionFactor();
            return new Length(resultValue, target);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Length length = (Length) o;
            // Use epsilon of 0.01 for floating point comparison
            return Math.abs((this.value * this.unit.conversionFactor) -
                    (length.value * length.unit.conversionFactor)) < 0.01;
        }

        @Override
        public String toString() {
            return String.format("%.3f %s", value, unit);
        }
    }

    public static void main(String[] args) {
        System.out.println("--- UC7: Explicit Target Unit Addition Demo ---");

        Length f1 = new Length(1.0, LengthUnit.FEET);
        Length i12 = new Length(12.0, LengthUnit.INCHES);

        // Result in Yards
        Length resultYards = Length.add(f1, i12, LengthUnit.YARDS);
        System.out.println("1ft + 12in (Target Yards) -> " + resultYards); // ~0.667 Yards

        // Result in Inches
        Length resultInches = Length.add(f1, i12, LengthUnit.INCHES);
        System.out.println("1ft + 12in (Target Inches) -> " + resultInches); // 24.000 Inches
    }
}