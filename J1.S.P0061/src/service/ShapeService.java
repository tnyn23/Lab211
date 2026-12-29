package service;

import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import java.util.ArrayList;
import java.util.List;
import model.Circle;
import model.Rectangle;
import model.Shape;
import model.Triangle;
import repository.IShapeRepository;
import repository.ShapeRepository;

public class ShapeService implements IShapeService {

    private final IShapeRepository shapeRepository;

    /**
     * Khoi tao ShapeService voi repository mac dinh.
     */
    public ShapeService() {
        // Khoi tao kho luu tru danh sach cac hinh trong bo nho.
        this.shapeRepository = new ShapeRepository();
    }

    /**
     * Tao cac hinh da hinh, luu vao kho va tra ve danh sach response DTO.
     */
    @Override
    public List<ShapeResponseDTO> calculateAllShapes(ShapeRequestDTO requestDto) {
        Shape rectangleShape = null;
        Shape circleShape = null;
        Shape triangleShape = null;
        List<Shape> savedShapeList = null;
        List<ShapeResponseDTO> responseList = new ArrayList<>();

        // Xoa du lieu cu trong repository truoc khi luu lo hinh moi.
        this.shapeRepository.clearShapeList();

        // Khoi tao cac hinh cu the thong qua kieu co so truu tuong Shape.
        rectangleShape = new Rectangle(
                requestDto.getRectangleWidth(),
                requestDto.getRectangleLength());
        circleShape = new Circle(requestDto.getCircleRadius());
        triangleShape = new Triangle(
                requestDto.getTriangleSideA(),
                requestDto.getTriangleSideB(),
                requestDto.getTriangleSideC());

        // Luu tung hinh theo tinh da hinh vao repository.
        this.shapeRepository.saveShape(rectangleShape);
        this.shapeRepository.saveShape(circleShape);
        this.shapeRepository.saveShape(triangleShape);

        // Chuyen cac hinh da luu thanh response DTO bang goi phuong thuc da hinh.
        savedShapeList = this.shapeRepository.findAllShapeList();
        for (Shape currentShape : savedShapeList) {
            ShapeResponseDTO responseDto = new ShapeResponseDTO(
                    currentShape.getShapeName(),
                    currentShape.getArea(),
                    currentShape.getPerimeter(),
                    currentShape.buildDetails());
            responseList.add(responseDto);
        }

        return responseList;
    }
}
