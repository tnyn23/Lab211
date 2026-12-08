package constants;

public final class Message {

    // Ngan khoi tao doi tuong Message
    private Message() {
    }

    public static final String MENU = """
            ========= Task Program =========
            1. Add Task
            2. Delete Task
            3. Display Task
            4. Exit""";

    public static final String ENTER_CHOICE = "Enter your choice: ";
    public static final String ENTER_NAME = "Requirement Name: ";
    public static final String ENTER_TYPE = "Task Type (1-Code, 2-Test, 3-Design, 4-Review): ";
    public static final String ENTER_DATE = "Date (dd-MM-yyyy): ";
    public static final String ENTER_FROM = "From (8.0 - 17.5): ";
    public static final String ENTER_TO = "To (8.0 - 17.5): ";
    public static final String ENTER_ASSIGNEE = "Assignee: ";
    public static final String ENTER_REVIEWER = "Reviewer: ";
    public static final String ENTER_ID = "Enter Id: ";

    public static final String TITLE_ADD = "------------ Add Task ------------";
    public static final String TITLE_DELETE = "----------- Delete Task -----------";
    public static final String TITLE_DISPLAY =
            "------------------------ Task ------------------------";
    public static final String TABLE_HEADER = String.format(
            "%-5s %-16s %-10s %-12s %-6s %-12s %-12s",
            "Id", "Name", "Task Type", "Date", "Time", "Assignee", "Reviewer"
    );

    public static final String ADD_SUCCESS = "Add task successful!";
    public static final String DELETE_SUCCESS = "Delete task successful!";
    public static final String EMPTY_LIST = "Task list is empty!";

    public static final String EMPTY_INPUT = "Input cannot be empty!";
    public static final String INVALID_RANGE = "Value must be from %d to %d!";
    public static final String INVALID_NUMBER = "Invalid number!";
    public static final String INVALID_DATE = "Invalid date! Use valid dd-MM-yyyy.";
    public static final String INVALID_TIME =
            "Plan time must be from 8.0 to 17.5 with step 0.5!";
    public static final String INVALID_TIME_ORDER = "Plan From must be less than Plan To!";
    public static final String OVERLAP_TASK =
            "Assignee already has an overlapping task on this date!";
    public static final String TASK_NOT_FOUND = "Task Id does not exist!";
}
