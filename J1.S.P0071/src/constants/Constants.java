package constants;

public final class Constants {

    public static final int MENU_ADD_TASK = 1;
    public static final int MENU_DELETE_TASK = 2;
    public static final int MENU_DISPLAY_TASK = 3;
    public static final int MENU_EXIT = 4;
    public static final int MIN_TASK_TYPE_ID = 1;
    public static final int MAX_TASK_TYPE_ID = 4;
    public static final int MIN_TASK_ID = 1;
    public static final double MIN_PLAN_TIME = 8.0;
    public static final double MAX_PLAN_TIME = 17.5;
    public static final double TIME_STEP_MULTIPLIER = 2.0;
    public static final double ZERO_REMAINDER = 0.0;
    public static final String DATE_PATTERN = "dd-MM-uuuu";
    public static final String DISPLAY_DATE_PATTERN = "dd-MM-yyyy";

    /**
     * Prevent instantiation of constant utility class.
     */
    private Constants() {
    }
}
