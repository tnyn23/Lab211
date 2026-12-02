package view;

import constants.Message;
import dto.TaskResponseDTO;
import java.util.List;

public class TaskView {

    private List<TaskResponseDTO> taskResponseList = null;
    private String statusMessage = "";

    /**
     * Gan danh sach TaskResponseDTO thong qua thuoc tinh cua lop.
     */
    public void setTaskResponseList(List<TaskResponseDTO> newTaskResponseList) {
        // Nhan danh sach DTO qua thuoc tinh thay vi tham so ham render.
        this.taskResponseList = newTaskResponseList;
    }

    /**
     * Gan thong bao trang thai hoac loi thong qua thuoc tinh cua lop.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Nhan thong bao trang thai qua thuoc tinh thay vi tham so ham render.
        this.statusMessage = newStatusMessage;
    }

    /**
     * Ghep noi dung bang StringBuilder va in ra man hinh dung mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();

        // Hien thi thong bao neu co, nguoc lai hien thi bang cong viec.
        if ((this.statusMessage != null) && !this.statusMessage.isEmpty()) {
            outputBuilder.append(this.statusMessage);
        } else if ((this.taskResponseList == null) || this.taskResponseList.isEmpty()) {
            outputBuilder.append(Message.INFO_EMPTY_LIST);
        } else {
            outputBuilder.append(Message.HEADER_LIST);

            // Noi tung dong DTO cong viec da dinh dang tren dong rieng.
            for (TaskResponseDTO currentTask : this.taskResponseList) {
                outputBuilder.append("\n");
                outputBuilder.append(currentTask.toString());
            }
        }

        // Xuat toan bo noi dung view ra console dung mot lan.
        System.out.println(outputBuilder.toString());
    }
}
