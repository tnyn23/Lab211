package constants;

public enum CourseName {

    JAVA(1, "Java"),
    DOT_NET(2, ".Net"),
    C_CPP(3, "C/C++");

    private final int courseChoice;
    private final String courseLabel;

    /**
     * Constructs a CourseName enum constant with menu choice and display label.
     */
    CourseName(int newCourseChoice, String newCourseLabel) {
        // Initialize numeric choice code and printable course name.
        this.courseChoice = newCourseChoice;
        this.courseLabel = newCourseLabel;
    }

    /**
     * Returns the numeric selection value for this course.
     */
    public int getCourseChoice() {
        return this.courseChoice;
    }

    /**
     * Returns the human-readable course label.
     */
    public String getCourseLabel() {
        return this.courseLabel;
    }

    /**
     * Resolves a CourseName by its numeric menu choice, or null if not found.
     */
    public static CourseName fromChoice(int targetChoice) {
        CourseName matchedCourse = null;

        // Scan enum values to match the given numeric choice.
        for (CourseName currentCourse : CourseName.values()) {
            if (currentCourse.getCourseChoice() == targetChoice) {
                matchedCourse = currentCourse;
                break;
            }
        }

        return matchedCourse;
    }

    /**
     * Resolves a CourseName by its display label ignoring case, or null if unmatched.
     */
    public static CourseName fromLabel(String targetLabel) {
        CourseName matchedCourse = null;
        String trimmedLabel = "";

        // Return null immediately for blank or missing label input.
        if ((targetLabel == null) || targetLabel.trim().isEmpty()) {
            return null;
        }

        trimmedLabel = targetLabel.trim();

        // Scan enum values for a case-insensitive label match.
        for (CourseName currentCourse : CourseName.values()) {
            if (currentCourse.getCourseLabel().equalsIgnoreCase(trimmedLabel)) {
                matchedCourse = currentCourse;
                break;
            }
        }

        return matchedCourse;
    }
}
