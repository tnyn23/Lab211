package dto;

public class StudentReportResponseDTO {

    private final String studentName;
    private final String courseLabel;
    private final int totalCourseCount;

    /**
     * Khoi tao StudentReportResponseDTO luu tong so khoa hoc da tong hop.
     */
    public StudentReportResponseDTO(
            String newStudentName,
            String newCourseLabel,
            int newTotalCourseCount) {
        // Luu cac truong dong bao cao bat bien de hien thi o StudentView.
        this.studentName = newStudentName;
        this.courseLabel = newCourseLabel;
        this.totalCourseCount = newTotalCourseCount;
    }

    /**
     * Tra ve ho ten sinh vien cua dong bao cao nay.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Tra ve ten khoa hoc cua dong bao cao nay.
     */
    public String getCourseLabel() {
        return this.courseLabel;
    }

    /**
     * Tra ve tong so lan dang ky khoa hoc nay cua sinh vien.
     */
    public int getTotalCourseCount() {
        return this.totalCourseCount;
    }
}
