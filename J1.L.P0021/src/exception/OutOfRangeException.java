package exception;

public class OutOfRangeException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao OutOfRangeException voi thong bao loi da cho.
     */
    public OutOfRangeException(String errorMessage) {
        // Chuyen thong bao loi vuot mien gia tri len lop cha Exception.
        super(errorMessage);
    }
}
