package service;

import constants.Constants;
import constants.CourseType;
import constants.Message;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import model.Student;
import model.StudentCourse;
import repository.IStudentRepository;
import repository.StudentRepository;

public class StudentService {

    // Phu thuoc vao interface IStudentRepository (D trong SOLID)
    private final IStudentRepository studentRepository;

    // Khoi tao StudentService voi StudentRepository mac dinh
    public StudentService() {
        this.studentRepository = new StudentRepository();
    }

    // Kiem tra ton tai qua Repository va chi tao moi sinh vien
    public boolean createStudent(StudentRequestDTO dto) throws Exception {
        // Bao loi neu ma Id sinh vien da ton tai trong kho du lieu
        if (this.studentRepository.existsById(dto.getId())) {
            throw new Exception(Message.DUPLICATE_ID);
        }

        this.studentRepository.save(dto);

        return (this.studentRepository.count() >= Constants.MIN_CREATE_COUNT);
    }

    // Cap nhat ten va them mon hoc moi cho sinh vien da ton tai
    public void updateStudent(StudentRequestDTO dto) throws Exception {
        Student student = null;

        // Bao loi neu kho du lieu dang trong
        if (this.studentRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        // Bao loi neu sinh vien khong ton tai theo Id trong kho
        if (!this.studentRepository.existsById(dto.getId())) {
            throw new Exception(Message.STUDENT_NOT_FOUND);
        }

        student = this.studentRepository.findById(dto.getId());
        this.checkDuplicateCourse(student, dto);
        student.setName(dto.getName());
        student.addCourse(new StudentCourse(dto.getSemester(), dto.getCourse()));
    }

    // Xoa sinh vien theo ma Id qua Repository
    public void deleteStudent(StudentRequestDTO dto) throws Exception {
        // Bao loi neu kho du lieu dang trong
        if (this.studentRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        // Bao loi neu sinh vien khong ton tai theo Id trong kho
        if (!this.studentRepository.existsById(dto.getId())) {
            throw new Exception(Message.STUDENT_NOT_FOUND);
        }

        this.studentRepository.deleteById(dto.getId());
    }

    // Tim kiem gan dung theo ten va sap xep tang dan theo ten sinh vien
    public List<StudentResponseDTO> findAndSort(StudentRequestDTO dto)
            throws Exception {
        List<Student> matchedList = new ArrayList<>();
        List<StudentResponseDTO> resultList = new ArrayList<>();
        String searchKey = dto.getKeyword().toLowerCase(Locale.ROOT);

        // Bao loi neu kho du lieu dang trong
        if (this.studentRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        // Loc cac sinh vien co ten chua tu khoa tim kiem
        for (Student item : this.studentRepository.findAll()) {
            String lowerName = item.getName().toLowerCase(Locale.ROOT);

            // Them vao danh sach khop khi ten chua tu khoa
            if (lowerName.contains(searchKey)) {
                matchedList.add(item);
            }
        }

        // Bao loi neu khong co sinh vien nao khop tu khoa
        if (matchedList.isEmpty()) {
            throw new Exception(Message.STUDENT_NOT_FOUND);
        }

        matchedList.sort(
                Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER)
        );

        // Chuyen tung mon hoc cua sinh vien tim duoc sang ResponseDTO
        for (Student student : matchedList) {

            // Lap qua danh sach mon da dang ky cua sinh vien hien tai
            for (StudentCourse courseItem : student.getCourseList()) {
                resultList.add(new StudentResponseDTO(
                        student.getName(),
                        courseItem.getSemester(),
                        this.formatCourseName(courseItem.getCourse())
                ));
            }
        }

        return resultList;
    }

    // Thong ke tong so lan hoc tung mon cua moi sinh vien
    public List<StudentResponseDTO> getReportList() throws Exception {
        List<StudentResponseDTO> resultList = new ArrayList<>();

        // Bao loi neu kho du lieu dang trong
        if (this.studentRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }

        // Dem so lan hoc moi CourseType tren tung sinh vien bang EnumMap
        for (Student student : this.studentRepository.findAll()) {
            Map<CourseType, Integer> countMap = new EnumMap<>(CourseType.class);

            // Cong don so lan xuat hien cua tung mon hoc qua cac hoc ky
            for (StudentCourse item : student.getCourseList()) {
                CourseType type = item.getCourse();
                int nextCount = (countMap.getOrDefault(type, 0) + 1);

                countMap.put(type, nextCount);
            }

            // Chuyen ket qua gom nhom trong countMap sang ResponseDTO
            for (Map.Entry<CourseType, Integer> entry : countMap.entrySet()) {
                resultList.add(new StudentResponseDTO(
                        student.getName(),
                        this.formatCourseName(entry.getKey()),
                        String.valueOf(entry.getValue())
                ));
            }
        }

        return resultList;
    }

    // Chuyen hang so CourseType sang ten mon hoc chuan de hien thi
    private String formatCourseName(CourseType courseType) {
        // Anh xa tung gia tri enum CourseType ve chuoi hien thi tu Constants
        switch (courseType) {
            case JAVA:
                return Constants.COURSE_JAVA;

            case DOT_NET:
                return Constants.COURSE_DOT_NET;

            case C_CPP:
                return Constants.COURSE_CPP;

            default:
                return "";
        }
    }

    // Chan viec dang ky trung cung mot mon trong cung mot hoc ky
    private void checkDuplicateCourse(Student student, StudentRequestDTO dto)
            throws Exception {
        // Duyet danh sach mon da hoc cua sinh vien
        for (StudentCourse item : student.getCourseList()) {
            boolean sameSemester = item.getSemester().equalsIgnoreCase(
                    dto.getSemester()
            );
            boolean sameCourse = (item.getCourse() == dto.getCourse());

            // Bao loi neu trung ca hoc ky lan mon hoc
            if (sameSemester && sameCourse) {
                throw new Exception(Message.DUPLICATE_COURSE);
            }
        }
    }
}
