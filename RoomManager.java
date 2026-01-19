package librarystudyroombookingsystem;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Manages all study rooms, handles bookings, cancellations, and freeing up rooms.
 */
public class RoomManager {
    private final List<StudyRoom> rooms;
    private final ReentrantLock lock;

    public RoomManager() {
        rooms = new ArrayList<>();
        for (int i = 1; i <= 8; i++) {
            rooms.add(new StudyRoom(i));
        }
        lock = new ReentrantLock();
    }

    /**
     * Attempts to book a room for the preferred time slot.
     * @param preferredSlot desired time slot
     * @return booked StudyRoom or null if none available
     */
    public StudyRoom bookRoom(int preferredSlot) {
        lock.lock();
        try {
            for (StudyRoom room : rooms) {
                if (room.isAvailable(preferredSlot) && room.bookSlot(preferredSlot)) {
                    return room;
                }
            }
        } finally {
            lock.unlock();
        }
        return null;
    }

    /**
     * Releases a booked room's time slot.
     * @param room StudyRoom to release
     * @param slot time slot to release
     */
    public void releaseRoom(StudyRoom room, int slot) {
        lock.lock();
        try {
            room.releaseSlot(slot);
            System.out.println("Room " + room.getRoomId() + " released for slot " + slot);
        } finally {
            lock.unlock();
        }
    }
}
