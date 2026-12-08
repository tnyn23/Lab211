package constants;

public final class Message {

    // Ngan khoi tao doi tuong Message
    private Message() {
    }

    public static final String MENU = """
            ======== WELCOME TO STUDENT MANAGEMENT ========
            1. Create
            2. Find and Sort
            3. Update/Delete
            4. Report
            5. Exit""";

    public static final String ENTER_CHOICE = "Enter your choice: ";
    public static final String ENTER_ID = "Enter Student Id: ";
    public static final String ENTER_NAME = "Enter Student Name: ";
    public static final String ENTER_SEMESTER = "Enter Semester: ";
    public static final String ENTER_COURSE = "Enter Course (Java / .Net / C/C++): ";
    public static final String ENTER_SEARCH_NAME = "Enter name to search: ";
    public static final String ASK_CONTINUE = "Do you want to continue (Y/N)? ";
    public static final String ASK_UPDATE_DELETE =
            "Do you want to update (U) or delete (D)? ";

    public static final String HEADER_FIND_SORT = String.format(
            Constants.ROW_FORMAT, "Student Name", "Semester", "Course"
    );
    public static final String HEADER_REPORT = String.format(
            Constants.ROW_FORMAT, "Student Name", "Course", "Total"
    );

    public static final String CREATE_SUCCESS = "Create student course successful!";
    public static final String UPDATE_SUCCESS = "Update student successful!";
    public static final String DELETE_SUCCESS = "Delete student successful!";

    public static final String EMPTY_INPUT = "Input cannot be empty!";
    public static final String INVALID_RANGE = "Value must be from %d to %d!";
    public static final String INVALID_NUMBER = "Invalid number!";
    public static final String INVALID_COURSE =
            "Course must be Java, .Net or C/C++!";
    public static final String INVALID_YN = "Please enter Y or N!";
    public static final String INVALID_UD = "Please enter U or D!";
    public static final String EMPTY_DATABASE = "Database is empty!";
    public static final String STUDENT_NOT_FOUND = "Student does not exist!";
    public static final String DUPLICATE_ID =
            "Student Id already exists with a different name!";
    public static final String DUPLICATE_COURSE =
            "Student already registered this course in this semester!";
}
