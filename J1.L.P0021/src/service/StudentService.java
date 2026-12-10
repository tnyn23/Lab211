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

    // Bao loi ngay neu kho du lieu dang trong
    public void checkEmpty() throws Exception {
        // Kiem tra trang thai rong cua repository
        if (this.studentRepository.isEmpty()) {
            throw new Exception(Message.EMPTY_DATABASE);
        }
    }

    // Bao loi ngay neu ma Id sinh vien khong ton tai
    public void checkExists(String studentId) throws Exception {
        // Kiem tra su ton tai cua ma Id trong repository
        if (!this.studentRepository.exists(studentId)) {
            throw new Exception(Message.STUDENT_NOT_FOUND);
        }
    }

    // Bao loi ngay sau khi nhap Name neu trung Id nhung lech ten cu
    public void checkIdMatchesName(StudentRequestDTO dto) throws Exception {
        Student existing = this.studentRepository.findById(dto.getId());

        // Neu Id da ton tai ma ten khac ho so cu thi chan ngay lap tuc
        if ((existing != null) && !existing.getName().equalsIgnoreCase(dto.getName())) {
            throw new Exception(Message.DUPLICATE_ID);
        }
    }

    // Tao sinh vien hoac them mon moi, tra ve true khi du moc hoi Y/N
    public boolean createStudent(StudentRequestDTO dto) throws Exception {
        Student student = this.studentRepository.findById(dto.getId());

        // Day DTO sang Repo tao moi neu chua co, nguoc lai them mon vao ho so cu
        if (student == null) {
            this.studentRepository.save(dto);
        } else {
            // Kiem tra khong trung ten va khong trung cap (Semester, Course)
            this.checkIdMatchesName(dto);
            this.checkDuplicateCourse(student, dto);
            student.addCourse(new StudentCourse(dto.getSemester(), dto.getCourse()));
        }

        return (this.studentRepository.count() >= Constants.MIN_CREATE_COUNT);
    }

    // Xu ly Update (cap nhat ten va them course moi) hoac Delete theo Id
    public void updateOrDelete(StudentRequestDTO dto) throws Exception {
        Student student = null;

        this.checkEmpty();
        student = this.studentRepository.findById(dto.getId());

        // Bao loi neu khong tim thay sinh vien theo Id
        if (student == null) {
            throw new Exception(Message.STUDENT_NOT_FOUND);
        }

        // Thuc hien xoa hoac cap nhat ten kem them mon hoc moi
        if (Constants.ACTION_DELETE.equals(dto.getAction())) {
            this.studentRepository.deleteById(dto.getId());
        } else {
            // Kiem tra trung mon truoc khi doi ten va them course moi
            this.checkDuplicateCourse(student, dto);
            student.setName(dto.getName());
            student.addCourse(new StudentCourse(dto.getSemester(), dto.getCourse()));
        }
    }

    // Tim kiem gan dung theo ten va sap xep tang dan theo ten sinh vien
    public List<StudentResponseDTO> findAndSort(StudentRequestDTO dto)
            throws Exception {
        List<Student> matchedList = new ArrayList<>();
        List<StudentResponseDTO> resultList = new ArrayList<>();
        String searchKey = dto.getKeyword().toLowerCase(Locale.ROOT);

        this.checkEmpty();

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
                        courseItem.getCourse().getDisplayName()
                ));
            }
        }

        return resultList;
    }

    // Thong ke tong so lan hoc tung mon cua moi sinh vien
    public List<StudentResponseDTO> getReportList() throws Exception {
        List<StudentResponseDTO> resultList = new ArrayList<>();

        this.checkEmpty();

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
                        entry.getKey().getDisplayName(),
                        String.valueOf(entry.getValue())
                ));
            }
        }

        return resultList;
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
