package exception;

public class ShapeBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a ShapeBusinessException with the given error message.
     */
    public ShapeBusinessException(String errorMessage) {
        // Forward detail message to parent Exception constructor.
        super(errorMessage);
    }
}
