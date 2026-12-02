package exception;

public class InvalidInputException extends Exception {

    /**
     * Constructs an InvalidInputException with detail message.
     */
    public InvalidInputException(String errorMessage) {
        super(errorMessage);
    }
}
