package constants;

public final class Constants {

    public static final int MAX_COUNTRIES = 11;
    public static final int MENU_MIN_CHOICE = 1;
    public static final int MENU_MAX_CHOICE = 5;
    public static final int MENU_ADD_COUNTRY = 1;
    public static final int MENU_DISPLAY_ALL = 2;
    public static final int MENU_SEARCH_COUNTRY = 3;
    public static final int MENU_SORT_COUNTRY = 4;
    public static final int MENU_EXIT = 5;

    public static final double MIN_TOTAL_AREA = 0.0;
    public static final String BASE_ROW_FORMAT = "%-10s%-25s%-20.1f";
    public static final String TABLE_HEADER_FORMAT = "%-10s%-25s%-20s%-20s";
    public static final String TABLE_ROW_FORMAT = "%-10s%-25s%-20.1f%-20s";

    /**
     * Prevents instantiation of the constants utility class.
     */
    private Constants() {
        // Utility class constructor intentionally left empty.
    }
}
