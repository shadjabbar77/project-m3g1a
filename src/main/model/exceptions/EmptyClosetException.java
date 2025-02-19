package model.exceptions;

// Represents a custom exception thrown when attempting to view lululemon jackets in a closet that contains no lululemon jackets
public class EmptyClosetException extends RuntimeException {
    public EmptyClosetException(String message) {
        super(message);
    }

}
