package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Objects;

/**
 * UC2: Feet and Inches measurement equality
 * This class handles separate logic for Feet and Inches and demonstrates equality checks.
 */
public class QuantityMeasurementApp {

    // --- FEET INNER CLASS ---
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Feet feet = (Feet) obj;
            return Double.compare(feet.value, value) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }
    }

    // --- INCHES INNER CLASS ---
    public static class Inches {
        private final double value;

        public Inches(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            Inches inches = (Inches) obj;
            return Double.compare(inches.value, value) == 0;
        }

        @Override
        public int hashCode() {
            return Objects.hash(value);
        }
    }

    // --- DEMONSTRATION METHODS ---
    public static void demonstrateFeetEquality() {
        Feet f1 = new Feet(1.0);
        Feet f2 = new Feet(1.0);
        System.out.println("Input: 1.0 ft and 1.0 ft");
        System.out.println("Output: Equal (" + f1.equals(f2) + ")");
    }

    public static void demonstrateInchesEquality() {
        Inches i1 = new Inches(1.0);
        Inches i2 = new Inches(1.0);
        System.out.println("Input: 1.0 inch and 1.0 inch");
        System.out.println("Output: Equal (" + i1.equals(i2) + ")");
    }

    public static void main(String[] args) {
        demonstrateFeetEquality();
        demonstrateInchesEquality();
    }
}

/**
 * TEST SUITE (Included in the same file for consolidated view)
 */
class QuantityMeasurementAppTest {

    // --- Feet Tests ---
    @Test
    void testFeetEquality_SameValue() {
        assertEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Feet(1.0));
    }

    @Test
    void testFeetEquality_DifferentValue() {
        assertNotEquals(new QuantityMeasurementApp.Feet(1.0), new QuantityMeasurementApp.Feet(2.0));
    }

    @Test
    void testFeetEquality_NullComparison() {
        assertNotEquals(new QuantityMeasurementApp.Feet(1.0), null);
    }

    @Test
    void testFeetEquality_SameReference() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(f1, f1);
    }

    // --- Inches Tests ---
    @Test
    void testInchesEquality_SameValue() {
        assertEquals(new QuantityMeasurementApp.Inches(1.0), new QuantityMeasurementApp.Inches(1.0));
    }

    @Test
    void testInchesEquality_DifferentValue() {
        assertNotEquals(new QuantityMeasurementApp.Inches(1.0), new QuantityMeasurementApp.Inches(2.0));
    }

    @Test
    void testInchesEquality_NullComparison() {
        assertNotEquals(new QuantityMeasurementApp.Inches(1.0), null);
    }

    @Test
    void testInchesEquality_DifferentClass() {
        // This confirms that an Inch is never equal to a Foot
        assertNotEquals(new QuantityMeasurementApp.Inches(1.0), new QuantityMeasurementApp.Feet(1.0));
    }

    @Test
    void testInchesEquality_SameReference() {
        QuantityMeasurementApp.Inches i1 = new QuantityMeasurementApp.Inches(1.0);
        assertEquals(i1, i1);
    }
}