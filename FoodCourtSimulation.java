package campusfoodcourtseatingsystem;

import java.util.Random;

/**
 * Main class to simulate the Campus Food Court Seating System.
 */
public class FoodCourtSimulation {
    public static void main(String[] args) {
        TableManager manager = new TableManager();
        Random rand = new Random();

        // Start 50 student groups with random sizes between 1–6
        for (int i = 1; i <= 50; i++) {
            int groupSize = rand.nextInt(6) + 1;
            StudentGroup group = new StudentGroup(i, groupSize, manager);
            group.start();
        }

        // Example: Invalid group size to demonstrate exception handling
        try {
            StudentGroup invalidGroup = new StudentGroup(999, -5, manager);
            invalidGroup.start();
        } catch (InvalidGroupSizeException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}
