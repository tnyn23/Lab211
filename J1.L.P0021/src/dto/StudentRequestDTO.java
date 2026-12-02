package dto;

import constants.CourseName;

public class StudentRequestDTO {

    private final String studentId;
    private final String studentName;
    private final String semester;
    private final CourseName courseName;
    private final String searchKeyword;

    /**
     * Constructs a StudentRequestDTO for creating a new student enrollment.
     */
    public StudentRequestDTO(
            String newStudentId,
            String newStudentName,
            String newSemester,
            CourseName newCourseName) {
        // Initialize enrollment fields and leave search keyword empty.
        this.studentId = newStudentId;
        this.studentName = newStudentName;
        this.semester = newSemester;
        this.courseName = newCourseName;
        this.searchKeyword = "";
    }

    /**
     * Constructs a StudentRequestDTO for finding and sorting students by name.
     */
    public StudentRequestDTO(String newSearchKeyword) {
        // Initialize search keyword and default unused enrollment fields.
        this.studentId = "";
        this.studentName = "";
        this.semester = "";
        this.courseName = null;
        this.searchKeyword = newSearchKeyword;
    }

    /**
     * Returns the student Id.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Returns the student name.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Returns the semester string.
     */
    public String getSemester() {
        return this.semester;
    }

    /**
     * Returns the selected course enum.
     */
    public CourseName getCourseName() {
        return this.courseName;
    }

    /**
     * Returns the search keyword for Find and Sort.
     */
    public String getSearchKeyword() {
        return this.searchKeyword;
    }
}
