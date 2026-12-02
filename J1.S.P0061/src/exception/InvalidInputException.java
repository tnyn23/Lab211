package exception;

public class InvalidInputException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao InvalidInputException voi thong bao loi duoc truyen vao.
     */
    public InvalidInputException(String errorMessage) {
        // Chuyen thong bao loi len constructor cua lop cha Exception.
        super(errorMessage);
    }
}
