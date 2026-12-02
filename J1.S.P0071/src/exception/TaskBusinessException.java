package exception;

public class TaskBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a TaskBusinessException with detail message.
     */
    public TaskBusinessException(String errorMessage) {
        super(errorMessage);
    }
}
