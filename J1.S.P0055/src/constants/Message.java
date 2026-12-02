package constants;

public final class Message {

    public static final String MAIN_MENU = "========= Doctor Management ==========\n"
            + "1. Add Doctor\n"
            + "2. Update Doctor\n"
            + "3. Delete Doctor\n"
            + "4. Search Doctor\n"
            + "5. Exit\n"
            + "Choose an option (1-5):";
    public static final String HEADER_ADD = "--------- Add Doctor ----------";
    public static final String HEADER_UPDATE = "--------- Update Doctor -------";
    public static final String HEADER_DELETE = "--------- Delete Doctor -------";
    public static final String HEADER_SEARCH = "--------- Search Doctor --------";
    public static final String TABLE_HEADER = String.format(
            "%-10s %-18s %-20s %-12s",
            "Code", "Name", "Specialization", "Availability"
    );
    public static final String PROMPT_CODE = "Enter Code:";
    public static final String PROMPT_NAME = "Enter Name:";
    public static final String PROMPT_SPECIALIZATION = "Enter Specialization:";
    public static final String PROMPT_AVAILABILITY = "Enter Availability:";
    public static final String PROMPT_UPDATE_NAME = "Enter Name (blank to keep old):";
    public static final String PROMPT_UPDATE_SPEC = "Enter Specialization (blank to keep old):";
    public static final String PROMPT_UPDATE_AVAIL = "Enter Availability (blank to keep old):";
    public static final String PROMPT_SEARCH_TEXT = "Enter text:";
    public static final String ERROR_EMPTY = "Input cannot be empty.";
    public static final String ERROR_INT = "Please enter a valid integer.";
    public static final String ERROR_RANGE = "Value is out of allowed range.";
    public static final String ERROR_DB_NOT_EXIST = "Database does not exist.";
    public static final String ERROR_DATA_NOT_EXIST = "Data does not exist.";
    public static final String ERROR_CODE_DUPLICATE_PREFIX = "Doctor code [";
    public static final String ERROR_CODE_DUPLICATE_SUFFIX = "] is duplicate.";
    public static final String ERROR_CODE_NOT_EXIST = "Doctor code doesn't exist.";
    public static final String INFO_NO_RESULT = "No matching doctor found.";
    public static final String SUCCESS_ADD = "Add doctor successfully.";
    public static final String SUCCESS_UPDATE = "Update doctor successfully.";
    public static final String SUCCESS_DELETE = "Delete doctor successfully.";

    /**
     * Prevent instantiation of message utility class.
     */
    private Message() {
    }
}
