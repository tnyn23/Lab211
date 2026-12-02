package service;

import dto.ShapeRequestDTO;
import dto.ShapeResponseDTO;
import exception.ShapeBusinessException;
import java.util.List;

public interface IShapeService {

    /**
     * Validates shape inputs, stores polymorphic shapes, and builds output DTOs.
     */
    List<ShapeResponseDTO> calculateAllShapes(ShapeRequestDTO requestDto)
            throws ShapeBusinessException;
}
