package exception;

public class DoctorException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs a DoctorException for doctor business rule violations.
     */
    public DoctorException(String errorMessage) {
        super(errorMessage);
    }
}
