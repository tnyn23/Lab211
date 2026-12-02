package repository;

import constants.CourseName;
import java.util.List;
import model.Student;

public interface IStudentRepository {

    /**
     * Adds a student enrollment entity to storage.
     */
    void addStudent(Student targetStudent);

    /**
     * Returns a defensive copy of all stored student enrollments.
     */
    List<Student> findAllStudentList();

    /**
     * Returns all enrollments matching the given student Id ignoring case.
     */
    List<Student> findStudentListById(String targetStudentId);

    /**
     * Finds a single enrollment matching (studentId, semester, courseName).
     */
    Student findEnrollment(
            String targetStudentId,
            String targetSemester,
            CourseName targetCourseName);

    /**
     * Removes the given student enrollment instance from storage.
     */
    boolean removeStudent(Student targetStudent);

    /**
     * Returns the total number of stored enrollment records.
     */
    int countStudentList();
}
