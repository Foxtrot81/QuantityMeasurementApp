package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Objects;

/**
 * UC3: Unified Quantity Measurement System
 * Refactors Feet and Inches into a single Length class using a LengthUnit Enum.
 */
public class QuantityMeasurementApp {

    // --- STEP 1: LengthUnit Enum with Conversion Factors ---
    public enum LengthUnit {
        FEET(12.0),    // Base unit conversion: 1 foot = 12 inches
        INCHES(1.0);   // Base unit: 1 inch

        public final double conversionFactor;

        LengthUnit(double conversionFactor) {
            this.conversionFactor = conversionFactor;
        }
    }

    // --- STEP 2: Unified Length Class ---
    public static class Length {
        private final double value;
        private final LengthUnit unit;

        public Length(double value, LengthUnit unit) {
            this.value = value;
            this.unit = unit;
        }

        @Override
        public boolean equals(Object obj) {
            // 1. Reference Check
            if (this == obj) return true;

            // 2. Null and Type Check
            if (obj == null || getClass() != obj.getClass()) return false;

            Length other = (Length) obj;

            // 3. Conversion Logic: Convert both to a base unit (Inches) for comparison
            double value1 = this.value * this.unit.conversionFactor;
            double value2 = other.value * other.unit.conversionFactor;

            return Double.compare(value1, value2) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value, unit);
        }
    }

    // --- DEMONSTRATION METHODS ---
    public static boolean demonstrateLengthEquality(Length l1, Length l2) {
        boolean result = l1.equals(l2);
        System.out.println("Comparing: " + result);
        return result;
    }

    public static void demonstrateFeetEquality() {
        Length f1 = new Length(1.0, LengthUnit.FEET);
        Length f2 = new Length(1.0, LengthUnit.FEET);
        System.out.print("1.0 ft and 1.0 ft -> ");
        demonstrateLengthEquality(f1, f2);
    }

    public static void demonstrateInchesEquality() {
        Length i1 = new Length(1.0, LengthUnit.INCHES);
        Length i2 = new Length(1.0, LengthUnit.INCHES);
        System.out.print("1.0 inch and 1.0 inch -> ");
        demonstrateLengthEquality(i1, i2);
    }

    public static void demonstrateFeetInchesComparison() {
        Length f1 = new Length(1.0, LengthUnit.FEET);
        Length i1 = new Length(12.0, LengthUnit.INCHES);
        System.out.print("1.0 ft and 12.0 inches -> ");
        demonstrateLengthEquality(f1, i1);
    }

    public static void main(String[] args) {
        System.out.println("UC3: Unified Quantity Measurement Demo");
        demonstrateFeetEquality();
        demonstrateInchesEquality();
        demonstrateFeetInchesComparison();
    }
}

/**
 * TEST SUITE FOR UC3
 */
class QuantityMeasurementAppTest {

    @Test
    void testFeetEquality() {
        QuantityMeasurementApp.Length f1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length f2 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertEquals(f1, f2);
    }

    @Test
    void testInchesEquality() {
        QuantityMeasurementApp.Length i1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        QuantityMeasurementApp.Length i2 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(i1, i2);
    }

    @Test
    void testFeetInchesComparison() {
        QuantityMeasurementApp.Length f1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length i1 = new QuantityMeasurementApp.Length(12.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(f1, i1, "1.0 Feet should be equal to 12.0 Inches");
    }

    @Test
    void testFeetInequality() {
        QuantityMeasurementApp.Length f1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length f2 = new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.FEET);
        assertNotEquals(f1, f2);
    }

    @Test
    void testInchesInequality() {
        QuantityMeasurementApp.Length i1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        QuantityMeasurementApp.Length i2 = new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertNotEquals(i1, i2);
    }

    @Test
    void testCrossUnitInequality() {
        QuantityMeasurementApp.Length f1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length i1 = new QuantityMeasurementApp.Length(1.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertNotEquals(f1, i1, "1.0 Feet should not be equal to 1.0 Inch");
    }

    @Test
    void testMultipleFeetComparison() {
        QuantityMeasurementApp.Length f1 = new QuantityMeasurementApp.Length(2.0, QuantityMeasurementApp.LengthUnit.FEET);
        QuantityMeasurementApp.Length i1 = new QuantityMeasurementApp.Length(24.0, QuantityMeasurementApp.LengthUnit.INCHES);
        assertEquals(f1, i1);
    }
}