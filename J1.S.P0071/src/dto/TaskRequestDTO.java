package dto;

import constants.TaskType;
import java.time.LocalDate;

public class TaskRequestDTO {

    private int taskId = 0;
    private String requirementName = "";
    private TaskType taskType = null;
    private LocalDate taskDate = null;
    private double planFrom = 0.0;
    private double planTo = 0.0;
    private String assignee = "";
    private String reviewer = "";

    /**
     * Khoi tao TaskRequestDTO rong de chua du lieu dau vao.
     */
    public TaskRequestDTO() {
    }

    /**
     * Tra ve ma Id cong viec muc tieu.
     */
    public int getTaskId() {
        return this.taskId;
    }

    /**
     * Gan ma Id cong viec muc tieu.
     */
    public void setTaskId(int newTaskId) {
        // Luu ma Id cong viec cho luong xoa hoac tra cuu.
        this.taskId = newTaskId;
    }

    /**
     * Tra ve ten yeu cau cong viec.
     */
    public String getRequirementName() {
        return this.requirementName;
    }

    /**
     * Gan ten yeu cau cong viec.
     */
    public void setRequirementName(String newRequirementName) {
        // Luu ten yeu cau duoc nhap.
        this.requirementName = newRequirementName;
    }

    /**
     * Tra ve enum loai cong viec.
     */
    public TaskType getTaskType() {
        return this.taskType;
    }

    /**
     * Gan enum loai cong viec.
     */
    public void setTaskType(TaskType newTaskType) {
        // Luu loai cong viec da chon.
        this.taskType = newTaskType;
    }

    /**
     * Tra ve ngay thuc hien cong viec.
     */
    public LocalDate getTaskDate() {
        return this.taskDate;
    }

    /**
     * Gan ngay thuc hien cong viec.
     */
    public void setTaskDate(LocalDate newTaskDate) {
        // Luu ngay cong viec da phan tich.
        this.taskDate = newTaskDate;
    }

    /**
     * Tra ve gio bat dau du kien.
     */
    public double getPlanFrom() {
        return this.planFrom;
    }

    /**
     * Gan gio bat dau du kien.
     */
    public void setPlanFrom(double newPlanFrom) {
        // Luu gio bat dau hop le.
        this.planFrom = newPlanFrom;
    }

    /**
     * Tra ve gio ket thuc du kien.
     */
    public double getPlanTo() {
        return this.planTo;
    }

    /**
     * Gan gio ket thuc du kien.
     */
    public void setPlanTo(double newPlanTo) {
        // Luu gio ket thuc hop le.
        this.planTo = newPlanTo;
    }

    /**
     * Tra ve ten nguoi phu trach.
     */
    public String getAssignee() {
        return this.assignee;
    }

    /**
     * Gan ten nguoi phu trach.
     */
    public void setAssignee(String newAssignee) {
        // Luu ten nguoi phu trach da chuan hoa.
        this.assignee = newAssignee;
    }

    /**
     * Tra ve ten nguoi kiem duyet.
     */
    public String getReviewer() {
        return this.reviewer;
    }

    /**
     * Gan ten nguoi kiem duyet.
     */
    public void setReviewer(String newReviewer) {
        // Luu ten nguoi kiem duyet da chuan hoa.
        this.reviewer = newReviewer;
    }
}
