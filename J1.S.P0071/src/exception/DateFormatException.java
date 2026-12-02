package exception;

public class DateFormatException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a DateFormatException with detail message.
     */
    public DateFormatException(String errorMessage) {
        super(errorMessage);
    }
}
