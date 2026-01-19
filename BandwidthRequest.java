package studentresidencewifibandwidthmanagement;

/**
 * Represents a student's request for bandwidth for a specific activity.
 * Implements Comparable so requests can be sorted by priority.
 */
public class BandwidthRequest implements Comparable<BandwidthRequest> {
    private final int studentId;
    private final ActivityType activity;
    private final int requestedBandwidth;

    public BandwidthRequest(int studentId, ActivityType activity, int requestedBandwidth) {
        this.studentId = studentId;
        this.activity = activity;
        this.requestedBandwidth = requestedBandwidth;
    }

    public int getStudentId() {
        return studentId;
    }

    public ActivityType getActivity() {
        return activity;
    }

    public int getRequestedBandwidth() {
        return requestedBandwidth;
    }

    @Override
    public int compareTo(BandwidthRequest other) {
        // Lower priority number gets higher precedence
        return Integer.compare(this.activity.getPriority(), other.activity.getPriority());
    }
}
