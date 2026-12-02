package constants;

public final class Constants {

    public static final int MENU_ADD_WORKER = 1;
    public static final int MENU_UP_SALARY = 2;
    public static final int MENU_DOWN_SALARY = 3;
    public static final int MENU_DISPLAY_HISTORY = 4;
    public static final int MENU_EXIT = 5;
    public static final int MIN_AGE = 18;
    public static final int MAX_AGE = 50;
    public static final double MIN_SALARY = 0.0;
    public static final String DATE_DISPLAY_PATTERN = "dd/MM/yyyy";
    public static final String ROW_FORMAT = "%-8s %-18s %-6d %-12.2f %-8s %s";

    /**
     * Prevents instantiation of the constants utility class.
     */
    private Constants() {
        // Utility class should not be instantiated.
    }
}
