package dto;

public class StudentReportResponseDTO {

    private final String studentName;
    private final String courseLabel;
    private final int totalCourseCount;

    /**
     * Constructs a StudentReportResponseDTO holding aggregated course totals.
     */
    public StudentReportResponseDTO(
            String newStudentName,
            String newCourseLabel,
            int newTotalCourseCount) {
        // Store immutable report row fields for rendering in StudentView.
        this.studentName = newStudentName;
        this.courseLabel = newCourseLabel;
        this.totalCourseCount = newTotalCourseCount;
    }

    /**
     * Returns the student full name for this report entry.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Returns the course label for this report entry.
     */
    public String getCourseLabel() {
        return this.courseLabel;
    }

    /**
     * Returns the total number of enrollments in this course for the student.
     */
    public int getTotalCourseCount() {
        return this.totalCourseCount;
    }
}
