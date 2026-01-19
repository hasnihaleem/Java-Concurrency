package librarystudyroombookingsystem;

/**
 * Represents a student attempting to book and use a study room.
 */
public class StudentBooker extends Thread {
    private final int studentId;
    private final int desiredSlot;
    private final RoomManager manager;

    public StudentBooker(int id, int slot, RoomManager manager) {
        this.studentId = id;
        this.desiredSlot = slot;
        this.manager = manager;
    }

    @Override
    public void run() {
        StudyRoom room = null;

        // Keep trying to book a room for the desired slot
        while (room == null) {
            room = manager.bookRoom(desiredSlot);
            if (room == null) {
                System.out.println("Student " + studentId + " waiting for slot " + desiredSlot);
                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }

        System.out.println("Student " + studentId + " booked Room " + room.getRoomId() + " at slot " + desiredSlot);

        // Simulate study session
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Release the room
        manager.releaseRoom(room, desiredSlot);
    }
}
