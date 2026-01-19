package campusfoodcourtseatingsystem;

import java.util.ArrayList;
import java.util.List;

/**
 * Manages all tables in the food court, providing safe access and optimal seating.
 */
public class TableManager {
    private final List<Table> tables;

    public TableManager() {
        tables = new ArrayList<>();
        int id = 1;

        // Initialize fixed number of tables: 3×2-seater, 7×4-seater, 5×6-seater
        for (int i = 0; i < 3; i++) tables.add(new Table(id++, 2));
        for (int i = 0; i < 7; i++) tables.add(new Table(id++, 4));
        for (int i = 0; i < 5; i++) tables.add(new Table(id++, 6));

        if (tables.isEmpty()) {
            throw new IllegalStateException("No tables available in the system.");
        }
    }

    /**
     * Finds the smallest suitable available table for a group.
     * @param groupSize size of the student group
     * @return a table or null if none available
     */
    public synchronized Table findTableForGroup(int groupSize) {
        Table bestFit = null;

        for (Table t : tables) {
            if (t.isAvailable() && t.getCapacity() >= groupSize) {
                if (bestFit == null || t.getCapacity() < bestFit.getCapacity()) {
                    bestFit = t;
                }
            }
        }

        if (bestFit != null && bestFit.occupy()) {
            return bestFit;
        }
        return null;
    }

    /**
     * Releases a table, simulates cleaning, and marks it as available again.
     */
    public void cleanAndReleaseTable(Table t) {
        t.release();
        System.out.println("Table " + t.getId() + " is being cleaned.");
        try {
            Thread.sleep(1000); // simulate cleaning time
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        t.finishCleaning();
        System.out.println("Table " + t.getId() + " is now available.");
    }
}
