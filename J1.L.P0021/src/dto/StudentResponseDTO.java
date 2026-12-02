package dto;

public class StudentResponseDTO {

    private final String studentId;
    private final String studentName;
    private final String semester;
    private final String courseLabel;

    /**
     * Constructs a StudentResponseDTO for rendering a student enrollment row.
     */
    public StudentResponseDTO(
            String newStudentId,
            String newStudentName,
            String newSemester,
            String newCourseLabel) {
        // Store immutable display values decoupled from domain model.
        this.studentId = newStudentId;
        this.studentName = newStudentName;
        this.semester = newSemester;
        this.courseLabel = newCourseLabel;
    }

    /**
     * Returns the student Id.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Returns the student full name.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Returns the enrollment semester.
     */
    public String getSemester() {
        return this.semester;
    }

    /**
     * Returns the printable course label.
     */
    public String getCourseLabel() {
        return this.courseLabel;
    }
}
