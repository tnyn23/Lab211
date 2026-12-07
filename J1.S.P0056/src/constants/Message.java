package constants;

public final class Message {

    // Ngan khoi tao doi tuong Message
    private Message() {
    }

    public static final String MENU = """
            ======= Worker Management =======
            1. Add Worker
            2. Up salary
            3. Down salary
            4. Display Information salary
            5. Exit""";

    public static final String ENTER_CHOICE = "Enter your choice: ";
    public static final String ENTER_CODE = "Enter Code: ";
    public static final String ENTER_NAME = "Enter Name: ";
    public static final String ENTER_AGE = "Enter Age: ";
    public static final String ENTER_SALARY = "Enter Salary: ";
    public static final String ENTER_LOCATION = "Enter Work Location: ";

    public static final String TITLE_ADD_WORKER = "--------- Add Worker ---------";
    public static final String TITLE_SALARY = "------- Up/Down Salary -------";
    public static final String TITLE_DISPLAY =
            "-------------------- Display Information Salary --------------------";
    public static final String TABLE_HEADER = String.format(
            "%-10s%-15s%-10s%-15s%-10s%-15s",
            "Code", "Name", "Age", "Salary", "Status", "Date"
    );

    public static final String EMPTY_INPUT = "Input cannot be empty!";
    public static final String INVALID_RANGE = "Value must be from %d to %d!";
    public static final String POSITIVE_NUMBER = "Number must be greater than 0!";
    public static final String INVALID_NUMBER = "Invalid number!";
    public static final String WORKER_NULL = "Worker does not exist!";
    public static final String DUPLICATE = "Code is duplicated!";
    public static final String EMPTY_DATABASE = "Database is empty!";
    public static final String EMPTY_HISTORY = "No salary history available!";
    public static final String INVALID_DECREASE = "Salary after decrease must be > 0!";
}
