package view;

import dto.StudentResponseDTO;
import java.util.ArrayList;
import java.util.List;

public class StudentView {

    private String header = "";
    private List<StudentResponseDTO> dataList = new ArrayList<>();

    // Khoi tao StudentView mac dinh
    public StudentView() {
    }

    // Nhan tieu de cot cua bang tu Controller
    public void setHeader(String newHeader) {
        this.header = newHeader;
    }

    // Nhan danh sach ket qua tu Controller qua setter
    public void setDataList(List<StudentResponseDTO> newDataList) {
        this.dataList = newDataList;
    }

    // Gom toan bo bang ket qua bang StringBuilder va in ra man hinh 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();

        builder.append(this.header);

        // Ghep tung dong ket qua vao StringBuilder
        for (StudentResponseDTO item : this.dataList) {
            builder.append("\n").append(item.toString());
        }

        System.out.println(builder.toString());
    }
}
