package model;

import constants.CourseType;
import java.util.ArrayList;
import java.util.List;

public class Student {

    private final String id;
    private String name = "";
    private final List<StudentCourse> courseList = new ArrayList<>();

    // Khoi tao Student va ghi nhan mon hoc dau tien vao courseList
    public Student(
            String newId,
            String newName,
            String newSemester,
            CourseType newCourse
    ) {
        this.id = newId;
        this.name = newName;
        this.courseList.add(new StudentCourse(newSemester, newCourse));
    }

    // Lay ma Id sinh vien
    public String getId() {
        return this.id;
    }

    // Lay ho ten sinh vien
    public String getName() {
        return this.name;
    }

    // Cap nhat ho ten sinh vien khi Update
    public void setName(String newName) {
        this.name = newName;
    }

    // Lay ban sao danh sach cac mon hoc da dang ky
    public List<StudentCourse> getCourseList() {
        List<StudentCourse> copyCourseList = new ArrayList<>(this.courseList);

        return copyCourseList;
    }

    // Them mot mon hoc moi vao ho so sinh vien
    public void addCourse(StudentCourse newCourse) {
        this.courseList.add(newCourse);
    }
}
