package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Objects;

/**
 * UC4: Extended Unit Support (Yards and Centimeters)
 * Scaling the generic design to support multiple length units seamlessly.
 */
public class QuantityMeasurementApp {

    // --- STEP 1: Updated LengthUnit Enum ---
    public enum LengthUnit {
        // Base unit for conversion calculation is INCHES
        FEET(12.0),
        INCHES(1.0),
        YARDS(36.0),         // 1 Yard = 3 Feet = 36 Inches
        CENTIMETERS(0.393701); // 1 Centimeter = 0.393701 Inches

        private final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }

        public double getConversionFactor() {
            return this.conversionFactor;
        }
    }

    // --- STEP 2: Generic Length Class (Unchanged from UC3) ---
    public static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        private double convertToBaseUnit() {
            return this.value * this.unit.getConversionFactor();
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) return true;
            if (o == null || getClass() != o.getClass()) return false;
            Length thatLength = (Length) o;

            // Compare values after converting to the base unit (Inches)
            // Rounding to 2 decimal places can help with minor floating point precision issues
            return Math.abs(this.convertToBaseUnit() - thatLength.convertToBaseUnit()) < 0.001;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value, unit);
        }
    }

    // --- DEMONSTRATION METHODS ---
    public static boolean demonstrateLengthComparison(double val1, LengthUnit unit1, double val2, LengthUnit unit2) {
        Length l1 = new Length(val1, unit1);
        Length l2 = new Length(val2, unit2);
        boolean isEqual = l1.equals(l2);
        System.out.println(val1 + " " + unit1 + " == " + val2 + " " + unit2 + " is " + isEqual);
        return isEqual;
    }

    public static void main(String[] args) {
        System.out.println("--- UC4: Extended Unit Support Demo ---");
        demonstrateLengthComparison(1.0, LengthUnit.YARDS, 3.0, LengthUnit.FEET);
        demonstrateLengthComparison(1.0, LengthUnit.YARDS, 36.0, LengthUnit.INCHES);
        demonstrateLengthComparison(1.0, LengthUnit.CENTIMETERS, 0.393701, LengthUnit.INCHES);
        demonstrateLengthComparison(3.0, LengthUnit.FEET, 1.0, LengthUnit.YARDS);
    }
}

/**
 * COMPREHENSIVE TEST SUITE FOR UC4
 */
class QuantityMeasurementAppTest {

    // --- Yard Equality Tests ---
    @Test
    void yardEquals36Inches() {
        QuantityMeasurementApp.Length yard = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(36.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(yard, inches);
    }

    @Test
    void threeFeetEqualsOneYard() {
        QuantityMeasurementApp.Length feet = new QuantityMeasurementApp.Length(3.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length yard = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS);
        assertEquals(feet, yard);
    }

    // --- Centimeter Equality Tests ---
    @Test
    void centimeterEqualsInches() {
        QuantityMeasurementApp.Length cm = new QuantityMeasurementApp.Length(100.0, QuantityMeasurementApp.LengthUnit.CENTIMETERS);
        QuantityMeasurementApp.Length inches = new QuantityMeasurementApp.Length(39.3701, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(cm, inches);
    }

    @Test
    void thirtyPoint48CmEqualsOneFoot() {
        // 1 foot = 12 inches. 12 / 0.393701 = 30.4799... (Approx 30.48)
        QuantityMeasurementApp.Length cm = new QuantityMeasurementApp.Length(30.48, QuantityMeasurementApp.LengthUnit.CENTIMETERS);
        QuantityMeasurementApp.Length foot = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        // Using a small delta in the equals method allows this to pass
        assertEquals(foot, cm);
    }

    // --- Reference and Null Tests ---
    @Test
    void referenceEqualitySameObject() {
        QuantityMeasurementApp.Length yard = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS);
        assertEquals(yard, yard);
    }

    @Test
    void equalsReturnsFalseForNull() {
        QuantityMeasurementApp.Length yard = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS);
        assertNotEquals(null, yard);
    }

    // --- Transitive Property Test ---
    @Test
    void reflexiveSymmetricAndTransitiveProperty() {
        QuantityMeasurementApp.Length a = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS);
        QuantityMeasurementApp.Length b = new QuantityMeasurementApp.Length(3.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length c = new QuantityMeasurementApp.Length(36.0, QuantityMeasurementApp.LengthUnit.INCHES);

        // Symmetric: If A=B then B=A
        assertEquals(a, b);
        assertEquals(b, a);

        // Transitive: If A=B and B=C then A=C
        assertEquals(a, b);
        assertEquals(b, c);
        assertEquals(a, c);
    }

    @Test
    void differentValuesSameUnitNotEqual() {
        QuantityMeasurementApp.Length yard1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.YARDS);
        QuantityMeasurementApp.Length yard2 = new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.YARDS);
        assertNotEquals(yard1, yard2);
    }
}