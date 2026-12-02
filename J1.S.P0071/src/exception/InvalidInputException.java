package exception;

public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an InvalidInputException with detail message.
     */
    public InvalidInputException(String errorMessage) {
        super(errorMessage);
    }
}
