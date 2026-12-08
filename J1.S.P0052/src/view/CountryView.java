package view;

import constants.Message;
import dto.CountryResponseDTO;
import java.util.List;

public class CountryView {

    private String message = "";
    private List<CountryResponseDTO> dataList = null;

    // Khoi tao CountryView mac dinh
    public CountryView() {
    }

    // Nhan thong bao don tu Controller
    public void setMessage(String newMessage) {
        this.message = newMessage;
        this.dataList = null;
    }

    // Nhan danh sach quoc gia tu Controller qua setter
    public void setDataList(List<CountryResponseDTO> newDataList) {
        this.dataList = newDataList;
        this.message = "";
    }

    // Gom toan bo noi dung bang StringBuilder va in ra man hinh 1 lan
    public void display() {
        StringBuilder builder = new StringBuilder();

        // Kiem tra che do in bang quoc gia hay in thong bao don
        if (this.dataList != null) {
            builder.append(Message.TABLE_HEADER);

            // Ghep tung dong quoc gia vao StringBuilder
            for (CountryResponseDTO item : this.dataList) {
                builder.append("\n").append(item.toString());
            }
        } else {
            // Hien thi thong bao trang thai don khi khong o che do in bang
            builder.append(this.message);
        }

        System.out.println(builder.toString());
    }
}
