package exception;

public class DateFormatException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a DateFormatException with the specified detail message.
     */
    public DateFormatException(String errorMessage) {
        // Delegate error message initialization to parent Exception class.
        super(errorMessage);
    }
}
