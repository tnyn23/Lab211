package view;

import constants.Constants;
import constants.Message;
import dto.SalaryHistoryResponseDTO;
import java.util.ArrayList;
import java.util.List;
import utils.Validation;

public class WorkerView {

    private String message = "";
    private List<SalaryHistoryResponseDTO> historyList = null;

    /**
     * Sets a status or error message to render on the next render call.
     */
    public void setMessage(String newMessage) {
        // Store message and clear any previously stored history list.
        this.message = newMessage;
        this.historyList = null;
    }

    /**
     * Sets the salary history list to render on the next render call.
     */
    public void setHistoryList(List<SalaryHistoryResponseDTO> newHistoryList) {
        // Store defensive copy of history list and clear plain message.
        if (newHistoryList != null) {
            this.historyList = new ArrayList<>(newHistoryList);
        } else {
            this.historyList = new ArrayList<>();
        }

        this.message = "";
    }

    /**
     * Builds the complete output with StringBuilder and prints it once.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Format history table when historyList is set, otherwise render message.
        if (this.historyList != null) {
            outputBuilder.append(Message.HEADER_HISTORY);
            outputBuilder.append("\n");

            if (this.historyList.isEmpty()) {
                outputBuilder.append(Message.INFO_EMPTY_HISTORY);
            } else {
                outputBuilder.append(Message.TABLE_HEADER);

                for (SalaryHistoryResponseDTO currentRecord : this.historyList) {
                    String formattedRow = String.format(
                            Constants.ROW_FORMAT,
                            currentRecord.getWorkerId(),
                            currentRecord.getWorkerName(),
                            currentRecord.getAge(),
                            currentRecord.getSalary(),
                            currentRecord.getStatus().name(),
                            Validation.formatDate(currentRecord.getAdjustDate())
                    );
                    outputBuilder.append("\n");
                    outputBuilder.append(formattedRow);
                }
            }
        } else {
            outputBuilder.append(this.message);
        }

        // Print the prepared view output once.
        System.out.println(outputBuilder.toString());
    }
}
