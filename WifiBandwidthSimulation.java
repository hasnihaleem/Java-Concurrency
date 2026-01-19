package studentresidencewifibandwidthmanagement;

import java.util.Random;

/**
 * Main simulation for WiFi Bandwidth Management.
 */
public class WifiBandwidthSimulation {
    public static void main(String[] args) {
        BandwidthManager manager = new BandwidthManager(50); // total 50 Mbps
        Random rand = new Random();

        ActivityType[] allActivities = ActivityType.values();

        // Start 10 students
        for (int i = 1; i <= 10; i++) {
            // Each student has 1–2 concurrent activities
            ActivityType[] activities = new ActivityType[rand.nextInt(2) + 1];
            for (int j = 0; j < activities.length; j++) {
                activities[j] = allActivities[rand.nextInt(allActivities.length)];
            }

            Student student = new Student(i, manager, activities);
            student.start();
        }
    }
}
