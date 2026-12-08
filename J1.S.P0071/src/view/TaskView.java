package view;

import constants.Message;
import dto.TaskResponseDTO;
import java.util.List;

public class TaskView {

    private String message = "";
    private List<TaskResponseDTO> dataList = null;

    // Khoi tao TaskView mac dinh
    public TaskView() {
    }

    // Nhan thong bao don tu Controller
    public void setMessage(String newMessage) {
        this.message = newMessage;
        this.dataList = null;
    }

    // Nhan danh sach cong viec tu Controller qua setter
    public void setDataList(List<TaskResponseDTO> newDataList) {
        this.dataList = newDataList;
        this.message = "";
    }

    // Gom toan bo ket qua bang StringBuilder va in ra man hinh 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();

        // Kiem tra che do in bang cong viec hay in thong bao don
        if (this.dataList != null) {

            // In thong bao trong neu chua co cong viec nao
            if (this.dataList.isEmpty()) {
                builder.append(Message.EMPTY_LIST);
            } else {
                // In tieu de bang va danh sach cac dong cong viec
                builder.append(Message.TABLE_HEADER);

                // Ghep tung dong cong viec vao StringBuilder
                for (TaskResponseDTO item : this.dataList) {
                    builder.append("\n").append(item.toString());
                }
            }
        } else {
            // Hien thi thong bao trang thai don khi khong o che do in bang
            builder.append(this.message);
        }

        System.out.println(builder.toString());
    }
}
