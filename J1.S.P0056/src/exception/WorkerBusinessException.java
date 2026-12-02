package exception;

public class WorkerBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao WorkerBusinessException voi thong bao loi chi tiet.
     */
    public WorkerBusinessException(String errorMessage) {
        // Chuyen thong bao loi len constructor lop cha Exception.
        super(errorMessage);
    }
}
