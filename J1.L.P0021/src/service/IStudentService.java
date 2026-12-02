package service;

import dto.StudentReportResponseDTO;
import dto.StudentRequestDTO;
import dto.StudentResponseDTO;
import dto.StudentUpdateRequestDTO;
import exception.StudentBusinessException;
import java.util.List;

public interface IStudentService {

    /**
     * Creates a student enrollment after enforcing all business invariants.
     */
    StudentResponseDTO createStudent(
            StudentRequestDTO requestDTO) throws StudentBusinessException;

    /**
     * Filters student enrollments by name keyword and sorts ascending by name.
     */
    List<StudentResponseDTO> findAndSortStudentList(StudentRequestDTO requestDTO);

    /**
     * Processes either an Update (U) or Delete (D) action on a student enrollment.
     */
    StudentResponseDTO processUpdateOrDelete(
            StudentUpdateRequestDTO requestDTO) throws StudentBusinessException;

    /**
     * Aggregates total course counts per student and course into report entries.
     */
    List<StudentReportResponseDTO> generateReportList();
}
