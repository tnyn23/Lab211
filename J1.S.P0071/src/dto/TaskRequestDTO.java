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
     * Constructs an empty TaskRequestDTO for carrying user inputs.
     */
    public TaskRequestDTO() {
    }

    /**
     * Returns the target task Id.
     */
    public int getTaskId() {
        return this.taskId;
    }

    /**
     * Sets the target task Id.
     */
    public void setTaskId(int newTaskId) {
        // Store task Id for delete or lookup flows.
        this.taskId = newTaskId;
    }

    /**
     * Returns the requirement name.
     */
    public String getRequirementName() {
        return this.requirementName;
    }

    /**
     * Sets the requirement name.
     */
    public void setRequirementName(String newRequirementName) {
        // Store requirement name input.
        this.requirementName = newRequirementName;
    }

    /**
     * Returns the task type enum.
     */
    public TaskType getTaskType() {
        return this.taskType;
    }

    /**
     * Sets the task type enum.
     */
    public void setTaskType(TaskType newTaskType) {
        // Store task type enum selection.
        this.taskType = newTaskType;
    }

    /**
     * Returns the task date.
     */
    public LocalDate getTaskDate() {
        return this.taskDate;
    }

    /**
     * Sets the task date.
     */
    public void setTaskDate(LocalDate newTaskDate) {
        // Store parsed task date.
        this.taskDate = newTaskDate;
    }

    /**
     * Returns the planned start hour.
     */
    public double getPlanFrom() {
        return this.planFrom;
    }

    /**
     * Sets the planned start hour.
     */
    public void setPlanFrom(double newPlanFrom) {
        // Store validated start hour.
        this.planFrom = newPlanFrom;
    }

    /**
     * Returns the planned end hour.
     */
    public double getPlanTo() {
        return this.planTo;
    }

    /**
     * Sets the planned end hour.
     */
    public void setPlanTo(double newPlanTo) {
        // Store validated end hour.
        this.planTo = newPlanTo;
    }

    /**
     * Returns the assignee name.
     */
    public String getAssignee() {
        return this.assignee;
    }

    /**
     * Sets the assignee name.
     */
    public void setAssignee(String newAssignee) {
        // Store formatted assignee name.
        this.assignee = newAssignee;
    }

    /**
     * Returns the reviewer name.
     */
    public String getReviewer() {
        return this.reviewer;
    }

    /**
     * Sets the reviewer name.
     */
    public void setReviewer(String newReviewer) {
        // Store formatted reviewer name.
        this.reviewer = newReviewer;
    }
}
