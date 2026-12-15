package dto;

import constants.CourseType;

public class StudentRequestDTO {

    private String id = "";
    private String name = "";
    private String semester = "";
    private CourseType course = CourseType.JAVA;
    private String action = "";
    private String keyword = "";

    // Khoi tao StudentRequestDTO rong
    public StudentRequestDTO() {
    }

    // Lay ma Id sinh vien
    public String getId() {
        return this.id;
    }

    // Gan ma Id sinh vien
    public void setId(String newId) {
        this.id = newId;
    }

    // Lay ho ten sinh vien
    public String getName() {
        return this.name;
    }

    // Gan ho ten sinh vien
    public void setName(String newName) {
        this.name = newName;
    }

    // Lay hoc ky
    public String getSemester() {
        return this.semester;
    }

    // Gan hoc ky
    public void setSemester(String newSemester) {
        this.semester = newSemester;
    }

    // Lay mon hoc
    public CourseType getCourse() {
        return this.course;
    }

    // Gan mon hoc
    public void setCourse(CourseType newCourse) {
        this.course = newCourse;
    }

    // Lay thao tac U (Update) hoac D (Delete)
    public String getAction() {
        return this.action;
    }

    // Gan thao tac U (Update) hoac D (Delete)
    public void setAction(String newAction) {
        this.action = newAction;
    }

    // Lay tu khoa tim kiem ten sinh vien
    public String getKeyword() {
        return this.keyword;
    }

    // Gan tu khoa tim kiem ten sinh vien
    public void setKeyword(String newKeyword) {
        this.keyword = newKeyword;
    }
}
