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
     * Gan thong bao trang thai hoac loi de hien thi o lan render tiep theo.
     */
    public void setMessage(String newMessage) {
        // Luu thong bao va xoa du lieu tong hop cu.
        this.message = newMessage;
        this.summaryResponse = null;
    }

    /**
     * Gan ResponseDTO tong hop chi phi de hien thi o lan render tiep theo.
     */
    public void setSummaryResponse(ExpenseSummaryResponseDTO newSummaryResponse) {
        // Luu DTO tong hop va xoa thong bao van ban cu.
        this.summaryResponse = newSummaryResponse;
        this.message = "";
    }

    /**
     * Ghep toan bo noi dung hien thi bang StringBuilder va in mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Dinh dang bang tong hop khi co summary DTO, nguoc lai in thong bao.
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

        // In toan bo ket qua view da chuan bi mot lan duy nhat.
        System.out.println(outputBuilder.toString());
    }
}
