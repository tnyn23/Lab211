package repository;

import constants.CourseName;
import java.util.List;
import model.Student;

public interface IStudentRepository {

    /**
     * Them mot thuc the dang ky sinh vien vao kho luu tru.
     */
    void addStudent(Student targetStudent);

    /**
     * Tra ve ban sao bao ve cua tat ca ban ghi dang ky da luu.
     */
    List<Student> findAllStudentList();

    /**
     * Tra ve tat ca ban ghi khop ma sinh vien khong phan biet hoa thuong.
     */
    List<Student> findStudentListById(String targetStudentId);

    /**
     * Tim mot ban ghi dang ky khop bo ba (studentId, semester, courseName).
     */
    Student findEnrollment(
            String targetStudentId,
            String targetSemester,
            CourseName targetCourseName);

    /**
     * Xoa doi tuong dang ky sinh vien da chi dinh khoi kho luu tru.
     */
    boolean removeStudent(Student targetStudent);

    /**
     * Tra ve tong so ban ghi dang ky dang luu tru.
     */
    int countStudentList();
}
