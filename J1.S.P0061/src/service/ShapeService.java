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
     * Constructs a ShapeService with the required repository dependency.
     */
    public ShapeService(IShapeRepository newShapeRepository) {
        // Store injected repository reference.
        this.shapeRepository = newShapeRepository;
    }

    /**
     * Validates shape measurements, creates polymorphic shapes, and returns response DTOs.
     */
    @Override
    public List<ShapeResponseDTO> calculateAllShapes(ShapeRequestDTO requestDto)
            throws ShapeBusinessException {
        Shape rectangleShape = null;
        Shape circleShape = null;
        Shape triangleShape = null;
        List<Shape> savedShapeList = null;
        List<ShapeResponseDTO> responseList = new ArrayList<>();

        // Validate that the request payload and dimensions satisfy business rules.
        this.validateRequest(requestDto);

        // Reset repository before saving the new batch of shapes.
        this.shapeRepository.clearShapeList();

        // Instantiate concrete shapes through the abstract Shape base type.
        rectangleShape = new Rectangle(
                requestDto.getRectangleWidth(),
                requestDto.getRectangleLength());
        circleShape = new Circle(requestDto.getCircleRadius());
        triangleShape = new Triangle(
                requestDto.getTriangleSideA(),
                requestDto.getTriangleSideB(),
                requestDto.getTriangleSideC());

        // Persist each shape polymorphically in the repository.
        this.shapeRepository.saveShape(rectangleShape);
        this.shapeRepository.saveShape(circleShape);
        this.shapeRepository.saveShape(triangleShape);

        // Convert stored shapes into response DTOs via polymorphic dispatch.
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
     * Verifies request presence, positive dimensions, and triangle inequality rules.
     */
    private void validateRequest(ShapeRequestDTO requestDto)
            throws ShapeBusinessException {
        boolean isRectangleValid = false;
        boolean isCircleValid = false;
        boolean isTriangleValid = false;

        // Guard against null request payload.
        if (requestDto == null) {
            throw new ShapeBusinessException(Message.ERROR_NULL_REQUEST);
        }

        // Check that rectangle and circle dimensions are finite and strictly positive.
        isRectangleValid = (!Double.isInfinite(requestDto.getRectangleWidth()))
                && (!Double.isInfinite(requestDto.getRectangleLength()))
                && (requestDto.getRectangleWidth() > Constants.MIN_POSITIVE_VALUE)
                && (requestDto.getRectangleLength() > Constants.MIN_POSITIVE_VALUE);
        isCircleValid = (!Double.isInfinite(requestDto.getCircleRadius()))
                && (requestDto.getCircleRadius() > Constants.MIN_POSITIVE_VALUE);

        if ((!isRectangleValid) || (!isCircleValid)) {
            throw new ShapeBusinessException(Message.ERROR_POSITIVE);
        }

        // Check that triangle sides are positive and satisfy triangle inequality.
        isTriangleValid = Validation.isValidTriangle(
                requestDto.getTriangleSideA(),
                requestDto.getTriangleSideB(),
                requestDto.getTriangleSideC());

        if (!isTriangleValid) {
            throw new ShapeBusinessException(Message.ERROR_INVALID_TRIANGLE);
        }
    }
}
