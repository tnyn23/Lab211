package constants;

public final class Constants {

    public static final int MENU_CREATE = 1;
    public static final int MENU_FIND_AND_SORT = 2;
    public static final int MENU_UPDATE_OR_DELETE = 3;
    public static final int MENU_REPORT = 4;
    public static final int MENU_EXIT = 5;

    public static final int MIN_COURSE_CHOICE = 1;
    public static final int MAX_COURSE_CHOICE = 3;
    public static final int MIN_STUDENTS_BEFORE_ASK = 10;

    public static final String ACTION_UPDATE = "U";
    public static final String ACTION_DELETE = "D";
    public static final String CHOICE_YES = "Y";
    public static final String CHOICE_NO = "N";

    public static final String STUDENT_ID_REGEX = "^[A-Za-z0-9_-]{2,20}$";
    public static final String STUDENT_NAME_REGEX = "^[\\p{L}][\\p{L} .'-]{1,49}$";
    public static final String SEMESTER_REGEX = "^[A-Za-z0-9 _-]{2,20}$";

    public static final String REPORT_KEY_DELIMITER = "|";
    public static final String SUMMARY_SEPARATOR = " | ";

    /**
     * Prevents instantiation of this constants utility class.
     */
    private Constants() {
        // Utility class constructor intentionally kept private.
    }
}
