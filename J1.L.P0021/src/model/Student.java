package model;

import constants.CourseName;

public class Student {

    private String studentId = "";
    private String studentName = "";
    private String semester = "";
    private CourseName courseName = CourseName.JAVA;

    /**
     * Constructs a Student enrollment record with Id, name, semester, and course.
     */
    public Student(
            String newStudentId,
            String newStudentName,
            String newSemester,
            CourseName newCourseName) {
        // Initialize student entity fields from validated values.
        this.studentId = newStudentId;
        this.studentName = newStudentName;
        this.semester = newSemester;
        this.courseName = newCourseName;
    }

    /**
     * Returns the student Id.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Updates the student Id.
     */
    public void setStudentId(String newStudentId) {
        // Assign new student Id to this enrollment entity.
        this.studentId = newStudentId;
    }

    /**
     * Returns the student full name.
     */
    public String getStudentName() {
        return this.studentName;
    }

    /**
     * Updates the student full name.
     */
    public void setStudentName(String newStudentName) {
        // Assign new student name to this enrollment entity.
        this.studentName = newStudentName;
    }

    /**
     * Returns the enrollment semester.
     */
    public String getSemester() {
        return this.semester;
    }

    /**
     * Updates the enrollment semester.
     */
    public void setSemester(String newSemester) {
        // Assign new semester value to this enrollment entity.
        this.semester = newSemester;
    }

    /**
     * Returns the enrolled course enum.
     */
    public CourseName getCourseName() {
        return this.courseName;
    }

    /**
     * Updates the enrolled course enum.
     */
    public void setCourseName(CourseName newCourseName) {
        // Assign new course enum value to this enrollment entity.
        this.courseName = newCourseName;
    }
}
