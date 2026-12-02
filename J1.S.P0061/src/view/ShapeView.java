package view;

import constants.Message;
import dto.ShapeResponseDTO;
import java.util.ArrayList;
import java.util.List;

public class ShapeView {

    private List<ShapeResponseDTO> shapeResponseList;
    private String statusMessage;

    /**
     * Khoi tao ShapeView voi trang thai hien thi rong.
     */
    public ShapeView() {
        // Khoi tao cac thuoc tinh trang thai view ve gia tri mac dinh an toan.
        this.shapeResponseList = new ArrayList<>();
        this.statusMessage = "";
    }

    /**
     * Gan danh sach ShapeResponseDTO de view hien thi.
     */
    public void setShapeResponseList(List<ShapeResponseDTO> newShapeResponseList) {
        // Sao chep danh sach dau vao hoac dung danh sach rong neu la null.
        if (newShapeResponseList == null) {
            this.shapeResponseList = new ArrayList<>();
        } else {
            this.shapeResponseList = new ArrayList<>(newShapeResponseList);
        }
    }

    /**
     * Gan thong bao trang thai hoac loi de view hien thi.
     */
    public void setStatusMessage(String newStatusMessage) {
        // Chuan hoa thong bao trang thai null thanh chuoi rong.
        if (newStatusMessage == null) {
            this.statusMessage = "";
        } else {
            this.statusMessage = newStatusMessage;
        }
    }

    /**
     * Hien thi chi tiet cac hinh va thong bao trang thai ra console mot lan.
     */
    public void render() {
        StringBuilder outputBuilder = new StringBuilder();
        int totalShapes = 0;

        totalShapes = this.shapeResponseList.size();

        // Ghep chi tiet cac hinh da dinh dang hoac thong bao rong/loi.
        if (totalShapes == 0) {
            if (this.statusMessage.isEmpty()) {
                outputBuilder.append(Message.INFO_NO_SHAPES);
            } else {
                outputBuilder.append(this.statusMessage);
            }
        } else {
            // Noi khoi chi tiet da dinh dang cua tung hinh theo dung thu tu.
            for (int index = 0; index < totalShapes; index++) {
                ShapeResponseDTO currentResponse = this.shapeResponseList.get(index);
                outputBuilder.append(currentResponse.getDetails());

                if (index < (totalShapes - 1)) {
                    outputBuilder.append("\n");
                }
            }

            // Noi thong bao trang thai tuy chon sau khi het chi tiet cac hinh.
            if (!this.statusMessage.isEmpty()) {
                outputBuilder.append("\n");
                outputBuilder.append(this.statusMessage);
            }
        }

        // In toan bo noi dung view bang mot lenh xuat console duy nhat.
        System.out.println(outputBuilder.toString());
    }
}
