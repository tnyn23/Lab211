package exception;

public class WorkerBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a WorkerBusinessException with the specified detail message.
     */
    public WorkerBusinessException(String errorMessage) {
        // Delegate error message initialization to parent Exception class.
        super(errorMessage);
    }
}
