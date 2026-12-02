package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an OutOfRangeException with the given error message.
     */
    public OutOfRangeException(String errorMessage) {
        // Forward range error message to Exception base class.
        super(errorMessage);
    }
}
