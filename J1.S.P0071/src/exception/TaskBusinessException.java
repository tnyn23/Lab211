package exception;

public class TaskBusinessException extends Exception {

    /**
     * Constructs a TaskBusinessException with detail message.
     */
    public TaskBusinessException(String errorMessage) {
        super(errorMessage);
    }
}
