/**
 * CarpetCost for Lab 8
 * Aggregates a RoomSize and cost per square foot computes the total cost
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-11-16
 */
public class CarpetCost {

    private RoomSize size;       
    private double costPerSqFt;  

    /** Constructor with aggregation @param area room info @param cost price per sq ft */
    public CarpetCost(RoomSize area, double cost) {
        size = new RoomSize(area); 
    }

    /** Total carpet cost = area * cost per sq ft. @return total cost */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /** Uses size.toString() then shows cost and total. */
    public String toString() {
        return String.format(
            "%s%n%nThe cost per sq ft is: $%.2f%n%nThe total cost is: $%,.2f",
            size.toString(), costPerSqFt, getCost()
        );
    }
}
