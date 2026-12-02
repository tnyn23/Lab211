package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao OutOfRangeException voi thong bao loi chi tiet.
     */
    public OutOfRangeException(String errorMessage) {
        // Chuyen thong bao loi len constructor lop cha Exception.
        super(errorMessage);
    }
}
