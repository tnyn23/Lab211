package dto;

import constants.Constants;
import constants.CourseName;

public class StudentUpdateRequestDTO {

    private final String studentId;
    private final String targetSemester;
    private final CourseName targetCourseName;
    private final String actionType;
    private final String updatedStudentName;
    private final String updatedSemester;
    private final CourseName updatedCourseName;

    /**
     * Constructs a StudentUpdateRequestDTO for updating an existing enrollment.
     */
    public StudentUpdateRequestDTO(
            String newStudentId,
            String newTargetSemester,
            CourseName newTargetCourseName,
            String newActionType,
            String newUpdatedStudentName,
            String newUpdatedSemester,
            CourseName newUpdatedCourseName) {
        // Store target lookup key, action type, and replacement fields.
        this.studentId = newStudentId;
        this.targetSemester = newTargetSemester;
        this.targetCourseName = newTargetCourseName;
        this.actionType = newActionType;
        this.updatedStudentName = newUpdatedStudentName;
        this.updatedSemester = newUpdatedSemester;
        this.updatedCourseName = newUpdatedCourseName;
    }

    /**
     * Constructs a StudentUpdateRequestDTO for deleting an existing enrollment.
     */
    public StudentUpdateRequestDTO(
            String newStudentId,
            String newTargetSemester,
            CourseName newTargetCourseName) {
        // Delegate to full constructor with delete action and empty update fields.
        this(
                newStudentId,
                newTargetSemester,
                newTargetCourseName,
                Constants.ACTION_DELETE,
                "",
                "",
                null);
    }

    /**
     * Returns the target student Id.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Returns the target semester used to identify the enrollment record.
     */
    public String getTargetSemester() {
        return this.targetSemester;
    }

    /**
     * Returns the target course used to identify the enrollment record.
     */
    public CourseName getTargetCourseName() {
        return this.targetCourseName;
    }

    /**
     * Returns the action code (U for Update, D for Delete).
     */
    public String getActionType() {
        return this.actionType;
    }

    /**
     * Returns the new student name for update requests.
     */
    public String getUpdatedStudentName() {
        return this.updatedStudentName;
    }

    /**
     * Returns the new semester for update requests.
     */
    public String getUpdatedSemester() {
        return this.updatedSemester;
    }

    /**
     * Returns the new course enum for update requests.
     */
    public CourseName getUpdatedCourseName() {
        return this.updatedCourseName;
    }
}
