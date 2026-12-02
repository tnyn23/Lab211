package exception;

public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao InvalidInputException voi thong bao loi da cho.
     */
    public InvalidInputException(String errorMessage) {
        // Chuyen thong bao loi kiem tra du lieu len lop cha Exception.
        super(errorMessage);
    }
}
