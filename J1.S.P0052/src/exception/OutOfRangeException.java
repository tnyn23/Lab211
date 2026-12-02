package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao OutOfRangeException voi thong bao loi cu the.
     */
    public OutOfRangeException(String errorMessage) {
        // Chuyen thong bao chi tiet len constructor lop cha Exception.
        super(errorMessage);
    }
}
