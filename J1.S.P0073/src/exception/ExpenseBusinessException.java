package exception;

public class ExpenseBusinessException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Constructs an ExpenseBusinessException with the specified detail message.
     */
    public ExpenseBusinessException(String errorMessage) {
        // Delegate error message initialization to parent Exception class.
        super(errorMessage);
    }
}
