package exception;

public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao InvalidInputException voi thong bao loi cu the.
     */
    public InvalidInputException(String errorMessage) {
        // Chuyen thong bao chi tiet len constructor lop cha Exception.
        super(errorMessage);
    }
}
