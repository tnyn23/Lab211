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
     * Constructs StudentService with its repository dependency.
     */
    public StudentService(IStudentRepository newStudentRepository) {
        // Store injected repository for student enrollment persistence.
        this.studentRepository = newStudentRepository;
    }

    /**
     * Validates business invariants and creates a new student enrollment record.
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

        // Guard against null request DTO.
        if (requestDTO == null) {
            throw new StudentBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Re-validate fields at the business boundary.
        try {
            validId = Validation.validateStudentId(requestDTO.getStudentId());
            validName = Validation.validateStudentName(requestDTO.getStudentName());
            validSemester = Validation.validateSemester(requestDTO.getSemester());
        } catch (InvalidInputException ex) {
            throw new StudentBusinessException(ex.getMessage());
        }

        targetCourse = requestDTO.getCourseName();

        // Ensure a valid course enum was supplied.
        if (targetCourse == null) {
            throw new StudentBusinessException(Message.ERROR_COURSE_RANGE);
        }

        canonicalId = validId;
        canonicalName = validName;
        existingList = this.studentRepository.findStudentListById(validId);

        // Enforce consistent student name for an existing student Id.
        if (!existingList.isEmpty()) {
            canonicalId = existingList.get(0).getStudentId();
            canonicalName = existingList.get(0).getStudentName();

            if (!canonicalName.equalsIgnoreCase(validName)) {
                throw new StudentBusinessException(Message.ERROR_ID_NAME_CONFLICT);
            }
        }

        // Prevent duplicate composite key (studentId, semester, courseName).
        duplicateStudent = this.studentRepository.findEnrollment(
                canonicalId,
                validSemester,
                targetCourse);
        if (duplicateStudent != null) {
            throw new StudentBusinessException(Message.ERROR_DUPLICATE_ENROLLMENT);
        }

        // Persist enrollment and map entity to response DTO.
        createdStudent = new Student(canonicalId, canonicalName, validSemester, targetCourse);
        this.studentRepository.addStudent(createdStudent);

        return mapToResponseDTO(createdStudent);
    }

    /**
     * Finds enrollments matching the name keyword and sorts a copy ascending by name.
     */
    @Override
    public List<StudentResponseDTO> findAndSortStudentList(StudentRequestDTO requestDTO) {
        String rawKeyword = "";
        String lowerKeyword = "";
        List<Student> allStudentList = this.studentRepository.findAllStudentList();
        List<Student> matchedStudentList = new ArrayList<>();
        List<StudentResponseDTO> responseList = new ArrayList<>();

        // Extract optional search keyword safely.
        if ((requestDTO != null) && (requestDTO.getSearchKeyword() != null)) {
            rawKeyword = requestDTO.getSearchKeyword().trim();
            lowerKeyword = rawKeyword.toLowerCase();
        }

        // Filter enrollments by case-insensitive partial match on student name.
        for (Student currentStudent : allStudentList) {
            if (lowerKeyword.isEmpty()
                    || currentStudent.getStudentName().toLowerCase().contains(lowerKeyword)) {
                matchedStudentList.add(currentStudent);
            }
        }

        // Sort only the filtered copy without mutating repository storage order.
        matchedStudentList.sort(
                Comparator.comparing(
                        (Student s) -> s.getStudentName().toLowerCase())
                        .thenComparing((Student s) -> s.getStudentId().toLowerCase())
                        .thenComparing((Student s) -> s.getSemester().toLowerCase()));

        // Convert sorted entities into response DTO list.
        for (Student currentStudent : matchedStudentList) {
            responseList.add(mapToResponseDTO(currentStudent));
        }

        return responseList;
    }

    /**
     * Executes an update or delete operation on the resolved student enrollment.
     */
    @Override
    public StudentResponseDTO processUpdateOrDelete(
            StudentUpdateRequestDTO requestDTO) throws StudentBusinessException {
        String validId = "";
        String actionType = "";
        List<Student> matchedList = null;
        Student targetStudent = null;

        // Guard against missing request payload.
        if (requestDTO == null) {
            throw new StudentBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Validate target student Id and action code.
        try {
            validId = Validation.validateStudentId(requestDTO.getStudentId());
            actionType = Validation.validateActionChoice(requestDTO.getActionType());
        } catch (InvalidInputException ex) {
            throw new StudentBusinessException(ex.getMessage());
        }

        matchedList = this.studentRepository.findStudentListById(validId);

        // Reject when student Id does not exist in storage.
        if (matchedList.isEmpty()) {
            throw new StudentBusinessException(Message.ERROR_STUDENT_NOT_FOUND);
        }

        targetStudent = resolveTargetEnrollment(
                validId,
                requestDTO.getTargetSemester(),
                requestDTO.getTargetCourseName(),
                matchedList);

        // Route to delete or update logic based on validated action code.
        if (actionType.equals(Constants.ACTION_DELETE)) {
            this.studentRepository.removeStudent(targetStudent);
            return mapToResponseDTO(targetStudent);
        }

        return applyEnrollmentUpdate(targetStudent, matchedList, requestDTO);
    }

    /**
     * Aggregates total course counts grouped by (studentId, courseName).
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

        // Count enrollments per unique (studentId, courseName) pair.
        for (Student currentStudent : allStudentList) {
            groupKey = buildReportGroupKey(currentStudent);
            currentCount = countMap.getOrDefault(groupKey, 0);
            countMap.put(groupKey, currentCount + 1);

            if (!sampleStudentMap.containsKey(groupKey)) {
                sampleStudentMap.put(groupKey, currentStudent);
            }
        }

        // Map aggregated totals into report response DTOs.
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
     * Resolves a single enrollment either by composite key or unique student Id.
     */
    private Student resolveTargetEnrollment(
            String studentId,
            String targetSemester,
            CourseName targetCourseName,
            List<Student> matchedList) throws StudentBusinessException {
        boolean hasSemester = (targetSemester != null) && !targetSemester.trim().isEmpty();
        boolean hasCourse = (targetCourseName != null);
        Student resolvedStudent = null;

        // Look up exact enrollment when full composite key is provided.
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

        // Auto-resolve when student has only one enrollment and no key conflict.
        if ((matchedList.size() == 1) && !hasSemester && !hasCourse) {
            return matchedList.get(0);
        }

        // Require both semester and course when student has multiple enrollments.
        throw new StudentBusinessException(Message.ERROR_MULTIPLE_RECORDS_SPECIFY_KEY);
    }

    /**
     * Validates update fields, checks composite key collisions, and applies updates.
     */
    private StudentResponseDTO applyEnrollmentUpdate(
            Student targetStudent,
            List<Student> studentRecordList,
            StudentUpdateRequestDTO requestDTO) throws StudentBusinessException {
        String validNewName = "";
        String validNewSemester = "";
        CourseName newCourse = requestDTO.getUpdatedCourseName();

        // Validate replacement student name and semester.
        try {
            validNewName = Validation.validateStudentName(
                    requestDTO.getUpdatedStudentName());
            validNewSemester = Validation.validateSemester(
                    requestDTO.getUpdatedSemester());
        } catch (InvalidInputException ex) {
            throw new StudentBusinessException(ex.getMessage());
        }

        // Ensure replacement course is specified.
        if (newCourse == null) {
            throw new StudentBusinessException(Message.ERROR_COURSE_RANGE);
        }

        // Prevent collision with another existing enrollment of the same student.
        for (Student candidateStudent : studentRecordList) {
            if ((candidateStudent != targetStudent)
                    && candidateStudent.getSemester().equalsIgnoreCase(validNewSemester)
                    && (candidateStudent.getCourseName() == newCourse)) {
                throw new StudentBusinessException(Message.ERROR_DUPLICATE_ENROLLMENT);
            }
        }

        // Apply semester and course changes to the targeted enrollment.
        targetStudent.setSemester(validNewSemester);
        targetStudent.setCourseName(newCourse);

        // Keep student name consistent across all enrollments of this student Id.
        for (Student siblingStudent : studentRecordList) {
            siblingStudent.setStudentName(validNewName);
        }

        return mapToResponseDTO(targetStudent);
    }

    /**
     * Builds a composite report grouping key using StringBuilder.
     */
    private String buildReportGroupKey(Student targetStudent) {
        StringBuilder keyBuilder = new StringBuilder();

        // Combine normalized student Id and course enum name so names never collide.
        keyBuilder.append(targetStudent.getStudentId().toLowerCase());
        keyBuilder.append(Constants.REPORT_KEY_DELIMITER);
        keyBuilder.append(targetStudent.getCourseName().name());

        return keyBuilder.toString();
    }

    /**
     * Converts a Student entity into an immutable StudentResponseDTO.
     */
    private StudentResponseDTO mapToResponseDTO(Student targetStudent) {
        return new StudentResponseDTO(
                targetStudent.getStudentId(),
                targetStudent.getStudentName(),
                targetStudent.getSemester(),
                targetStudent.getCourseName().getCourseLabel());
    }
}
