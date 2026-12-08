package dto;

import constants.Constants;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class TaskResponseDTO {

    private final int id;
    private final String requirementName;
    private final String taskTypeName;
    private final LocalDate date;
    private final double duration;
    private final String assignee;
    private final String reviewer;

    // Khoi tao du lieu mot dong Task tra ve cho View
    public TaskResponseDTO(
            int newId,
            String newName,
            String newTypeName,
            LocalDate newDate,
            double newDuration,
            String newAssignee,
            String newReviewer
    ) {
        this.id = newId;
        this.requirementName = newName;
        this.taskTypeName = newTypeName;
        this.date = newDate;
        this.duration = newDuration;
        this.assignee = newAssignee;
        this.reviewer = newReviewer;
    }

    // Dinh dang Task thanh mot dong trong bang hien thi
    @Override
    public String toString() {
        String formattedDate = this.date.format(
                DateTimeFormatter.ofPattern(Constants.DATE_DISPLAY_PATTERN)
        );

        return String.format(
                Constants.ROW_FORMAT,
                this.id,
                this.requirementName,
                this.taskTypeName,
                formattedDate,
                this.duration,
                this.assignee,
                this.reviewer
        );
    }
}
