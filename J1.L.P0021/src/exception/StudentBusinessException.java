package exception;

public class StudentBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a StudentBusinessException with the given error message.
     */
    public StudentBusinessException(String errorMessage) {
        // Forward business rule violation message to Exception base class.
        super(errorMessage);
    }
}
