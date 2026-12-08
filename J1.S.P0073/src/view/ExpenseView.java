package view;

import constants.Constants;
import constants.Message;
import dto.ExpenseResponseDTO;
import java.util.List;

public class ExpenseView {

    private String message = "";
    private List<ExpenseResponseDTO> dataList = null;
    private double totalAmount = 0.0;

    // Khoi tao ExpenseView mac dinh
    public ExpenseView() {
    }

    // Nhan thong bao don tu Controller
    public void setMessage(String newMessage) {
        this.message = newMessage;
        this.dataList = null;
    }

    // Nhan danh sach chi phi tu Controller qua setter
    public void setDataList(List<ExpenseResponseDTO> newDataList) {
        this.dataList = newDataList;
        this.message = "";
    }

    // Nhan tong so tien tu Controller qua setter
    public void setTotalAmount(double newTotalAmount) {
        this.totalAmount = newTotalAmount;
    }

    // Gom toan bo ket qua bang StringBuilder va in ra man hinh 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();

        // Kiem tra che do in bang chi phi hay in thong bao don
        if (this.dataList != null) {

            // In thong bao trong neu chua co khoan chi phi nao
            if (this.dataList.isEmpty()) {
                builder.append(Message.EMPTY_LIST);
            } else {
                // In tieu de bang, danh sach chi phi va dong tong tien
                builder.append(Message.TABLE_HEADER);

                // Ghep tung dong chi phi vao StringBuilder
                for (ExpenseResponseDTO item : this.dataList) {
                    builder.append("\n").append(item.toString());
                }

                builder.append("\n").append(
                        String.format(Constants.TOTAL_FORMAT, this.totalAmount)
                );
            }
        } else {
            // Hien thi thong bao trang thai don khi khong o che do in bang
            builder.append(this.message);
        }

        System.out.println(builder.toString());
    }
}
