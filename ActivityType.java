package studentresidencewifibandwidthmanagement;

/**
 * Enum representing activity types with their priorities.
 * Lower numerical priority value = higher priority.
 */
public enum ActivityType {
    ACADEMIC(1),
    VIDEO_CALL(2),
    STREAMING(3),
    GAMING(4);

    private final int priority;

    ActivityType(int priority) {
        this.priority = priority;
    }

    public int getPriority() {
        return priority;
    }
}
