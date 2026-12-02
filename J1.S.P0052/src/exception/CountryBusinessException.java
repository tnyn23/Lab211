package exception;

public class CountryBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao CountryBusinessException voi thong bao loi cu the.
     */
    public CountryBusinessException(String errorMessage) {
        // Chuyen thong bao chi tiet len constructor lop cha Exception.
        super(errorMessage);
    }
}
