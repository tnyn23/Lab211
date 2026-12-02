package service;

import constants.Constants;
import constants.Message;
import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import exception.ShapeBusinessException;
import java.util.ArrayList;
import java.util.List;
import model.Circle;
import model.Rectangle;
import model.Shape;
import model.Triangle;
import repository.IShapeRepository;
import utils.Validation;

public class ShapeService implements IShapeService {

    private final IShapeRepository shapeRepository;

    /**
     * Khoi tao ShapeService voi repository duoc truyen vao.
     */
    public ShapeService(IShapeRepository newShapeRepository) {
        // Luu tham chieu repository duoc truyen vao.
        this.shapeRepository = newShapeRepository;
    }

    /**
     * Kiem tra kich thuoc, tao cac hinh da hinh va tra ve danh sach response DTO.
     */
    @Override
    public List<ShapeResponseDTO> calculateAllShapes(ShapeRequestDTO requestDto)
            throws ShapeBusinessException {
        Shape rectangleShape = null;
        Shape circleShape = null;
        Shape triangleShape = null;
        List<Shape> savedShapeList = null;
        List<ShapeResponseDTO> responseList = new ArrayList<>();

        // Kiem tra du lieu yeu cau va kich thuoc thoa quy tac nghiep vu.
        this.validateRequest(requestDto);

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

    /**
     * Kiem tra request khac null, kich thuoc duong va bat dang thuc tam giac.
     */
    private void validateRequest(ShapeRequestDTO requestDto)
            throws ShapeBusinessException {
        boolean isRectangleValid = false;
        boolean isCircleValid = false;
        boolean isTriangleValid = false;

        // Chan truong hop du lieu request la null.
        if (requestDto == null) {
            throw new ShapeBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Kiem tra kich thuoc hinh chu nhat va hinh tron la so huu han lon hon 0.
        isRectangleValid = (!Double.isInfinite(requestDto.getRectangleWidth()))
                && (!Double.isInfinite(requestDto.getRectangleLength()))
                && (requestDto.getRectangleWidth() > Constants.MIN_POSITIVE_VALUE)
                && (requestDto.getRectangleLength() > Constants.MIN_POSITIVE_VALUE);
        isCircleValid = (!Double.isInfinite(requestDto.getCircleRadius()))
                && (requestDto.getCircleRadius() > Constants.MIN_POSITIVE_VALUE);

        if ((!isRectangleValid) || (!isCircleValid)) {
            throw new ShapeBusinessException(Message.ERROR_POSITIVE);
        }

        // Kiem tra ba canh tam giac duong va thoa bat dang thuc tam giac.
        isTriangleValid = Validation.isValidTriangle(
                requestDto.getTriangleSideA(),
                requestDto.getTriangleSideB(),
                requestDto.getTriangleSideC());

        if (!isTriangleValid) {
            throw new ShapeBusinessException(Message.ERROR_INVALID_TRIANGLE);
        }
    }
}
