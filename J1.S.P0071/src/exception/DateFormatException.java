package exception;

public class DateFormatException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao DateFormatException voi thong bao loi chi tiet.
     */
    public DateFormatException(String errorMessage) {
        super(errorMessage);
    }
}
