package studentresidencewifibandwidthmanagement;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.locks.*;

/**
 * Manages bandwidth allocation, recovery, and fair distribution.
 */
public class BandwidthManager {
    private final int totalBandwidth;  // Total available bandwidth
    private int availableBandwidth;    // Current free bandwidth
    private final Map<Integer, Integer> studentAllocations; // Tracks bandwidth per student
    private final ReentrantLock lock;  // Ensures mutual exclusion
    private final Condition bandwidthAvailable; // Allows waiting & notification
    private final Queue<BandwidthRequest> waitingQueue; // Prioritized waiting queue

    public BandwidthManager(int totalBandwidth) {
        this.totalBandwidth = totalBandwidth;
        this.availableBandwidth = totalBandwidth;
        this.studentAllocations = new HashMap<>();
        this.lock = new ReentrantLock(true); // fair lock
        this.bandwidthAvailable = lock.newCondition();
        this.waitingQueue = new PriorityBlockingQueue<>();
    }

    /**
     * Handles a student's request.
     * Waits if bandwidth isn't currently available or a higher-priority request is ahead.
     */
    public void requestBandwidth(BandwidthRequest request) {
        lock.lock();
        try {
            waitingQueue.add(request);

            while (!canAllocate(request)) {
                System.out.println("Student " + request.getStudentId() +
                        " waiting for " + request.getActivity() +
                        " (" + request.getRequestedBandwidth() + " Mbps)");
                bandwidthAvailable.await();
            }

            // Allocation successful
            waitingQueue.remove(request);
            availableBandwidth -= request.getRequestedBandwidth();
            studentAllocations.merge(request.getStudentId(), request.getRequestedBandwidth(), Integer::sum);

            System.out.println("Student " + request.getStudentId() +
                    " allocated " + request.getRequestedBandwidth() + " Mbps for " +
                    request.getActivity() + ". Remaining: " + availableBandwidth + " Mbps");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            lock.unlock();
        }
    }

    /**
     * Checks if this request can now be allocated bandwidth.
     */
    private boolean canAllocate(BandwidthRequest request) {
        // Only process if it's the highest-priority waiting request
        if (!waitingQueue.isEmpty() && waitingQueue.peek() != request) return false;
        return availableBandwidth >= request.getRequestedBandwidth();
    }

    /**
     * Releases all bandwidth used by a student when they disconnect.
     */
    public void releaseBandwidth(int studentId) {
        lock.lock();
        try {
            int released = studentAllocations.getOrDefault(studentId, 0);
            availableBandwidth += released;
            studentAllocations.remove(studentId);

            System.out.println("Student " + studentId + " released " + released +
                    " Mbps. Available now: " + availableBandwidth + " Mbps");

            // Notify all waiting students
            bandwidthAvailable.signalAll();
        } finally {
            lock.unlock();
        }
    }
}
