package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an OutOfRangeException with the specified detail message.
     */
    public OutOfRangeException(String errorMessage) {
        // Delegate error message initialization to parent Exception class.
        super(errorMessage);
    }
}
