package librarystudyroombookingsystem;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a single study room with a schedule of booked time slots.
 */
public class StudyRoom {
    private final int roomId;
    private final Set<Integer> bookedSlots;

    public StudyRoom(int id) {
        this.roomId = id;
        this.bookedSlots = new HashSet<>();
    }

    public int getRoomId() {
        return roomId;
    }

    /**
     * Attempts to book a specific time slot.
     * @param slot desired time slot
     * @return true if booking succeeds, false if already booked
     */
    public synchronized boolean bookSlot(int slot) {
        if (!bookedSlots.contains(slot)) {
            bookedSlots.add(slot);
            return true;
        }
        return false;
    }

    /**
     * Releases a previously booked slot.
     * @param slot time slot to release
     */
    public synchronized void releaseSlot(int slot) {
        bookedSlots.remove(slot);
    }

    /**
     * Checks if the slot is available.
     * @param slot desired time slot
     * @return true if available, false otherwise
     */
    public synchronized boolean isAvailable(int slot) {
        return !bookedSlots.contains(slot);
    }
}
