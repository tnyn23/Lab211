package service;

import constants.Constants;
import constants.CourseName;
import constants.Message;
import dto.StudentReportResponseDTO;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import dto.StudentUpdateRequestDTO;
import exception.InvalidInputException;
import exception.StudentBusinessException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import model.Student;
import repository.IStudentRepository;
import utils.Validation;

public class StudentService implements IStudentService {

    private final IStudentRepository studentRepository;

    /**
     * Khoi tao StudentService voi phu thuoc repository.
     */
    public StudentService(IStudentRepository newStudentRepository) {
        // Luu repository duoc tiem vao de luu tru ban ghi sinh vien.
        this.studentRepository = newStudentRepository;
    }

    /**
     * Kiem tra rang buoc nghiep vu va tao ban ghi dang ky sinh vien moi.
     */
    @Override
    public StudentResponseDTO createStudent(
            StudentRequestDTO requestDTO) throws StudentBusinessException {
        String validId = "";
        String validName = "";
        String validSemester = "";
        String canonicalId = "";
        String canonicalName = "";
        CourseName targetCourse = null;
        List<Student> existingList = null;
        Student duplicateStudent = null;
        Student createdStudent = null;

        // Kiem tra chong truong hop RequestDTO bi null.
        if (requestDTO == null) {
            throw new StudentBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Kiem tra lai cac truong dau vao tai tang nghiep vu.
        try {
            validId = Validation.validateStudentId(requestDTO.getStudentId());
            validName = Validation.validateStudentName(requestDTO.getStudentName());
            validSemester = Validation.validateSemester(requestDTO.getSemester());
        } catch (InvalidInputException ex) {
            throw new StudentBusinessException(ex.getMessage());
        }

        targetCourse = requestDTO.getCourseName();

        // Dam bao enum khoa hoc hop le da duoc cung cap.
        if (targetCourse == null) {
            throw new StudentBusinessException(Message.ERROR_COURSE_RANGE);
        }

        canonicalId = validId;
        canonicalName = validName;
        existingList = this.studentRepository.findStudentListById(validId);

        // Dam bao ten sinh vien nhat quan voi ma sinh vien da ton tai.
        if (!existingList.isEmpty()) {
            canonicalId = existingList.get(0).getStudentId();
            canonicalName = existingList.get(0).getStudentName();

            if (!canonicalName.equalsIgnoreCase(validName)) {
                throw new StudentBusinessException(Message.ERROR_ID_NAME_CONFLICT);
            }
        }

        // Ngan trung khoa ket hop (studentId, semester, courseName).
        duplicateStudent = this.studentRepository.findEnrollment(
                canonicalId,
                validSemester,
                targetCourse);
        if (duplicateStudent != null) {
            throw new StudentBusinessException(Message.ERROR_DUPLICATE_ENROLLMENT);
        }

        // Luu ban ghi dang ky va anh xa thuc the sang response DTO.
        createdStudent = new Student(canonicalId, canonicalName, validSemester, targetCourse);
        this.studentRepository.addStudent(createdStudent);

        return mapToResponseDTO(createdStudent);
    }

    /**
     * Tim ban ghi khop tu khoa ten va sap xep ban sao tang dan theo ten.
     */
    @Override
    public List<StudentResponseDTO> findAndSortStudentList(StudentRequestDTO requestDTO) {
        String rawKeyword = "";
        String lowerKeyword = "";
        List<Student> allStudentList = this.studentRepository.findAllStudentList();
        List<Student> matchedStudentList = new ArrayList<>();
        List<StudentResponseDTO> responseList = new ArrayList<>();

        // Trich xuat an toan tu khoa tim kiem tuy chon.
        if ((requestDTO != null) && (requestDTO.getSearchKeyword() != null)) {
            rawKeyword = requestDTO.getSearchKeyword().trim();
            lowerKeyword = rawKeyword.toLowerCase();
        }

        // Loc ban ghi theo ten sinh vien khong phan biet hoa thuong.
        for (Student currentStudent : allStudentList) {
            if (lowerKeyword.isEmpty()
                    || currentStudent.getStudentName().toLowerCase().contains(lowerKeyword)) {
                matchedStudentList.add(currentStudent);
            }
        }

        // Chi sap xep ban sao da loc de khong thay doi thu tu goc trong kho.
        matchedStudentList.sort(
                Comparator.comparing(
                        (Student s) -> s.getStudentName().toLowerCase())
                        .thenComparing((Student s) -> s.getStudentId().toLowerCase())
                        .thenComparing((Student s) -> s.getSemester().toLowerCase()));

        // Chuyen cac thuc the da sap xep sang danh sach response DTO.
        for (Student currentStudent : matchedStudentList) {
            responseList.add(mapToResponseDTO(currentStudent));
        }

        return responseList;
    }

    /**
     * Thuc thi thao tac cap nhat hoac xoa tren ban ghi sinh vien da xac dinh.
     */
    @Override
    public StudentResponseDTO processUpdateOrDelete(
            StudentUpdateRequestDTO requestDTO) throws StudentBusinessException {
        String validId = "";
        String actionType = "";
        List<Student> matchedList = null;
        Student targetStudent = null;

        // Kiem tra chong truong hop du lieu yeu cau bi thieu.
        if (requestDTO == null) {
            throw new StudentBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Kiem tra ma sinh vien muc tieu va ma thao tac.
        try {
            validId = Validation.validateStudentId(requestDTO.getStudentId());
            actionType = Validation.validateActionChoice(requestDTO.getActionType());
        } catch (InvalidInputException ex) {
            throw new StudentBusinessException(ex.getMessage());
        }

        matchedList = this.studentRepository.findStudentListById(validId);

        // Tu choi neu ma sinh vien khong ton tai trong kho du lieu.
        if (matchedList.isEmpty()) {
            throw new StudentBusinessException(Message.ERROR_STUDENT_NOT_FOUND);
        }

        targetStudent = resolveTargetEnrollment(
                validId,
                requestDTO.getTargetSemester(),
                requestDTO.getTargetCourseName(),
                matchedList);

        // Dieu huong sang luong xoa hoac cap nhat theo ma thao tac hop le.
        if (actionType.equals(Constants.ACTION_DELETE)) {
            this.studentRepository.removeStudent(targetStudent);
            return mapToResponseDTO(targetStudent);
        }

        return applyEnrollmentUpdate(targetStudent, matchedList, requestDTO);
    }

    /**
     * Tong hop tong so khoa hoc nhom theo cap (studentId, courseName).
     */
    @Override
    public List<StudentReportResponseDTO> generateReportList() {
        List<Student> allStudentList = this.studentRepository.findAllStudentList();
        Map<String, Integer> countMap = new LinkedHashMap<>();
        Map<String, Student> sampleStudentMap = new LinkedHashMap<>();
        List<StudentReportResponseDTO> reportList = new ArrayList<>();
        String groupKey = "";
        int currentCount = 0;
        Student sampleStudent = null;

        // Dem so lan dang ky cho moi cap (studentId, courseName) duy nhat.
        for (Student currentStudent : allStudentList) {
            groupKey = buildReportGroupKey(currentStudent);
            currentCount = countMap.getOrDefault(groupKey, 0);
            countMap.put(groupKey, currentCount + 1);

            if (!sampleStudentMap.containsKey(groupKey)) {
                sampleStudentMap.put(groupKey, currentStudent);
            }
        }

        // Anh xa ket qua tong hop sang danh sach DTO bao cao.
        for (Map.Entry<String, Integer> currentEntry : countMap.entrySet()) {
            sampleStudent = sampleStudentMap.get(currentEntry.getKey());
            reportList.add(new StudentReportResponseDTO(
                    sampleStudent.getStudentName(),
                    sampleStudent.getCourseName().getCourseLabel(),
                    currentEntry.getValue()));
        }

        return reportList;
    }

    /**
     * Xac dinh mot ban ghi dang ky theo khoa ket hop hoac ma sinh vien duy nhat.
     */
    private Student resolveTargetEnrollment(
            String studentId,
            String targetSemester,
            CourseName targetCourseName,
            List<Student> matchedList) throws StudentBusinessException {
        boolean hasSemester = (targetSemester != null) && !targetSemester.trim().isEmpty();
        boolean hasCourse = (targetCourseName != null);
        Student resolvedStudent = null;

        // Tra cuu chinh xac ban ghi khi khoa ket hop duoc cung cap day du.
        if (hasSemester && hasCourse) {
            resolvedStudent = this.studentRepository.findEnrollment(
                    studentId,
                    targetSemester.trim(),
                    targetCourseName);
            if (resolvedStudent == null) {
                throw new StudentBusinessException(Message.ERROR_ENROLLMENT_NOT_FOUND);
            }
            return resolvedStudent;
        }

        // Tu dong chon khi sinh vien chi co mot ban ghi va khong truyen khoa.
        if ((matchedList.size() == 1) && !hasSemester && !hasCourse) {
            return matchedList.get(0);
        }

        // Yeu cau nhap du hoc ky va khoa hoc khi sinh vien co nhieu ban ghi.
        throw new StudentBusinessException(Message.ERROR_MULTIPLE_RECORDS_SPECIFY_KEY);
    }

    /**
     * Kiem tra du lieu cap nhat, tranh trung khoa ket hop va ap dung thay doi.
     */
    private StudentResponseDTO applyEnrollmentUpdate(
            Student targetStudent,
            List<Student> studentRecordList,
            StudentUpdateRequestDTO requestDTO) throws StudentBusinessException {
        String validNewName = "";
        String validNewSemester = "";
        CourseName newCourse = requestDTO.getUpdatedCourseName();

        // Kiem tra ten sinh vien va hoc ky thay the.
        try {
            validNewName = Validation.validateStudentName(
                    requestDTO.getUpdatedStudentName());
            validNewSemester = Validation.validateSemester(
                    requestDTO.getUpdatedSemester());
        } catch (InvalidInputException ex) {
            throw new StudentBusinessException(ex.getMessage());
        }

        // Dam bao khoa hoc thay the da duoc chi dinh.
        if (newCourse == null) {
            throw new StudentBusinessException(Message.ERROR_COURSE_RANGE);
        }

        // Ngan trung lap voi ban ghi dang ky khac cua cung sinh vien.
        for (Student candidateStudent : studentRecordList) {
            if ((candidateStudent != targetStudent)
                    && candidateStudent.getSemester().equalsIgnoreCase(validNewSemester)
                    && (candidateStudent.getCourseName() == newCourse)) {
                throw new StudentBusinessException(Message.ERROR_DUPLICATE_ENROLLMENT);
            }
        }

        // Ap dung hoc ky va khoa hoc moi cho ban ghi muc tieu.
        targetStudent.setSemester(validNewSemester);
        targetStudent.setCourseName(newCourse);

        // Dong bo ten sinh vien tren tat ca ban ghi cua cung ma sinh vien.
        for (Student siblingStudent : studentRecordList) {
            siblingStudent.setStudentName(validNewName);
        }

        return mapToResponseDTO(targetStudent);
    }

    /**
     * Tao khoa nhom bao cao ket hop bang StringBuilder.
     */
    private String buildReportGroupKey(Student targetStudent) {
        StringBuilder keyBuilder = new StringBuilder();

        // Ghep ma sinh vien chuan hoa va ten enum khoa hoc de tranh trung.
        keyBuilder.append(targetStudent.getStudentId().toLowerCase());
        keyBuilder.append(Constants.REPORT_KEY_DELIMITER);
        keyBuilder.append(targetStudent.getCourseName().name());

        return keyBuilder.toString();
    }

    /**
     * Chuyen thuc the Student sang StudentResponseDTO bat bien.
     */
    private StudentResponseDTO mapToResponseDTO(Student targetStudent) {
        return new StudentResponseDTO(
                targetStudent.getStudentId(),
                targetStudent.getStudentName(),
                targetStudent.getSemester(),
                targetStudent.getCourseName().getCourseLabel());
    }
}
