package repository;

import java.util.List;
import model.Student;

public interface IStudentRepository {

    // Luu ho so sinh vien vao kho du lieu
    void save(Student student);

    // Tim sinh vien theo ma Id khong phan biet hoa thuong
    Student findById(String studentId);

    // Xoa sinh vien theo ma Id
    void deleteById(String studentId);

    // Kiem tra kho du lieu co dang trong khong
    boolean isEmpty();

    // Dem tong so sinh vien hien co trong kho
    int count();

    // Lay danh sach tat ca sinh vien trong kho
    List<Student> findAll();
}
