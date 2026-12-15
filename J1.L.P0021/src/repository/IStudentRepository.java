package repository;

import dto.StudentRequestDTO;
import java.util.List;
import model.Student;

public interface IStudentRepository {

    // Tao Student tu DTO va luu vao kho du lieu
    void save(StudentRequestDTO dto);

    // Tim sinh vien theo ma Id khong phan biet hoa thuong
    Student findById(String studentId);

    // Kiem tra ma Id sinh vien da ton tai trong kho hay chua
    boolean existsById(String studentId);

    // Xoa sinh vien theo ma Id
    void deleteById(String studentId);

    // Kiem tra kho du lieu co dang trong khong
    boolean isEmpty();

    // Dem tong so sinh vien hien co trong kho
    int count();

    // Lay danh sach tat ca sinh vien trong kho
    List<Student> findAll();
}
