/**
 * Odometer for Lab 8 XC
 * Holds mileage and a FuelGauge; decrements 1 gallon every 24 miles
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-11-16
 */
public class Odometer {
    private FuelGauge gauge;
    private int mileage; 
    private int milesSince;

    public Odometer(FuelGauge g, int startMiles) {
        gauge = new FuelGauge(g);
        mileage = startMiles % 1_000_000;
        if (mileage < 0) mileage = 0;
        milesSince = 0;
    }

    public void runUntilEmpty() {
        while (gauge.getFuelAmount() > 0) {
            incrementMile();
            System.out.printf("Mileage:%8d, Fuel(Gal Left): %2d%n", mileage, gauge.getFuelAmount());
        }
        System.out.println("Out of gas!");
    }

    private void incrementMile() {
        mileage++;
        if (mileage >= 1_000_000) {
            mileage = 0;     // wrap to 0 per book
        }
        milesSince++;
        if (milesSince % 24 == 0) {
            gauge.burnOneGallon();
        }
    }
}
