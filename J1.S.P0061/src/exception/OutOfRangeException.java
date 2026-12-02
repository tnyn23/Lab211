package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao OutOfRangeException voi thong bao loi duoc truyen vao.
     */
    public OutOfRangeException(String errorMessage) {
        // Chuyen thong bao loi len constructor cua lop cha Exception.
        super(errorMessage);
    }
}
