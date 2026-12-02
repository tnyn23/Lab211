package exception;

public class OutOfRangeException extends Exception {

    /**
     * Constructs an OutOfRangeException with the given error message.
     */
    public OutOfRangeException(String errorMessage) {
        super(errorMessage);
    }
}
