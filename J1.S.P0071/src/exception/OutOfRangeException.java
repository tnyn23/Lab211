package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an OutOfRangeException with detail message.
     */
    public OutOfRangeException(String errorMessage) {
        super(errorMessage);
    }
}
