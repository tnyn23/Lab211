package model;

import constants.TaskType;
import java.time.LocalDate;

public class Task {

    private final int id;
    private final String requirementName;
    private final TaskType taskType;
    private final LocalDate date;
    private final double planFrom;
    private final double planTo;
    private final String assignee;
    private final String reviewer;

    // Khoi tao doi tuong Task voi day du thong tin
    public Task(
            int newId,
            String newName,
            TaskType newType,
            LocalDate newDate,
            double newFrom,
            double newTo,
            String newAssignee,
            String newReviewer
    ) {
        this.id = newId;
        this.requirementName = newName;
        this.taskType = newType;
        this.date = newDate;
        this.planFrom = newFrom;
        this.planTo = newTo;
        this.assignee = newAssignee;
        this.reviewer = newReviewer;
    }

    // Lay ma Id cong viec
    public int getId() {
        return this.id;
    }

    // Lay ten yeu cau cong viec
    public String getRequirementName() {
        return this.requirementName;
    }

    // Lay loai cong viec
    public TaskType getTaskType() {
        return this.taskType;
    }

    // Lay ngay thuc hien cong viec
    public LocalDate getDate() {
        return this.date;
    }

    // Lay gio bat dau
    public double getPlanFrom() {
        return this.planFrom;
    }

    // Lay gio ket thuc
    public double getPlanTo() {
        return this.planTo;
    }

    // Lay nguoi thuc hien
    public String getAssignee() {
        return this.assignee;
    }

    // Lay nguoi kiem duyet
    public String getReviewer() {
        return this.reviewer;
    }
}
