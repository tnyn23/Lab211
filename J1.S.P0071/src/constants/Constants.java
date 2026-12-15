package constants;

public final class Constants {

    public static final int MENU_ADD = 1;
    public static final int MENU_DELETE = 2;
    public static final int MENU_DISPLAY = 3;
    public static final int MENU_EXIT = 4;

    public static final int MIN_ID = 1;
    public static final int MIN_TYPE_ID = 1;
    public static final int MAX_TYPE_ID = 4;
    public static final int TYPE_CODE_ID = 1;
    public static final int TYPE_TEST_ID = 2;
    public static final int TYPE_DESIGN_ID = 3;
    public static final int TYPE_REVIEW_ID = 4;

    public static final String TASK_TYPE_CODE = "Code";
    public static final String TASK_TYPE_TEST = "Test";
    public static final String TASK_TYPE_DESIGN = "Design";
    public static final String TASK_TYPE_REVIEW = "Review";

    public static final double MIN_TIME = 8.0;
    public static final double MAX_TIME = 17.5;
    public static final double HALF_HOUR_FACTOR = 2.0;

    public static final String DATE_PARSE_PATTERN = "dd-MM-uuuu";
    public static final String DATE_DISPLAY_PATTERN = "dd-MM-yyyy";
    public static final String ROW_FORMAT =
            "%-5d %-16s %-10s %-12s %-6.1f %-12s %-12s";

    // Ngan khoi tao doi tuong Constants
    private Constants() {
    }
}
