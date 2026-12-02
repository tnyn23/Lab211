package exception;

public class EbankBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an EbankBusinessException with the given error message.
     */
    public EbankBusinessException(String errorMessage) {
        // Forward business error description to Exception base class.
        super(errorMessage);
    }
}
