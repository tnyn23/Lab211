package dto;

public class TaskResponseDTO {

    private int taskId = 0;
    private String requirementName = "";
    private String taskTypeName = "";
    private String formattedDate = "";
    private double duration = 0.0;
    private String assignee = "";
    private String reviewer = "";

    /**
     * Constructs a TaskResponseDTO with display fields for a single task.
     */
    public TaskResponseDTO(int newTaskId, String newRequirementName,
            String newTaskTypeName, String newFormattedDate, double newDuration,
            String newAssignee, String newReviewer) {
        // Initialize task display attributes from mapped entity values.
        this.taskId = newTaskId;
        this.requirementName = newRequirementName;
        this.taskTypeName = newTaskTypeName;
        this.formattedDate = newFormattedDate;
        this.duration = newDuration;
        this.assignee = newAssignee;
        this.reviewer = newReviewer;
    }

    /**
     * Returns the task Id for display.
     */
    public int getTaskId() {
        return this.taskId;
    }

    /**
     * Returns the requirement name for display.
     */
    public String getRequirementName() {
        return this.requirementName;
    }

    /**
     * Returns the readable task type name for display.
     */
    public String getTaskTypeName() {
        return this.taskTypeName;
    }

    /**
     * Returns the formatted dd-MM-yyyy task date.
     */
    public String getFormattedDate() {
        return this.formattedDate;
    }

    /**
     * Returns the total task duration in hours.
     */
    public double getDuration() {
        return this.duration;
    }

    /**
     * Returns the assignee name for display.
     */
    public String getAssignee() {
        return this.assignee;
    }

    /**
     * Returns the reviewer name for display.
     */
    public String getReviewer() {
        return this.reviewer;
    }

    /**
     * Formats the task response as a single aligned table row.
     */
    @Override
    public String toString() {
        // Format display columns matching Message.HEADER_LIST.
        return String.format(
                "%-4d %-18s %-10s %-12s %-6.1f %-14s %-14s",
                this.taskId,
                this.requirementName,
                this.taskTypeName,
                this.formattedDate,
                this.duration,
                this.assignee,
                this.reviewer
        );
    }
}
