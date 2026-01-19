package campusfoodcourtseatingsystem;

/**
 * Represents a table in the food court.
 * Tracks its ID, capacity, and current state (occupied/cleaning/available).
 */
public class Table {
    private final int id;
    private final int capacity;
    private boolean isOccupied;
    private boolean isBeingCleaned;

    public Table(int id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.isOccupied = false;
        this.isBeingCleaned = false;
    }

    public int getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    /**
     * Attempt to occupy this table.
     * @return true if successful, false if already occupied or being cleaned.
     */
    public synchronized boolean occupy() {
        if (!isOccupied && !isBeingCleaned) {
            isOccupied = true;
            return true;
        }
        return false;
    }

    /**
     * Marks the table for cleaning.
     */
    public synchronized void release() {
        isOccupied = false;
        isBeingCleaned = true;
    }

    /**
     * Marks cleaning as complete, making table available.
     */
    public synchronized void finishCleaning() {
        isBeingCleaned = false;
    }

    /**
     * Checks if table is available to seat a new group.
     */
    public synchronized boolean isAvailable() {
        return !isOccupied && !isBeingCleaned;
    }
}
