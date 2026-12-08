package dto;

import constants.TaskType;
import java.time.LocalDate;

public class TaskRequestDTO {

    private int id = 0;
    private String requirementName = "";
    private TaskType taskType = TaskType.CODE;
    private LocalDate date = LocalDate.now();
    private double planFrom = 0.0;
    private double planTo = 0.0;
    private String assignee = "";
    private String reviewer = "";

    // Khoi tao TaskRequestDTO rong
    public TaskRequestDTO() {
    }

    // Lay ma Id cong viec can xoa
    public int getId() {
        return this.id;
    }

    // Gan ma Id cong viec can xoa
    public void setId(int newId) {
        this.id = newId;
    }

    // Lay ten yeu cau cong viec
    public String getRequirementName() {
        return this.requirementName;
    }

    // Gan ten yeu cau cong viec
    public void setRequirementName(String newName) {
        this.requirementName = newName;
    }

    // Lay loai cong viec
    public TaskType getTaskType() {
        return this.taskType;
    }

    // Gan loai cong viec
    public void setTaskType(TaskType newType) {
        this.taskType = newType;
    }

    // Lay ngay thuc hien
    public LocalDate getDate() {
        return this.date;
    }

    // Gan ngay thuc hien
    public void setDate(LocalDate newDate) {
        this.date = newDate;
    }

    // Lay gio bat dau
    public double getPlanFrom() {
        return this.planFrom;
    }

    // Gan gio bat dau
    public void setPlanFrom(double newFrom) {
        this.planFrom = newFrom;
    }

    // Lay gio ket thuc
    public double getPlanTo() {
        return this.planTo;
    }

    // Gan gio ket thuc
    public void setPlanTo(double newTo) {
        this.planTo = newTo;
    }

    // Lay nguoi thuc hien
    public String getAssignee() {
        return this.assignee;
    }

    // Gan nguoi thuc hien
    public void setAssignee(String newAssignee) {
        this.assignee = newAssignee;
    }

    // Lay nguoi kiem duyet
    public String getReviewer() {
        return this.reviewer;
    }

    // Gan nguoi kiem duyet
    public void setReviewer(String newReviewer) {
        this.reviewer = newReviewer;
    }
}
