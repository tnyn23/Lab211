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
     * Gan thong bao trang thai hoac loi de hien thi o lan render tiep theo.
     */
    public void setMessage(String newMessage) {
        // Luu thong bao va xoa danh sach lich su da luu truoc do.
        this.message = newMessage;
        this.historyList = null;
    }

    /**
     * Gan danh sach lich su luong de hien thi o lan render tiep theo.
     */
    public void setHistoryList(List<SalaryHistoryResponseDTO> newHistoryList) {
        // Luu ban sao phong ve cua danh sach lich su va xoa thong bao van ban.
        if (newHistoryList != null) {
            this.historyList = new ArrayList<>(newHistoryList);
        } else {
            this.historyList = new ArrayList<>();
        }

        this.message = "";
    }

    /**
     * Ghep toan bo noi dung hien thi bang StringBuilder va in mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Dinh dang bang lich su khi co historyList, nguoc lai in thong bao.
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

        // In toan bo ket qua view da chuan bi mot lan duy nhat.
        System.out.println(outputBuilder.toString());
    }
}
