package constants;

public final class Message {

    public static final String MAIN_MENU = "========= Task Program =========\n"
            + "1. Add Task\n"
            + "2. Delete Task\n"
            + "3. Display Task\n"
            + "4. Exit\n"
            + "Choose an option (1-4):";
    public static final String HEADER_ADD = "------------ Add Task ------------";
    public static final String HEADER_DELETE = "----------- Delete Task -----------";
    public static final String HEADER_LIST = "--------------------------------- Task "
            + "---------------------------------\n"
            + String.format(
                    "%-4s %-18s %-10s %-12s %-6s %-14s %-14s",
                    "Id", "Name", "Task Type", "Date", "Time", "Assignee", "Reviewer"
            );
    public static final String PROMPT_NAME = "Requirement Name:";
    public static final String PROMPT_TYPE = "Task Type (1.Code, 2.Test, 3.Design, 4.Review):";
    public static final String PROMPT_DATE = "Date (dd-MM-yyyy):";
    public static final String PROMPT_FROM = "From (8.0 - 17.0, step 0.5):";
    public static final String PROMPT_TO = "To (8.5 - 17.5, step 0.5):";
    public static final String PROMPT_ASSIGNEE = "Assignee:";
    public static final String PROMPT_REVIEWER = "Reviewer:";
    public static final String PROMPT_DELETE_ID = "Enter Task Id to delete:";
    public static final String ERROR_EMPTY = "Input cannot be empty.";
    public static final String ERROR_INT = "Please enter a valid integer.";
    public static final String ERROR_DOUBLE = "Please enter a valid number.";
    public static final String ERROR_RANGE = "Value is out of allowed range.";
    public static final String ERROR_TIME_STEP = "Time must be in 0.5 increments (8.0, 8.5...).";
    public static final String ERROR_TIME_ORDER = "Plan From must be strictly less than Plan To.";
    public static final String ERROR_DATE = "Invalid date. Use valid dd-MM-yyyy format.";
    public static final String ERROR_OVERLAP = "Assignee already has an overlapping task.";
    public static final String ERROR_NOT_FOUND = "Task Id not found.";
    public static final String INFO_EMPTY_LIST = "Task list is currently empty.";
    public static final String SUCCESS_ADD = "Task added successfully with Id: ";
    public static final String SUCCESS_DELETE = "Task deleted successfully.";

    /**
     * Prevent instantiation of message utility class.
     */
    private Message() {
    }
}
