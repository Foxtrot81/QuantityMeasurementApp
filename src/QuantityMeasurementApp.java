package com.apps.quantitymeasurement;

public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("--- UC9: Weight Category Demo ---");

        // 1. Weight Equality (Metric to Imperial)
        QuantityWeight oneKg = new QuantityWeight(1.0, WeightUnit.KILOGRAM);
        QuantityWeight pounds = new QuantityWeight(2.20462, WeightUnit.POUND);
        System.out.println("1kg equals 2.204lb: " + oneKg.equals(pounds));

        // 2. Weight Addition
        QuantityWeight halfKg = new QuantityWeight(0.5, WeightUnit.KILOGRAM);
        QuantityWeight grams500 = new QuantityWeight(500, WeightUnit.GRAM);
        System.out.println("0.5kg + 500g: " + halfKg.add(grams500, WeightUnit.KILOGRAM));

        // 3. Category Incompatibility Check
        QuantityLength oneFoot = new QuantityLength(1.0, LengthUnit.FEET);
        System.out.println("Does 1kg equal 1ft? " + oneKg.equals(oneFoot));
    }
}