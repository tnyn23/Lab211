package exception;

public class StudentBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao StudentBusinessException voi thong bao loi da cho.
     */
    public StudentBusinessException(String errorMessage) {
        // Chuyen thong bao vi pham nghiep vu len lop cha Exception.
        super(errorMessage);
    }
}
