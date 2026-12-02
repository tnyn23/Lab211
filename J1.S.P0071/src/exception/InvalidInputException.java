package exception;

public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao InvalidInputException voi thong bao loi chi tiet.
     */
    public InvalidInputException(String errorMessage) {
        super(errorMessage);
    }
}
