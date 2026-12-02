package model;

import constants.CourseName;

public class Student {

    private String studentId = "";
    private String studentName = "";
    private String semester = "";
    private CourseName courseName = CourseName.JAVA;

    /**
     * Khoi tao ban ghi dang ky Student voi Id, ten, hoc ky va khoa hoc.
     */
    public Student(
            String newStudentId,
            String newStudentName,
            String newSemester,
            CourseName newCourseName) {
        // Khoi tao cac thuoc tinh thuc the sinh vien tu gia tri hop le.
        this.studentId = newStudentId;
        this.studentName = newStudentName;
        this.semester = newSemester;
        this.courseName = newCourseName;
    }

    /**
     * Tra ve ma sinh vien.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Cap nhat ma sinh vien.
     */
    public void setStudentId(String newStudentId) {
        // Gan ma sinh vien moi cho thuc the dang ky nay.
        this.studentId = newStudentId;
    }

    /**
     * Tra ve ho ten sinh vien.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Cap nhat ho ten sinh vien.
     */
    public void setStudentName(String newStudentName) {
        // Gan ho ten sinh vien moi cho thuc the dang ky nay.
        this.studentName = newStudentName;
    }

    /**
     * Tra ve hoc ky dang ky.
     */
    public String getSemester() {
        return this.semester;
    }

    /**
     * Cap nhat hoc ky dang ky.
     */
    public void setSemester(String newSemester) {
        // Gan hoc ky moi cho thuc the dang ky nay.
        this.semester = newSemester;
    }

    /**
     * Tra ve enum khoa hoc da dang ky.
     */
    public CourseName getCourseName() {
        return this.courseName;
    }

    /**
     * Cap nhat enum khoa hoc da dang ky.
     */
    public void setCourseName(CourseName newCourseName) {
        // Gan gia tri enum khoa hoc moi cho thuc the dang ky nay.
        this.courseName = newCourseName;
    }
}
