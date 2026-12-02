package exception;

public class CountryBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a CountryBusinessException with the given error message.
     */
    public CountryBusinessException(String errorMessage) {
        // Forward detail message to parent Exception constructor.
        super(errorMessage);
    }
}
