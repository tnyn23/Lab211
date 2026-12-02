package constants;

public final class Constants {

    public static final int MENU_ADD = 1;
    public static final int MENU_DISPLAY = 2;
    public static final int MENU_DELETE = 3;
    public static final int MENU_QUIT = 4;
    public static final int MIN_EXPENSE_ID = 1;
    public static final int INITIAL_ID_COUNTER = 0;
    public static final double MIN_AMOUNT = 0.0;
    public static final double INITIAL_TOTAL = 0.0;
    public static final String DATE_PARSE_PATTERN = "dd-MM-uuuu";
    public static final String DATE_DISPLAY_PATTERN = "dd-MM-yyyy";
    public static final String ROW_FORMAT = "%-6d %-14s %-14.2f %s";
    public static final String TOTAL_FORMAT = "Total: %.2f";

    /**
     * Prevents instantiation of the constants utility class.
     */
    private Constants() {
        // Utility class should not be instantiated.
    }
}
