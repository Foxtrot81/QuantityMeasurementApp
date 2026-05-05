package com.apps.quantitymeasurement;

import java.util.Objects;

/**
 * UC5: Unit-to-Unit Conversion API
 * Provides explicit conversion operations and demonstrates Method Overloading.
 */
public class QuantityMeasurementApp {

    // --- STEP 1: LengthUnit Enum (Same as UC4) ---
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

    // --- STEP 2: Enhanced Length Class ---
    public static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Value must be a finite number");
            }
            this.value = value;
            this.unit = Objects.requireNonNull(unit, "Unit cannot be null");
        }

        /**
         * Instance method to convert this length to a new unit.
         * Returns a new Length object (Immutability).
         */
        public Length convertTo(LengthUnit targetUnit) {
            double convertedValue = QuantityMeasurementApp.convert(this.value, this.unit, targetUnit);
            return new Length(convertedValue, targetUnit);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Length that = (Length) o;
            // Equality check with epsilon for floating point precision
            return Math.abs((this.value * this.unit.conversionFactor) -
                    (that.value * that.unit.conversionFactor)) < 0.001;
        }

        @Override
        public String toString() {
            return String.format("%.2f %s", value, unit);
        }
    }

    // --- STEP 3: Static Conversion API ---
    /**
     * Centralized conversion logic: (Value * SourceFactor) / TargetFactor
     */
    public static double convert(double value, LengthUnit source, LengthUnit target) {
        if (!Double.isFinite(value)) throw new IllegalArgumentException("Invalid value");
        Objects.requireNonNull(source);
        Objects.requireNonNull(target);

        return (value * source.getConversionFactor()) / target.getConversionFactor();
    }

    // --- STEP 4: Method Overloading for Demonstration ---

    // Overload 1: Raw values
    public static void demonstrateLengthConversion(double value, LengthUnit from, LengthUnit to) {
        double result = convert(value, from, to);
        System.out.printf("Convert: %.2f %s -> %.4f %s%n", value, from, result, to);
    }

    // Overload 2: Using Length object
    public static void demonstrateLengthConversion(Length length, LengthUnit to) {
        Length converted = length.convertTo(to);
        System.out.println("Object Convert: " + length + " -> " + converted);
    }

    public static void main(String[] args) {
        System.out.println("--- UC5: Unit Conversion API Demo ---");

        // Testing Overload 1
        demonstrateLengthConversion(1.0, LengthUnit.FEET, LengthUnit.INCHES);
        demonstrateLengthConversion(3.0, LengthUnit.YARDS, LengthUnit.FEET);

        // Testing Overload 2
        Length myYard = new Length(1.0, LengthUnit.YARDS);
        demonstrateLengthConversion(myYard, LengthUnit.INCHES);
    }
}