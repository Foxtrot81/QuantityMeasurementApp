package com.apps.quantitymeasurement;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * UC1: Feet measurement equality
 * This class handles the logic and the verification for comparing feet measurements.
 */
public class QuantityMeasurementApp {

    // --- INNER CLASS REPRESENTATION ---
    public static class Feet {
        private final double value;

        public Feet(double value) {
            this.value = value;
        }

        @Override
        public boolean equals(Object obj) {
            // 1. Reference Check
            if (this == obj) return true;

            // 2. Null & Type Check
            if (obj == null || getClass() != obj.getClass()) return false;

            // 3. Value Comparison (using Double.compare for precision)
            Feet feet = (Feet) obj;
            return Double.compare(feet.value, this.value) == 0;
        }
    }

    // --- MAIN METHOD (For Demonstration) ---
    public static void main(String[] args) {
        Feet firstFeet = new Feet(1.0);
        Feet secondFeet = new Feet(1.0);

        System.out.println("Comparing 1.0 ft and 1.0 ft...");
        System.out.println("Result: " + (firstFeet.equals(secondFeet) ? "Equal" : "Not Equal"));
    }
}

/**
 * TEST CLASS (Placed here for consolidated view)
 * Note: In a real project, this would be in QuantityMeasurementAppTest.java
 */
class QuantityMeasurementAppTest {

    @Test
    void testFeetEquality_SameValue() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(f1, f2, "Two feet objects with same value should be equal");
    }

    @Test
    void testFeetEquality_DifferentValue() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        QuantityMeasurementApp.Feet f2 = new QuantityMeasurementApp.Feet(2.0);
        assertNotEquals(f1, f2, "Two feet objects with different values should not be equal");
    }

    @Test
    void testFeetEquality_NullComparison() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        assertNotEquals(null, f1, "A feet object should not be equal to null");
    }

    @Test
    void testFeetEquality_DifferentClass() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        Object otherType = new Object();
        assertNotEquals(f1, otherType, "A feet object should not be equal to a different type");
    }

    @Test
    void testFeetEquality_SameReference() {
        QuantityMeasurementApp.Feet f1 = new QuantityMeasurementApp.Feet(1.0);
        assertEquals(f1, f1, "A feet object should be equal to itself (Reflexive)");
    }
    //UC1
    System.out.println("h");
}