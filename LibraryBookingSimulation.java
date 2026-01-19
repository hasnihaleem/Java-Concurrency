package librarystudyroombookingsystem;

import java.util.Random;

/**
 * Main class to simulate the Library Study Room Booking System.
 */
public class LibraryBookingSimulation {
    public static void main(String[] args) {
        RoomManager manager = new RoomManager();
        Random rand = new Random();

        // Start multiple students trying to book rooms
        for (int i = 1; i <= 20; i++) {
            int slot = rand.nextInt(5) + 1; // slots 1–5
            StudentBooker student = new StudentBooker(i, slot, manager);
            student.start();
        }
    }
}
