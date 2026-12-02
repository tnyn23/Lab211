package exception;

public class ShapeBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Khoi tao ShapeBusinessException voi thong bao loi duoc truyen vao.
     */
    public ShapeBusinessException(String errorMessage) {
        // Chuyen thong bao loi len constructor cua lop cha Exception.
        super(errorMessage);
    }
}
