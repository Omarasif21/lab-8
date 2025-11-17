/**
 * RoomSize for Lab 8
 * Holds room name, length, and width; provides area and simple toString()
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-11-16
 */
public class RoomSize {

    private String name;
    private double length;
    private double width;

    /** Full constructor. @param inName name @param inLen length @param inWidth width */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /** Copy constructor @param other another RoomSize */
    public RoomSize(RoomSize other) {
        this(other.name, other.length, other.width);
    }

    /** Returns area (length * width @return area */
    public double getArea() {
        return length * width;
    }

    /** String with name/length/width/area (area rounded to 2 decimals). */
    public String toString() {
        return String.format(
            "Room Name: %s%nLength: %.1f%nWidth: %.1f%nArea: %.2f",
            name, length, width, getArea()
        );
    }
}
