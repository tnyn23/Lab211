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
     * Constructs a fully initialized Task entity.
     */
    public Task(int newTaskId, String newRequirementName, TaskType newTaskType,
            LocalDate newTaskDate, double newPlanFrom, double newPlanTo,
            String newAssignee, String newReviewer) {
        // Assign all entity attributes from constructor arguments.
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
     * Returns the task Id.
     */
    public int getTaskId() {
        return this.taskId;
    }

    /**
     * Returns the requirement name.
     */
    public String getRequirementName() {
        return this.requirementName;
    }

    /**
     * Returns the task type enum.
     */
    public TaskType getTaskType() {
        return this.taskType;
    }

    /**
     * Returns the task date.
     */
    public LocalDate getTaskDate() {
        return this.taskDate;
    }

    /**
     * Returns the starting hour of the task.
     */
    public double getPlanFrom() {
        return this.planFrom;
    }

    /**
     * Returns the ending hour of the task.
     */
    public double getPlanTo() {
        return this.planTo;
    }

    /**
     * Returns the assignee name.
     */
    public String getAssignee() {
        return this.assignee;
    }

    /**
     * Returns the reviewer name.
     */
    public String getReviewer() {
        return this.reviewer;
    }

    /**
     * Calculates total duration of the task in hours.
     */
    public double calculateDuration() {
        // Compute difference between ending and starting hour.
        return (this.planTo - this.planFrom);
    }

    /**
     * Formats the task as a single aligned table row.
     */
    @Override
    public String toString() {
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern(
                Constants.DISPLAY_DATE_PATTERN
        );
        String formattedDate = "";

        // Format task date before building table row.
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
