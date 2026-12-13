package constants;

public final class Constants {

    public static final int MENU_ADD = 1;
    public static final int MENU_DISPLAY = 2;
    public static final int MENU_DELETE = 3;
    public static final int MENU_QUIT = 4;

    public static final int MIN_ID = 1;
    public static final double MIN_AMOUNT = 0.0;
    public static final int EXPECTED_COLUMNS = 3;
    public static final int SPLIT_LIMIT = -1;

    public static final String FILE_DELIMITER = ",";
    public static final String DATE_PARSE_PATTERN = "dd-MM-uuuu";
    public static final String DATE_DISPLAY_PATTERN = "dd-MMM-yyyy";
    public static final String ROW_FORMAT = "%-6d %-14s %-14.2f %s";
    public static final String TOTAL_FORMAT = "Total: %.2f";

    // Ngan khoi tao doi tuong Constants
    private Constants() {
    }
}
