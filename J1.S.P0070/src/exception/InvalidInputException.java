package exception;

public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an InvalidInputException with the given error message.
     */
    public InvalidInputException(String errorMessage) {
        // Forward validation error description to Exception base class.
        super(errorMessage);
    }
}
