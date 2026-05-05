public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("--- UC12: Subtraction and Division Demo ---");

        // 1. Subtraction Example (Mixed Units)
        Quantity<LengthUnit> tenFeet = new Quantity<>(10.0, LengthUnit.FEET);
        Quantity<LengthUnit> sixInches = new Quantity<>(6.0, LengthUnit.INCHES);

        // 10ft - 0.5ft = 9.5ft
        Quantity<LengthUnit> result = tenFeet.subtract(sixInches, LengthUnit.FEET);
        System.out.println("Subtraction (10ft - 6in) in Feet: " + result);

        // 2. Division Example (Ratio)
        Quantity<WeightUnit> tenKg = new Quantity<>(10.0, WeightUnit.KILOGRAM);
        Quantity<WeightUnit> fiveKg = new Quantity<>(5.0, WeightUnit.KILOGRAM);

        double ratio = tenKg.divide(fiveKg);
        System.out.println("Division (10kg / 5kg) ratio: " + ratio); // Output: 2.0

        // 3. Volume Subtraction
        Quantity<VolumeUnit> gallon1 = new Quantity<>(1.0, VolumeUnit.GALLON);
        Quantity<VolumeUnit> litre2 = new Quantity<>(2.0, VolumeUnit.LITRE);

        // 3.785L - 2.0L = 1.785L
        System.out.println("1 Gallon - 2 Litres: " + gallon1.subtract(litre2, VolumeUnit.LITRE));
    }
}