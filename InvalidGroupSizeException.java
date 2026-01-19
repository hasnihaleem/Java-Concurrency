package campusfoodcourtseatingsystem;

/**
 * Custom exception thrown when a student group has an invalid size.
 */
public class InvalidGroupSizeException extends RuntimeException {
    public InvalidGroupSizeException(String message) {
        super(message);
    }
}
