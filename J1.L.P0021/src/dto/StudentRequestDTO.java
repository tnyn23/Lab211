package dto;

import constants.CourseName;

public class StudentRequestDTO {

    private final String studentId;
    private final String studentName;
    private final String semester;
    private final CourseName courseName;
    private final String searchKeyword;

    /**
     * Khoi tao StudentRequestDTO de tao moi ban ghi dang ky sinh vien.
     */
    public StudentRequestDTO(
            String newStudentId,
            String newStudentName,
            String newSemester,
            CourseName newCourseName) {
        // Khoi tao cac truong dang ky va de trong tu khoa tim kiem.
        this.studentId = newStudentId;
        this.studentName = newStudentName;
        this.semester = newSemester;
        this.courseName = newCourseName;
        this.searchKeyword = "";
    }

    /**
     * Khoi tao StudentRequestDTO de tim kiem va sap xep sinh vien theo ten.
     */
    public StudentRequestDTO(String newSearchKeyword) {
        // Khoi tao tu khoa tim kiem va dat mac dinh cac truong khong dung.
        this.studentId = "";
        this.studentName = "";
        this.semester = "";
        this.courseName = null;
        this.searchKeyword = newSearchKeyword;
    }

    /**
     * Tra ve ma sinh vien.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Tra ve ten sinh vien.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Tra ve chuoi hoc ky.
     */
    public String getSemester() {
        return this.semester;
    }

    /**
     * Tra ve enum khoa hoc da chon.
     */
    public CourseName getCourseName() {
        return this.courseName;
    }

    /**
     * Tra ve tu khoa tim kiem cho chuc nang Find and Sort.
     */
    public String getSearchKeyword() {
        return this.searchKeyword;
    }
}
