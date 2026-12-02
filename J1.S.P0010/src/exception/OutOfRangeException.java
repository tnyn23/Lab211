package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao OutOfRangeException voi thong bao loi duoc truyen vao.
     */
    public OutOfRangeException(String errorMessage) {
        super(errorMessage);
    }
}
