/**
 * OdometerDemo for Lab 8 XC
 * Runs the two use cases from the handout
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-11-16
 */
public class OdometerDemo {
    public static void main(String[] args) {

        // ---- Car1 ----
        FuelGauge car1 = new FuelGauge(6);
        System.out.println("Car1 gas level: " + car1.getFuelAmount());
        System.out.println("Car1 is filling up");
        car1.fillToMax();
        System.out.println("Car1 gas level: " + car1.getFuelAmount());
        System.out.println("Car1 is off");
        System.out.println("------------------");

        Odometer odo1 = new Odometer(car1, 1000);
        odo1.runUntilEmpty();

        // ---- Car2 ----
        FuelGauge car2 = new FuelGauge(8);
        System.out.println("Car2 gas level: " + car2.getFuelAmount());
        System.out.println("Car2 is filling up");
        car2.fillToMax();
        System.out.println("Car2 gas level: " + car2.getFuelAmount());
        System.out.println("Car2 is off");
        System.out.println("------------------");

        Odometer odo2 = new Odometer(car2, 999_850);
        odo2.runUntilEmpty();
    }
}
