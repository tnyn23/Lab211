package exception;

public class DoctorException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao DoctorException khi vi pham quy tac nghiep vu bac si.
     */
    public DoctorException(String errorMessage) {
        super(errorMessage);
    }
}
