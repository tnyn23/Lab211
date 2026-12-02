package model;

import constants.Constants;
import constants.TaskType;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {

    private int taskId = 0;
    private String requirementName = "";
    private TaskType taskType = TaskType.CODE;
    private LocalDate taskDate = null;
    private double planFrom = 0.0;
    private double planTo = 0.0;
    private String assignee = "";
    private String reviewer = "";

    /**
     * Khoi tao thuc the Task voi day du thong tin.
     */
    public Task(int newTaskId, String newRequirementName, TaskType newTaskType,
            LocalDate newTaskDate, double newPlanFrom, double newPlanTo,
            String newAssignee, String newReviewer) {
        // Gan toan bo thuoc tinh thuc the tu tham so khoi tao.
        this.taskId = newTaskId;
        this.requirementName = newRequirementName;
        this.taskType = newTaskType;
        this.taskDate = newTaskDate;
        this.planFrom = newPlanFrom;
        this.planTo = newPlanTo;
        this.assignee = newAssignee;
        this.reviewer = newReviewer;
    }

    /**
     * Tra ve ma Id cong viec.
     */
    public int getTaskId() {
        return this.taskId;
    }

    /**
     * Tra ve ten yeu cau cong viec.
     */
    public String getRequirementName() {
        return this.requirementName;
    }

    /**
     * Tra ve enum loai cong viec.
     */
    public TaskType getTaskType() {
        return this.taskType;
    }

    /**
     * Tra ve ngay thuc hien cong viec.
     */
    public LocalDate getTaskDate() {
        return this.taskDate;
    }

    /**
     * Tra ve gio bat dau cong viec.
     */
    public double getPlanFrom() {
        return this.planFrom;
    }

    /**
     * Tra ve gio ket thuc cong viec.
     */
    public double getPlanTo() {
        return this.planTo;
    }

    /**
     * Tra ve ten nguoi phu trach.
     */
    public String getAssignee() {
        return this.assignee;
    }

    /**
     * Tra ve ten nguoi kiem duyet.
     */
    public String getReviewer() {
        return this.reviewer;
    }

    /**
     * Tinh tong thoi luong cong viec theo gio.
     */
    public double calculateDuration() {
        // Tinh hieu giua gio ket thuc va gio bat dau.
        return (this.planTo - this.planFrom);
    }

    /**
     * Dinh dang cong viec thanh mot dong can le trong bang.
     */
    @Override
    public String toString() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(
                Constants.DISPLAY_DATE_PATTERN
        );
        String formattedDate = "";

        // Dinh dang ngay cong viec truoc khi ghep dong bang.
        formattedDate = this.taskDate.format(dateFormatter);

        return String.format(
                "%-4d %-18s %-10s %-12s %-6.1f %-14s %-14s",
                this.taskId,
                this.requirementName,
                this.taskType.getTypeName(),
                formattedDate,
                this.calculateDuration(),
                this.assignee,
                this.reviewer
        );
    }
}
