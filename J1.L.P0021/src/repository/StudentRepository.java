package repository;

import constants.CourseName;
import java.util.ArrayList;
import java.util.List;
import model.Student;

public class StudentRepository implements IStudentRepository {

    private final List<Student> studentList;

    /**
     * Constructs a StudentRepository backed by an in-memory ArrayList.
     */
    public StudentRepository() {
        // Initialize underlying enrollment storage list.
        this.studentList = new ArrayList<>();
    }

    /**
     * Stores a non-null student enrollment entity.
     */
    @Override
    public void addStudent(Student targetStudent) {
        // Append valid enrollment record into the list.
        if (targetStudent != null) {
            this.studentList.add(targetStudent);
        }
    }

    /**
     * Returns a defensive copy of all stored student enrollments.
     */
    @Override
    public List<Student> findAllStudentList() {
        // Return shallow copy so sorting in callers does not mutate storage.
        return new ArrayList<>(this.studentList);
    }

    /**
     * Returns all enrollment records matching the given student Id ignoring case.
     */
    @Override
    public List<Student> findStudentListById(String targetStudentId) {
        List<Student> matchedList = new ArrayList<>();

        // Return empty list when search Id is null.
        if (targetStudentId == null) {
            return matchedList;
        }

        // Collect all enrollments belonging to the target student Id.
        for (Student currentStudent : this.studentList) {
            if (currentStudent.getStudentId().equalsIgnoreCase(targetStudentId)) {
                matchedList.add(currentStudent);
            }
        }

        return matchedList;
    }

    /**
     * Finds the exact enrollment matching (studentId, semester, courseName).
     */
    @Override
    public Student findEnrollment(
            String targetStudentId,
            String targetSemester,
            CourseName targetCourseName) {
        Student matchedStudent = null;

        // Guard against missing composite key components.
        if ((targetStudentId == null)
                || (targetSemester == null)
                || (targetCourseName == null)) {
            return null;
        }

        // Scan list for an enrollment matching all three composite key parts.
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
     * Removes the specified student enrollment instance from storage.
     */
    @Override
    public boolean removeStudent(Student targetStudent) {
        // Guard against null removal argument.
        if (targetStudent == null) {
            return false;
        }

        return this.studentList.remove(targetStudent);
    }

    /**
     * Returns the current number of stored enrollment records.
     */
    @Override
    public int countStudentList() {
        return this.studentList.size();
    }
}
