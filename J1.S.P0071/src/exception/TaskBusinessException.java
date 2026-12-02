package exception;

public class TaskBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao TaskBusinessException voi thong bao loi chi tiet.
     */
    public TaskBusinessException(String errorMessage) {
        super(errorMessage);
    }
}
