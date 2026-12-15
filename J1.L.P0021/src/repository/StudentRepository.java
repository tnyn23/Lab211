package repository;

import dto.StudentRequestDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import model.Student;

public class StudentRepository implements IStudentRepository {

    // TreeMap tra cuu theo Id khong phan biet hoa thuong giong bai Worker
    private final Map<String, Student> studentMap =
            new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    // Khoi tao kho luu tru StudentRepository
    public StudentRepository() {
    }

    // Tao Student tu DTO va luu vao studentMap
    @Override
    public void save(StudentRequestDTO dto) {
        Student student = new Student(
                dto.getId(),
                dto.getName(),
                dto.getSemester(),
                dto.getCourse()
        );

        this.studentMap.put(student.getId(), student);
    }

    // Tim Student theo ma Id
    @Override
    public Student findById(String studentId) {
        return this.studentMap.get(studentId);
    }

    // Kiem tra ma Id sinh vien da ton tai trong studentMap hay chua
    @Override
    public boolean existsById(String studentId) {
        return this.studentMap.containsKey(studentId);
    }

    // Xoa Student khoi studentMap theo ma Id
    @Override
    public void deleteById(String studentId) {
        this.studentMap.remove(studentId);
    }

    // Kiem tra studentMap co dang rong khong
    @Override
    public boolean isEmpty() {
        return this.studentMap.isEmpty();
    }

    // Tra ve so luong sinh vien dang luu trong studentMap
    @Override
    public int count() {
        return this.studentMap.size();
    }

    // Dung interface List de chua va tra ve danh sach Student
    @Override
    public List<Student> findAll() {
        List<Student> studentList = new ArrayList<>(this.studentMap.values());

        return studentList;
    }
}
