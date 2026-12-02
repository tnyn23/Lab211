package exception;

public class ExpenseBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao ExpenseBusinessException voi thong bao loi chi tiet.
     */
    public ExpenseBusinessException(String errorMessage) {
        // Chuyen thong bao loi len constructor lop cha Exception.
        super(errorMessage);
    }
}
