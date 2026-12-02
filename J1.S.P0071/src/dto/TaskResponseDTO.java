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
     * Khoi tao TaskResponseDTO voi cac truong hien thi cua mot cong viec.
     */
    public TaskResponseDTO(int newTaskId, String newRequirementName,
            String newTaskTypeName, String newFormattedDate, double newDuration,
            String newAssignee, String newReviewer) {
        // Khoi tao cac thuoc tinh hien thi tu du lieu thuc the da anh xa.
        this.taskId = newTaskId;
        this.requirementName = newRequirementName;
        this.taskTypeName = newTaskTypeName;
        this.formattedDate = newFormattedDate;
        this.duration = newDuration;
        this.assignee = newAssignee;
        this.reviewer = newReviewer;
    }

    /**
     * Tra ve ma Id cong viec de hien thi.
     */
    public int getTaskId() {
        return this.taskId;
    }

    /**
     * Tra ve ten yeu cau de hien thi.
     */
    public String getRequirementName() {
        return this.requirementName;
    }

    /**
     * Tra ve ten loai cong viec de hien thi.
     */
    public String getTaskTypeName() {
        return this.taskTypeName;
    }

    /**
     * Tra ve ngay cong viec dinh dang dd-MM-yyyy.
     */
    public String getFormattedDate() {
        return this.formattedDate;
    }

    /**
     * Tra ve tong thoi luong cong viec tinh theo gio.
     */
    public double getDuration() {
        return this.duration;
    }

    /**
     * Tra ve ten nguoi phu trach de hien thi.
     */
    public String getAssignee() {
        return this.assignee;
    }

    /**
     * Tra ve ten nguoi kiem duyet de hien thi.
     */
    public String getReviewer() {
        return this.reviewer;
    }

    /**
     * Dinh dang DTO thanh mot dong can le trong bang.
     */
    @Override
    public String toString() {
        // Dinh dang cac cot hien thi khop voi Message.HEADER_LIST.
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
