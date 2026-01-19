package studentresidencewifibandwidthmanagement;

import java.util.Random;

/**
 * Represents a student who runs multiple activities concurrently.
 */
public class Student extends Thread {
    private final int id;
    private final BandwidthManager manager;
    private final ActivityType[] activities;
    private final Random rand;

    public Student(int id, BandwidthManager manager, ActivityType[] activities) {
        this.id = id;
        this.manager = manager;
        this.activities = activities;
        this.rand = new Random();
    }

    @Override
    public void run() {
        int totalAllocated = 0;

        // Request bandwidth for each activity
        for (ActivityType activity : activities) {
            int bandwidth = rand.nextInt(5) + 1; // Request 1–5 Mbps
            BandwidthRequest request = new BandwidthRequest(id, activity, bandwidth);
            manager.requestBandwidth(request);
            totalAllocated += bandwidth;
        }

        try {
            Thread.sleep(rand.nextInt(5000) + 2000); // Simulate activity
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // Release bandwidth after activities finish
        manager.releaseBandwidth(id);
    }
}
