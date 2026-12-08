package view;

import constants.Message;
import dto.SalaryHistoryResponseDTO;
import java.util.ArrayList;
import java.util.List;

public class WorkerView {

    private List<SalaryHistoryResponseDTO> dataList = new ArrayList<>();

    // Khoi tao WorkerView mac dinh
    public WorkerView() {
    }

    // Nhan danh sach lich su luong tu Controller qua setter
    public void setDataList(List<SalaryHistoryResponseDTO> newDataList) {
        this.dataList = newDataList;
    }

    // Gom bang lich su bang StringBuilder va in ra man hinh 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();

        // Kiem tra danh sach rong truoc khi in bang
        if ((this.dataList == null) || this.dataList.isEmpty()) {
            builder.append(Message.EMPTY_HISTORY);
        } else {
            // In tieu de cot va duyet danh sach lich su
            builder.append(Message.TABLE_HEADER);

            // Ghep tung dong lich su vao StringBuilder
            for (SalaryHistoryResponseDTO item : this.dataList) {
                builder.append("\n").append(item.toString());
            }
        }

        System.out.println(builder.toString());
    }
}
