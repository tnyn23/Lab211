package repository;

import constants.CourseName;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentRepository implements IStudentRepository {

    private final List<Student> studentList;

    /**
     * Khoi tao StudentRepository luu tru trong bo nho bang ArrayList.
     */
    public StudentRepository() {
        // Khoi tao danh sach luu cac ban ghi dang ky sinh vien.
        this.studentList = new ArrayList<>();
    }

    /**
     * Luu mot thuc the dang ky sinh vien khac null.
     */
    @Override
    public void addStudent(Student targetStudent) {
        // Them ban ghi dang ky hop le vao danh sach.
        if (targetStudent != null) {
            this.studentList.add(targetStudent);
        }
    }

    /**
     * Tra ve ban sao bao ve cua tat ca ban ghi dang ky da luu.
     */
    @Override
    public List<Student> findAllStudentList() {
        // Tra ve ban sao nong de ben goi sap xep khong doi du lieu goc.
        return new ArrayList<>(this.studentList);
    }

    /**
     * Tra ve tat ca ban ghi khop ma sinh vien khong phan biet hoa thuong.
     */
    @Override
    public List<Student> findStudentListById(String targetStudentId) {
        List<Student> matchedList = new ArrayList<>();

        // Tra ve danh sach rong khi ma sinh vien can tim la null.
        if (targetStudentId == null) {
            return matchedList;
        }

        // Thu thap tat ca ban ghi dang ky thuoc ma sinh vien muc tieu.
        for (Student currentStudent : this.studentList) {
            if (currentStudent.getStudentId().equalsIgnoreCase(targetStudentId)) {
                matchedList.add(currentStudent);
            }
        }

        return matchedList;
    }

    /**
     * Tim ban ghi dang ky khop chinh xac (studentId, semester, courseName).
     */
    @Override
    public Student findEnrollment(
            String targetStudentId,
            String targetSemester,
            CourseName targetCourseName) {
        Student matchedStudent = null;

        // Kiem tra chong thieu thanh phan cua khoa ket hop.
        if ((targetStudentId == null)
                || (targetSemester == null)
                || (targetCourseName == null)) {
            return null;
        }

        // Duyet danh sach de tim ban ghi khop du ba thanh phan khoa.
        for (Student currentStudent : this.studentList) {
            if (currentStudent.getStudentId().equalsIgnoreCase(targetStudentId)
                    && currentStudent.getSemester().equalsIgnoreCase(targetSemester)
                    && (currentStudent.getCourseName() == targetCourseName)) {
                matchedStudent = currentStudent;
                break;
            }
        }

        return matchedStudent;
    }

    /**
     * Xoa doi tuong dang ky sinh vien da chi dinh khoi kho luu tru.
     */
    @Override
    public boolean removeStudent(Student targetStudent) {
        // Kiem tra chong tham so can xoa bi null.
        if (targetStudent == null) {
            return false;
        }

        return this.studentList.remove(targetStudent);
    }

    /**
     * Tra ve so luong ban ghi dang ky hien dang luu tru.
     */
    @Override
    public int countStudentList() {
        return this.studentList.size();
    }
}
