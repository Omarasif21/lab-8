import java.util.Scanner;

/**
 * CarpetCostDemo for Lab 8
 * Prompts user, builds objects, prints results for two rooms
 *
 * @author Omar Asif
 * @version 1.0
 * @since 2025-11-16
 */
public class CarpetCostDemo {
    public static void main(String[] args) {
        Scanner kb = new Scanner(System.in);

        // ---- First room ----
        System.out.print("\nEnter Room Name: ");
        String name = kb.nextLine();

        System.out.print("\nEnter room length: ");
        double len = kb.nextDouble();

        System.out.print("\nEnter room width: ");
        double wid = kb.nextDouble();

        System.out.print("\nEnter cost per square foot: ");
        double cost = kb.nextDouble();

        RoomSize temp = new RoomSize(name, len, wid);
        CarpetCost firstRoom = new CarpetCost(temp, cost);

        System.out.println();
        System.out.println(firstRoom.toString());
        System.out.println();

        // Clear the newline (lab step 3)
        String clear = kb.nextLine();

        // ---- Second room ----
        System.out.print("\nEnter Room Name: ");
        String name2 = kb.nextLine();

        System.out.print("\nEnter room length: ");
        double len2 = kb.nextDouble();

        System.out.print("\nEnter room width: ");
        double wid2 = kb.nextDouble();

        System.out.print("\nEnter cost per square foot: ");
        double cost2 = kb.nextDouble();

        CarpetCost secondRoom = new CarpetCost(new RoomSize(name2, len2, wid2), cost2);

        System.out.println();
        System.out.println(secondRoom.toString());
        System.out.println();

        kb.close();
    }
}
