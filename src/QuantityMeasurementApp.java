public class QuantityMeasurementApp {

    // Generic method handles Length, Weight, or any future category
    public static <U extends IMeasurable> void demonstrate(Quantity<U> q1, Quantity<U> q2, U target) {
        System.out.println("Adding: " + q1 + " + " + q2);
        System.out.println("Result: " + q1.add(q2, target));
    }

    public static void main(String[] args) {
        // Length Example
        Quantity<LengthUnit> f1 = new Quantity<>(1.0, LengthUnit.FEET);
        Quantity<LengthUnit> i12 = new Quantity<>(12.0, LengthUnit.INCHES);
        demonstrate(f1, i12, LengthUnit.FEET);

        // Weight Example
        Quantity<WeightUnit> kg1 = new Quantity<>(1.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> g1000 = new Quantity<>(1000.0, WeightUnit.GRAM);
        demonstrate(kg1, g1000, WeightUnit.KILOGRAM);
    }
}