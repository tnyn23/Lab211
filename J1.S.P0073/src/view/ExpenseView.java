package view;

import constants.Constants;
import constants.Message;
import dto.ExpenseResponseDTO;
import java.util.ArrayList;
import java.util.List;

public class ExpenseView {

    private List<ExpenseResponseDTO> dataList = new ArrayList<>();
    private double totalAmount = 0.0;

    // Khoi tao ExpenseView mac dinh
    public ExpenseView() {
    }

    // Nhan danh sach chi phi tu Controller qua setter
    public void setDataList(List<ExpenseResponseDTO> newDataList) {
        this.dataList = newDataList;
    }

    // Nhan tong so tien tu Controller qua setter
    public void setTotalAmount(double newTotalAmount) {
        this.totalAmount = newTotalAmount;
    }

    // Gom bang chi phi va tong tien bang StringBuilder roi in 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();

        // Kiem tra danh sach rong truoc khi in bang
        if ((this.dataList == null) || this.dataList.isEmpty()) {
            builder.append(Message.EMPTY_LIST);
        } else {
            // In tieu de bang, tung dong chi phi va dong tong tien
            builder.append(Message.TABLE_HEADER);

            // Ghep tung dong chi phi vao StringBuilder
            for (ExpenseResponseDTO item : this.dataList) {
                builder.append("\n").append(item.toString());
            }

            builder.append("\n").append(
                    String.format(Constants.TOTAL_FORMAT, this.totalAmount)
            );
        }

        System.out.println(builder.toString());
    }
}
