package dto;

public class StudentResponseDTO {

    private final String studentId;
    private final String studentName;
    private final String semester;
    private final String courseLabel;

    /**
     * Khoi tao StudentResponseDTO de hien thi mot dong dang ky sinh vien.
     */
    public StudentResponseDTO(
            String newStudentId,
            String newStudentName,
            String newSemester,
            String newCourseLabel) {
        // Luu cac gia tri hien thi bat bien tach biet khoi model.
        this.studentId = newStudentId;
        this.studentName = newStudentName;
        this.semester = newSemester;
        this.courseLabel = newCourseLabel;
    }

    /**
     * Tra ve ma sinh vien.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Tra ve ho ten sinh vien.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Tra ve hoc ky dang ky.
     */
    public String getSemester() {
        return this.semester;
    }

    /**
     * Tra ve ten hien thi cua khoa hoc.
     */
    public String getCourseLabel() {
        return this.courseLabel;
    }
}
