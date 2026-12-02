package exception;

public class EbankBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao EbankBusinessException voi thong bao loi da cho.
     */
    public EbankBusinessException(String errorMessage) {
        // Chuyen thong bao loi nghiep vu len lop cha Exception.
        super(errorMessage);
    }
}
