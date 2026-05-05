public class QuantityMeasurementApp {
    public static void main(String[] args) {
        System.out.println("--- UC11: Volume Category Integration ---");

        // 1. Volume Equality (Gallon to Litre)
        Quantity<VolumeUnit> oneGallon = new Quantity<>(1.0, VolumeUnit.GALLON);
        Quantity<VolumeUnit> litres = new Quantity<>(3.785, VolumeUnit.LITRE);
        System.out.println("1 Gallon equals ~3.785 Litres: " + oneGallon.equals(litres));

        // 2. Volume Addition (Litre + Millilitre)
        Quantity<VolumeUnit> oneLitre = new Quantity<>(1.0, VolumeUnit.LITRE);
        Quantity<VolumeUnit> ml500 = new Quantity<>(500.0, VolumeUnit.MILLILITRE);

        // Result in Litres: 1.5L
        System.out.println("1L + 500mL = " + oneLitre.add(ml500, VolumeUnit.LITRE));

        // 3. Cross-Category Safety (Automatic)
        Quantity<LengthUnit> oneFoot = new Quantity<>(1.0, LengthUnit.FEET);
        // This returns false because the units belong to different classes (VolumeUnit vs LengthUnit)
        System.out.println("Does 1 Gallon equal 1 Foot? " + oneGallon.equals(oneFoot));
    }
}