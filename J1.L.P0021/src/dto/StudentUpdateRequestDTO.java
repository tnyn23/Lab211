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
     * Khoi tao StudentUpdateRequestDTO de cap nhat mot ban ghi dang ky.
     */
    public StudentUpdateRequestDTO(
            String newStudentId,
            String newTargetSemester,
            CourseName newTargetCourseName,
            String newActionType,
            String newUpdatedStudentName,
            String newUpdatedSemester,
            CourseName newUpdatedCourseName) {
        // Luu khoa tra cuu muc tieu, loai thao tac va du lieu thay the.
        this.studentId = newStudentId;
        this.targetSemester = newTargetSemester;
        this.targetCourseName = newTargetCourseName;
        this.actionType = newActionType;
        this.updatedStudentName = newUpdatedStudentName;
        this.updatedSemester = newUpdatedSemester;
        this.updatedCourseName = newUpdatedCourseName;
    }

    /**
     * Khoi tao StudentUpdateRequestDTO de xoa mot ban ghi dang ky.
     */
    public StudentUpdateRequestDTO(
            String newStudentId,
            String newTargetSemester,
            CourseName newTargetCourseName) {
        // Goi constructor day du voi thao tac xoa va cac truong cap nhat rong.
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
     * Tra ve ma sinh vien muc tieu.
     */
    public String getStudentId() {
        return this.studentId;
    }

    /**
     * Tra ve hoc ky muc tieu dung de dinh danh ban ghi dang ky.
     */
    public String getTargetSemester() {
        return this.targetSemester;
    }

    /**
     * Tra ve khoa hoc muc tieu dung de dinh danh ban ghi dang ky.
     */
    public CourseName getTargetCourseName() {
        return this.targetCourseName;
    }

    /**
     * Tra ve ma thao tac (U de cap nhat, D de xoa).
     */
    public String getActionType() {
        return this.actionType;
    }

    /**
     * Tra ve ten sinh vien moi cho yeu cau cap nhat.
     */
    public String getUpdatedStudentName() {
        return this.updatedStudentName;
    }

    /**
     * Tra ve hoc ky moi cho yeu cau cap nhat.
     */
    public String getUpdatedSemester() {
        return this.updatedSemester;
    }

    /**
     * Tra ve enum khoa hoc moi cho yeu cau cap nhat.
     */
    public CourseName getUpdatedCourseName() {
        return this.updatedCourseName;
    }
}
