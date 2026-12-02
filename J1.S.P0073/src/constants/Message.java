package constants;

public final class Message {

    public static final String MAIN_MENU = "======= Handy Expense program ======\n"
            + "1. Add an expense\n"
            + "2. Display all expenses\n"
            + "3. Delete an expense\n"
            + "4. Quit\n"
            + "Your choice:";
    public static final String HEADER_ADD = "-------- Add an expense --------";
    public static final String HEADER_DISPLAY = "--------- Display all expenses --------";
    public static final String HEADER_DELETE = "-------- Delete an expense --------";
    public static final String TABLE_HEADER = String.format(
            "%-6s %-14s %-14s %s",
            "Id",
            "Date",
            "Amount",
            "Content"
    );
    public static final String PROMPT_DATE = "Enter Date (dd-MM-yyyy):";
    public static final String PROMPT_AMOUNT = "Enter Amount:";
    public static final String PROMPT_CONTENT = "Enter Content:";
    public static final String PROMPT_DELETE_ID = "Enter Id:";
    public static final String ERROR_EMPTY = "Input cannot be empty.";
    public static final String ERROR_INT = "Please enter a valid integer.";
    public static final String ERROR_DOUBLE = "Please enter a valid number.";
    public static final String ERROR_RANGE = "Value is out of allowed range.";
    public static final String ERROR_AMOUNT_POSITIVE = "Amount must be greater than 0.";
    public static final String ERROR_DATE = "Invalid date. Use valid date format dd-MM-yyyy.";
    public static final String ERROR_NULL_REQUEST = "Expense request cannot be null.";
    public static final String ERROR_EXPENSE_NOT_FOUND =
            "Delete an expense fail. Expense Id does not exist.";
    public static final String INFO_EMPTY_LIST = "No expenses found.";
    public static final String SUCCESS_ADD = "Add an expense successful. Expense Id: ";
    public static final String SUCCESS_DELETE = "Delete an expense successful.";

    /**
     * Prevents instantiation of the message utility class.
     */
    private Message() {
        // Utility class should not be instantiated.
    }
}
