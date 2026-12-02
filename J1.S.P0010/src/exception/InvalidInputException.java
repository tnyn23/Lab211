package exception;

public class InvalidInputException extends Exception {

    /**
     * Constructs an InvalidInputException with the given error message.
     */
    public InvalidInputException(String errorMessage) {
        super(errorMessage);
    }
}
