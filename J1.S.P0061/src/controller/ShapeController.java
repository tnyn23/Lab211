package controller;

import constants.Message;
import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import exception.ShapeBusinessException;
import java.util.ArrayList;
import java.util.List;
import repository.ShapeRepository;
import service.IShapeService;
import service.ShapeService;
import view.ShapeView;

public class ShapeController {

    private final IShapeService shapeService;
    private final ShapeView shapeView;

    /**
     * Khoi tao ShapeController voi service, repository va view mac dinh.
     */
    public ShapeController() {
        // Khoi tao service va view mac dinh khi chay doc lap.
        this.shapeService = new ShapeService(new ShapeRepository());
        this.shapeView = new ShapeView();
    }

    /**
     * Khoi tao ShapeController voi service va view duoc truyen vao.
     */
    public ShapeController(IShapeService newShapeService, ShapeView newShapeView) {
        // Luu tham chieu service va view duoc truyen tu ben ngoai.
        this.shapeService = newShapeService;
        this.shapeView = newShapeView;
    }

    /**
     * Tinh toan thong so cac hinh tu request DTO va hien thi ket qua mot lan.
     */
    public void handleCalculateShapes(ShapeRequestDTO inputDto) {
        List<ShapeResponseDTO> responseList = new ArrayList<>();
        String outcomeMessage = "";

        // Goi service tinh toan hinh va bat ngoai le neu vi pham nghiep vu.
        try {
            responseList = this.shapeService.calculateAllShapes(inputDto);
            outcomeMessage = Message.STATUS_CALCULATION_SUCCESS;
        } catch (ShapeBusinessException ex) {
            responseList = new ArrayList<>();
            outcomeMessage = ex.getMessage();
        }

        // Truyen danh sach ket qua va thong bao cho view qua setter, in mot lan.
        this.shapeView.setShapeResponseList(responseList);
        this.shapeView.setStatusMessage(outcomeMessage);
        this.shapeView.render();
    }
}
