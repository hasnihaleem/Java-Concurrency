package campusfoodcourtseatingsystem;

/**
 * Represents a student group thread that attempts to find, occupy, and release a table.
 */
public class StudentGroup extends Thread {
    private final int groupId;
    private final int groupSize;
    private final TableManager manager;

    /**
     * Constructs a student group.
     * @param id group ID
     * @param size group size (must be > 0)
     * @param manager TableManager instance
     */
    public StudentGroup(int id, int size, TableManager manager) {
        if (size <= 0) {
            throw new InvalidGroupSizeException("Invalid group size: " + size);
        }
        this.groupId = id;
        this.groupSize = size;
        this.manager = manager;
    }

    @Override
    public void run() {
        Table table = null;

        // Attempt to find a table, wait and retry if none available
        while (table == null) {
            table = manager.findTableForGroup(groupSize);
            if (table == null) {
                System.out.println("Group " + groupId + " (" + groupSize + ") is waiting for a table.");
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        System.out.println("Group " + groupId + " (" + groupSize + ") seated at Table " + table.getId());

        // Simulate eating time
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Release and clean table
        manager.cleanAndReleaseTable(table);
    }
}
