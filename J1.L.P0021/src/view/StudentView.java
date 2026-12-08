package view;

import dto.StudentResponseDTO;
import java.util.List;

public class StudentView {

    private String message = "";
    private String header = "";
    private List<StudentResponseDTO> dataList = null;

    // Khoi tao StudentView mac dinh
    public StudentView() {
    }

    // Nhan thong bao don tu Controller
    public void setMessage(String newMessage) {
        this.message = newMessage;
        this.dataList = null;
    }

    // Nhan tieu de cot cua bang tu Controller
    public void setHeader(String newHeader) {
        this.header = newHeader;
    }

    // Nhan danh sach ket qua tu Controller qua setter
    public void setDataList(List<StudentResponseDTO> newDataList) {
        this.dataList = newDataList;
        this.message = "";
    }

    // Gom toan bo noi dung bang StringBuilder va in ra man hinh 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();

        // Kiem tra che do in bang du lieu hay in thong bao don
        if (this.dataList != null) {
            builder.append(this.header);

            // Ghep tung dong ket qua vao StringBuilder
            for (StudentResponseDTO item : this.dataList) {
                builder.append("\n").append(item.toString());
            }
        } else {
            // Hien thi thong bao trang thai don khi khong o che do in bang
            builder.append(this.message);
        }

        System.out.println(builder.toString());
    }
}
