package constants;

public final class Message {

    public static final String MAIN_MENU = "======== Worker Management =========\n"
            + "1. Add Worker\n"
            + "2. Up salary\n"
            + "3. Down salary\n"
            + "4. Display Information salary\n"
            + "5. Exit\n"
            + "Your choice:";
    public static final String HEADER_ADD = "--------- Add Worker ----------";
    public static final String HEADER_UP_SALARY = "--------- Up Salary -----------";
    public static final String HEADER_DOWN_SALARY = "-------- Down Salary ----------";
    public static final String HEADER_HISTORY =
            "--------------------Display Information Salary-----------------------";
    public static final String TABLE_HEADER = String.format(
            "%-8s %-18s %-6s %-12s %-8s %s",
            "Code",
            "Name",
            "Age",
            "Salary",
            "Status",
            "Date"
    );
    public static final String PROMPT_ID = "Enter Code:";
    public static final String PROMPT_NAME = "Enter Name:";
    public static final String PROMPT_AGE = "Enter Age (18-50):";
    public static final String PROMPT_SALARY = "Enter Salary:";
    public static final String PROMPT_LOCATION = "Enter work location:";
    public static final String PROMPT_ADJUST_AMOUNT = "Enter Salary amount:";
    public static final String ERROR_EMPTY = "Input cannot be empty.";
    public static final String ERROR_INT = "Please enter a valid integer.";
    public static final String ERROR_DOUBLE = "Please enter a valid number.";
    public static final String ERROR_RANGE = "Value is out of allowed range.";
    public static final String ERROR_SALARY_POSITIVE = "Salary amount must be greater than 0.";
    public static final String ERROR_INVALID_AGE = "Age must be in range 18 to 50.";
    public static final String ERROR_NULL_REQUEST = "Worker request cannot be null.";
    public static final String ERROR_DUPLICATE_ID = "Worker Id already exists.";
    public static final String ERROR_WORKER_NOT_FOUND = "Worker Id does not exist.";
    public static final String ERROR_INVALID_DOWN_AMOUNT =
            "Decrease amount must be less than current salary.";
    public static final String INFO_EMPTY_HISTORY = "No salary adjustment history found.";
    public static final String SUCCESS_ADD_WORKER = "Add worker successfully.";
    public static final String SUCCESS_UP_SALARY = "Increase salary successfully.";
    public static final String SUCCESS_DOWN_SALARY = "Decrease salary successfully.";

    /**
     * Prevents instantiation of the message utility class.
     */
    private Message() {
        // Utility class should not be instantiated.
    }
}
