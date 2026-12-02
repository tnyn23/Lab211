package view;

import constants.Constants;
import constants.Message;
import dto.ExpenseResponseDTO;
import dto.ExpenseSummaryResponseDTO;
import java.util.List;
import utils.Validation;

public class ExpenseView {

    private String message = "";
    private ExpenseSummaryResponseDTO summaryResponse = null;

    /**
     * Sets a status or error message to render on the next render call.
     */
    public void setMessage(String newMessage) {
        // Store message and clear previous summary response.
        this.message = newMessage;
        this.summaryResponse = null;
    }

    /**
     * Sets the expense summary ResponseDTO to render on the next render call.
     */
    public void setSummaryResponse(ExpenseSummaryResponseDTO newSummaryResponse) {
        // Store summary DTO and clear previous plain message.
        this.summaryResponse = newSummaryResponse;
        this.message = "";
    }

    /**
     * Builds the complete output with StringBuilder and prints it once.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Format summary table when summary DTO is set, otherwise render message.
        if (this.summaryResponse != null) {
            List<ExpenseResponseDTO> expenseList = this.summaryResponse.getExpenseList();

            outputBuilder.append(Message.HEADER_DISPLAY);
            outputBuilder.append("\n");

            if (expenseList.isEmpty()) {
                outputBuilder.append(Message.INFO_EMPTY_LIST);
            } else {
                outputBuilder.append(Message.TABLE_HEADER);

                for (ExpenseResponseDTO currentExpense : expenseList) {
                    String formattedRow = String.format(
                            Constants.ROW_FORMAT,
                            currentExpense.getExpenseId(),
                            Validation.formatDate(currentExpense.getExpenseDate()),
                            currentExpense.getAmount(),
                            currentExpense.getContent()
                    );
                    outputBuilder.append("\n");
                    outputBuilder.append(formattedRow);
                }

                outputBuilder.append("\n");
                outputBuilder.append(String.format(
                        Constants.TOTAL_FORMAT,
                        this.summaryResponse.getTotalAmount()
                ));
            }
        } else {
            outputBuilder.append(this.message);
        }

        // Print the prepared view output once.
        System.out.println(outputBuilder.toString());
    }
}
