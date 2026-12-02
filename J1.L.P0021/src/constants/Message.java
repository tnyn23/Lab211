package constants;

public final class Message {

    public static final String MAIN_MENU =
            "\nWELCOME TO STUDENT MANAGEMENT\n"
            + "1. Create\n"
            + "2. Find and Sort\n"
            + "3. Update/Delete\n"
            + "4. Report\n"
            + "5. Exit";

    public static final String HEADER_CREATE = "\n--- Create Student ---";
    public static final String HEADER_FIND_SORT = "\n--- Find and Sort Students ---";
    public static final String HEADER_UPDATE_DELETE = "\n--- Update / Delete Student ---";

    public static final String PROMPT_MENU_CHOICE = "Choose an option (1-5): ";
    public static final String PROMPT_STUDENT_ID = "Enter student Id (e.g. HE170001): ";
    public static final String PROMPT_STUDENT_NAME = "Enter student name: ";
    public static final String PROMPT_SEMESTER = "Enter semester (e.g. SP25): ";
    public static final String PROMPT_COURSE =
            "Select course (1. Java | 2. .Net | 3. C/C++): ";
    public static final String PROMPT_SEARCH_NAME =
            "Enter student name to search (blank for all): ";
    public static final String PROMPT_ACTION =
            "Do you want to update (U) or delete (D) student? ";
    public static final String PROMPT_TARGET_SEMESTER =
            "Enter target semester (blank if student has 1 record): ";
    public static final String PROMPT_TARGET_COURSE =
            "Enter target course (1. Java | 2. .Net | 3. C/C++, blank if 1 record): ";
    public static final String PROMPT_NEW_NAME = "Enter new student name: ";
    public static final String PROMPT_NEW_SEMESTER = "Enter new semester: ";
    public static final String PROMPT_NEW_COURSE =
            "Select new course (1. Java | 2. .Net | 3. C/C++): ";
    public static final String PROMPT_CONTINUE =
            "Do you want to continue creating students (Y/N)? ";

    public static final String TABLE_STUDENT_HEADER =
            String.format("%-12s | %-25s | %-12s | %-10s",
                    "Id", "Student Name", "Semester", "Course");
    public static final String TABLE_STUDENT_DIVIDER =
            "-------------+---------------------------+--------------+-----------";
    public static final String TABLE_STUDENT_ROW_FORMAT =
            "%-12s | %-25s | %-12s | %-10s";

    public static final String TABLE_REPORT_HEADER =
            String.format("%-25s | %-10s | %-15s",
                    "Student Name", "Course", "Total of Course");
    public static final String TABLE_REPORT_DIVIDER =
            "--------------------------+------------+----------------";
    public static final String TABLE_REPORT_ROW_FORMAT =
            "%-25s | %-10s | %-15d";

    public static final String SUCCESS_CREATE = "Student enrollment created successfully: ";
    public static final String SUCCESS_UPDATE = "Student enrollment updated successfully: ";
    public static final String SUCCESS_DELETE = "Student enrollment deleted successfully: ";
    public static final String INFO_EMPTY_LIST = "No matching student records found.";
    public static final String INFO_EMPTY_REPORT = "No student enrollments to report.";
    public static final String INFO_EXIT = "Exiting Student Management. Goodbye!";

    public static final String ERROR_EMPTY_INPUT = "Error: Input cannot be empty.";
    public static final String ERROR_INVALID_INTEGER = "Error: Please enter a valid integer.";
    public static final String ERROR_MENU_RANGE = "Error: Choice must be between 1 and 5.";
    public static final String ERROR_COURSE_RANGE =
            "Error: Course choice must be between 1 and 3.";
    public static final String ERROR_INVALID_ID =
            "Error: Student Id must be 2-20 characters (letters, digits, _, -).";
    public static final String ERROR_INVALID_NAME =
            "Error: Student name must be 2-50 alphabetic characters.";
    public static final String ERROR_INVALID_SEMESTER =
            "Error: Semester must be 2-20 alphanumeric characters.";
    public static final String ERROR_INVALID_ACTION =
            "Error: Please enter U (Update) or D (Delete).";
    public static final String ERROR_INVALID_YES_NO =
            "Error: Please enter Y (Yes) or N (No).";
    public static final String ERROR_NULL_REQUEST = "Error: Request data is missing.";
    public static final String ERROR_DUPLICATE_ENROLLMENT =
            "Error: Student is already enrolled in this semester and course.";
    public static final String ERROR_ID_NAME_CONFLICT =
            "Error: Student Id already exists with a different student name.";
    public static final String ERROR_STUDENT_NOT_FOUND =
            "Error: Student Id does not exist.";
    public static final String ERROR_ENROLLMENT_NOT_FOUND =
            "Error: Specified enrollment (Id, semester, course) was not found.";
    public static final String ERROR_MULTIPLE_RECORDS_SPECIFY_KEY =
            "Error: Student has multiple enrollments; specify target semester and course.";

    /**
     * Prevents instantiation of this message constants class.
     */
    private Message() {
        // Utility class constructor intentionally kept private.
    }
}
