package constants;

public final class Message {

    // Ngan khoi tao doi tuong Message
    private Message() {
    }

    public static final String MENU = """
            ======= Handy Expense program ======
            1. Add an expense
            2. Display all expenses
            3. Delete an expense
            4. Quit""";

    public static final String ENTER_CHOICE = "Your choice: ";
    public static final String ENTER_FILE_PATH = "Enter file path: ";
    public static final String ENTER_ID = "Enter Id: ";

    public static final String TITLE_ADD = "-------- Add an expense --------";
    public static final String TITLE_DISPLAY = "--------- Display all expenses ---------";
    public static final String TITLE_DELETE = "-------- Delete an expense --------";
    public static final String TABLE_HEADER = String.format(
            "%-6s %-14s %-14s %s",
            "Id", "Date", "Amount", "Content"
    );

    public static final String EMPTY_LIST = "No expenses found!";
    public static final String EMPTY_INPUT = "Input cannot be empty!";
    public static final String INVALID_RANGE = "Value must be from %d to %d!";
    public static final String POSITIVE_AMOUNT = "Amount must be greater than 0!";
    public static final String INVALID_NUMBER = "Invalid number!";
    public static final String INVALID_DATE = "Invalid date! Use valid dd-MM-yyyy.";
    public static final String EXPENSE_NOT_FOUND =
            "Delete an expense fail. Expense Id does not exist!";
    public static final String FILE_NOT_FOUND = "File does not exist!";
    public static final String FILE_READ_ERROR = "Cannot read file!";
    public static final String EMPTY_FILE = "File is empty!";
    public static final String INVALID_LINE_FORMAT =
            "Invalid format (expected: Date,Amount,Content)!";
    public static final String FILE_LINE_ERROR = "Line %d: %s";
}
