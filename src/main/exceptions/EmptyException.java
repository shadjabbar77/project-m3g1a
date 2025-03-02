package exceptions;

// Represents a custom exception thrown when attempting to view lululemon jackets
// in a closet that contains no lululemon jackets
public class EmptyException extends RuntimeException {
    public EmptyException(String message) {
        super(message);
    }

}