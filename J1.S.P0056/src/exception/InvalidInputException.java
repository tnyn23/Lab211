package exception;

public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an InvalidInputException with the specified detail message.
     */
    public InvalidInputException(String errorMessage) {
        // Delegate error message initialization to parent Exception class.
        super(errorMessage);
    }
}
