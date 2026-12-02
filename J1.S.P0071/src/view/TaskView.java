package view;

import constants.Message;
import dto.TaskResponseDTO;
import java.util.List;

public class TaskView {

    private List<TaskResponseDTO> taskResponseList = null;
    private String statusMessage = "";

    /**
     * Sets the list of TaskResponseDTO items via class attribute.
     */
    public void setTaskResponseList(List<TaskResponseDTO> newTaskResponseList) {
        // Receive response list through class field instead of render param.
        this.taskResponseList = newTaskResponseList;
    }

    /**
     * Sets the status or error message via class attribute.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Receive status message through class field instead of render param.
        this.statusMessage = newStatusMessage;
    }

    /**
     * Builds output with StringBuilder and renders once to the console.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Render status message when set, otherwise render task table.
        if ((this.statusMessage != null) && !this.statusMessage.isEmpty()) {
            outputBuilder.append(this.statusMessage);
        } else if ((this.taskResponseList == null) || this.taskResponseList.isEmpty()) {
            outputBuilder.append(Message.INFO_EMPTY_LIST);
        } else {
            outputBuilder.append(Message.HEADER_LIST);

            // Append each formatted task response row on its own line.
            for (TaskResponseDTO currentTask : this.taskResponseList) {
                outputBuilder.append("\n");
                outputBuilder.append(currentTask.toString());
            }
        }

        // Output the complete view content exactly once.
        System.out.println(outputBuilder.toString());
    }
}
