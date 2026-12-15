package model;

import constants.CourseType;

public class StudentCourse {

    private final String semester;
    private final CourseType course;

    // Khoi tao mot ban ghi dang ky hoc ky va mon hoc cua sinh vien
    public StudentCourse(String newSemester, CourseType newCourse) {
        this.semester = newSemester;
        this.course = newCourse;
    }

    // Lay ten hoc ky
    public String getSemester() {
        return this.semester;
    }

    // Lay loai mon hoc
    public CourseType getCourse() {
        return this.course;
    }
}
