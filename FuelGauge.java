/**
 * FuelGauge for Lab 8 XC
 * Tracks gallons in tank, supports fill-to-max and decrement
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-11-16
 */
public class FuelGauge {
    public static final int MAX_FUEL = 15;
    private int fuelAmount;

    /** construct with starting gallons (clamped 0..MAX_FUEL) @param gallons start */
    public FuelGauge(int gallons) {
        if (gallons < 0) gallons = 0;
        if (gallons > MAX_FUEL) gallons = MAX_FUEL;
        fuelAmount = gallons;
    }

    /** coppy constructor @param other another FuelGauge */
    public FuelGauge(FuelGauge other) {
        this(other.fuelAmount);
    }

    public void fillToMax() {
        fuelAmount = MAX_FUEL;
    }

    public void burnOneGallon() {
        if (fuelAmount > 0) {
            fuelAmount--;
        }
    }

    public int getFuelAmount() {
        return fuelAmount;
    }
}
