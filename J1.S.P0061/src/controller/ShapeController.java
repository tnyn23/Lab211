package controller;

import constants.Message;
import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import java.util.List;
import service.IShapeService;
import service.ShapeService;
import view.ShapeView;

public class ShapeController {

    private final IShapeService shapeService;
    private final ShapeView shapeView;

    /**
     * Khoi tao ShapeController voi service va view mac dinh.
     */
    public ShapeController() {
        // Khoi tao service va view mac dinh cho luong xu ly.
        this.shapeService = new ShapeService();
        this.shapeView = new ShapeView();
    }

    /**
     * Tinh toan thong so cac hinh tu request DTO va hien thi ket qua mot lan.
     */
    public void handleCalculateShapes(ShapeRequestDTO inputDto) {
        List<ShapeResponseDTO> responseList = null;

        // Goi service tinh toan chu vi va dien tich cho tat ca cac hinh.
        responseList = this.shapeService.calculateAllShapes(inputDto);

        // Truyen danh sach ket qua va thong bao cho view qua setter, in mot lan.
        this.shapeView.setShapeResponseList(responseList);
        this.shapeView.setStatusMessage(Message.STATUS_CALCULATION_SUCCESS);
        this.shapeView.render();
    }
}
