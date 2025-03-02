package exceptions;

// Represents a custom exception thrown when a lululemon jacket is
// marked as unavailible to wear and indicates it needs to be washed
public class WashJacketException extends RuntimeException {
    public WashJacketException(String message) {
        super(message);
    }

}


