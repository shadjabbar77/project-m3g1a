package exceptions;

// Represents a custom exception thrown when attempting to mark a lululemon jacket
// as unavailable to wear when jacket is already unavailable to wear
public class AlreadyUnavailableException extends RuntimeException {
    public AlreadyUnavailableException(String message) {
        super(message);
    }

}
